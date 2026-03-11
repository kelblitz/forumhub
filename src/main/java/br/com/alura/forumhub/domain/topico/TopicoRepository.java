package br.com.alura.forumhub.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    // Verifica se já existe um registro com esse título E essa mensagem exatos
    boolean existsByTituloAndMensagem(String titulo, String mensagem);

    Page<Topico> findAllByCursoAndDataCriacaoYear(String curso, int ano, Pageable paginacao);
}