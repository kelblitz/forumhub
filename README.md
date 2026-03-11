🏆 FórumHub - Challenge Back-end Alura

O FórumHub é uma API REST robusta desenvolvida para simular o funcionamento de um fórum de dúvidas (inspirado na plataforma Alura). O projeto consolida conhecimentos avançados em persistência de dados, lógica de negócios e segurança cibernética aplicada ao desenvolvimento de software.
🚀 Tecnologias e Ferramentas

    Java 17: Linguagem base.

    Spring Boot 3: Framework para agilidade no desenvolvimento.

    Spring Security: Implementação de autenticação e controle de acesso.

    JWT (JSON Web Token): Autenticação Stateless para APIs seguras.

    Spring Data JPA: Abstração da camada de persistência.

    PostgreSQL: Banco de dados relacional de alta performance.

    Lombok: Redução de código boilerplate (Getters, Setters, etc.).

    Bean Validation: Validação de dados de entrada com anotações.

📋 Funcionalidades da API (CRUD)

A API gerencia tópicos com as seguintes regras de negócio implementadas:

    Criação de Tópicos: Exige autenticação. Validação para evitar duplicidade (título e mensagem idênticos).

    Listagem de Tópicos: Retorna todos os registros com suporte a paginação e ordenação (padrão: data de criação ascendente).

    Detalhamento: Busca um tópico específico através de seu ID único.

    Atualização: Permite que o autor modifique o conteúdo de um tópico existente.

    Exclusão: Remove o tópico do sistema permanentemente.

🔐 Segurança e Autenticação

A aplicação utiliza um modelo de autenticação Stateless via Tokens JWT.

Como funciona o acesso:

    O usuário envia suas credenciais para o endpoint /login.

    A API valida as credenciais no banco de dados e gera um Token JWT assinado.

    O cliente deve armazenar este token e enviá-lo no cabeçalho Authorization de cada requisição subsequente:

        Header: Authorization: Bearer <seu_token_aqui>

🛠️ Como Executar o Projeto

    Clone o repositório:
    Bash

git clone https://github.com/seu-usuario/forumhub.git

Configure as variáveis de ambiente:
No arquivo src/main/resources/application.properties, ajuste as configurações do seu PostgreSQL:
Properties

spring.datasource.url=jdbc:postgresql://localhost:5432/forumhub_api
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
api.security.token.secret=${JWT_SECRET:minha-chave-secreta-123}

Compile e execute:
Bash

    ./mvnw spring-boot:run

🧪 Testando os Endpoints (cURL)

Realizar Login (Obter Token):
Bash

curl -X POST http://localhost:8080/login \
-H "Content-Type: application/json" \
-d "{\"login\":\"admin\", \"senha\":\"123456\"}"

Listar Tópicos (Com Autenticação):
Bash

curl -X GET http://localhost:8080/topicos \
-H "Authorization: Bearer SEU_TOKEN_AQUI"

Criar Tópico:
Bash

curl -X POST http://localhost:8080/topicos \
-H "Authorization: Bearer SEU_TOKEN_AQUI" \
-H "Content-Type: application/json" \
-d '{
"titulo": "Dúvida Spring Boot",
"mensagem": "Como funciona o SecurityFilter?",
"autor": "admin",
"curso": "Java"
}'

✒️ Autor

Desenvolvido por Raquel Oliveira como parte do Challenge Back-end da Alura.