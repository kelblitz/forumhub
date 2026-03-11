package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.domain.usuario.DadosAutenticacao;
import br.com.alura.forumhub.domain.usuario.Usuario;
import br.com.alura.forumhub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    /*@PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(authenticationToken);

        // Aqui pegamos o usuário autenticado e geramos o token
        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }*/
    /*@PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(authenticationToken);

        // A variável é criada aqui e usada na linha de baixo
        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }*/
    /*@PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        System.out.println("Login recebido: " + dados.login());
        System.out.println("Senha recebida: " + dados.senha());

        // Teste manual: isso deve imprimir 'true' no console do IntelliJ
        var encoder = new BCryptPasswordEncoder();
        boolean matches = encoder.matches(dados.senha(), "$2a$10$Y50UaEVPw9fzYg8zWv0pyOXEwI9kR6.Z9XInF1pW2/Q61rR5R1ygu");
        System.out.println("A senha 123456 bate com o hash do banco? " + matches);

        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(authenticationToken);

        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }*/
    /*@PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        // --- INÍCIO DO TESTE MANUAL ---
        var encoder = new BCryptPasswordEncoder();

        // Teste 1: Verifica se a senha "123456" bate com o hash oficial
        String hashOficial = "$2a$10$Y50UaEVPw9fzYg8zWv0pyOXEwI9kR6.Z9XInF1pW2/Q61rR5R1ygu";
        boolean matchesFixo = encoder.matches("123456", hashOficial);
        System.out.println("TESTE FIXO (123456 vs Hash): " + matchesFixo);

        // Teste 2: Verifica o que chegou do CURL
        System.out.println("LOGIN RECEBIDO: " + dados.login());
        System.out.println("SENHA RECEBIDA: " + dados.senha());
        // --- FIM DO TESTE MANUAL ---

        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(authenticationToken);

        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }*/
    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        // Esse código vai rodar dentro do Java, não no terminal
        var encoder = new BCryptPasswordEncoder();
        System.out.println("HASH GERADO: " + encoder.encode(dados.senha()));

        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(authenticationToken);

        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }



    // Record para devolver o JSON {"token": "..."}
    public record DadosTokenJWT(String token) {}
}