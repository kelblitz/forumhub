package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.domain.topico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroTopico dados) {
        // Regra de Negócio: Verificar duplicados (Título e Mensagem)
        var jaExiste = repository.existsByTituloAndMensagem(dados.titulo(), dados.mensagem());
        if (jaExiste) {
            return ResponseEntity.badRequest().body("Erro: Já existe um tópico com o mesmo título e mensagem.");
        }

        var topico = new Topico(dados);
        repository.save(topico);

        return ResponseEntity.ok("Tópico cadastrado com sucesso!");
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemTopico>> listar(
            @PageableDefault(size = 10, sort = {"dataCriacao"}, direction = Sort.Direction.ASC) Pageable paginacao) {

        var pagina = repository.findAll(paginacao).map(DadosListagemTopico::new);
        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhar(@PathVariable Long id) {
        // Regra de Negócio: Verificar se o ID existe usando Optional
        var topicoOptional = repository.findById(id);

        if (topicoOptional.isPresent()) {
            return ResponseEntity.ok(new DadosListagemTopico(topicoOptional.get()));
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity atualizar(@PathVariable Long id, @RequestBody @Valid DadosAtualizacaoTopico dados) {
        var topicoOptional = repository.findById(id);

        if (topicoOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        var topico = topicoOptional.get();

        // Regra de Negócio: Mesma validação do cadastro para evitar duplicados na edição
        var jaExiste = repository.existsByTituloAndMensagem(dados.titulo(), dados.mensagem());
        if (jaExiste && (!topico.getTitulo().equals(dados.titulo()) || !topico.getMensagem().equals(dados.mensagem()))) {
            return ResponseEntity.badRequest().body("Erro: Já existe um tópico com este título e mensagem.");
        }

        topico.atualizarInformacoes(dados);

        return ResponseEntity.ok(new DadosListagemTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir(@PathVariable Long id) {
        // 1. Busca o tópico pelo ID usando Optional para verificação
        var topicoOptional = repository.findById(id);

        // 2. Regra de Negócio: Verificar se o tópico existe antes de tentar deletar
        if (topicoOptional.isPresent()) {
            repository.deleteById(id);
            // 3. Retorna 204 No Content em caso de sucesso
            return ResponseEntity.noContent().build();
        }

        // 4. Se o ID não for encontrado, retorna 404 Not Found
        return ResponseEntity.notFound().build();
    }
}