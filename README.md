# Explorando Padrões de Projetos na Prática com Java

Repositório desenvolvido para o desafio de projeto da **DIO (Digital Innovation One)**, explorando a implementação de Design Patterns clássicos (GoF) em Java puro e sua aplicação prática no ecossistema **Spring Framework**.

## Estrutura do Projeto

1. **`lab-padroes-projeto-java`**: Implementação pura dos padrões **Singleton** (Lazy, Eager e Lazy Holder), **Strategy** e **Facade**.
2. **`lab-padroes-projeto-spring`**: API RESTful desenvolvida com Spring Boot 3, Spring Data JPA, Banco H2, OpenFeign (integração ViaCEP) e documentação OpenAPI/Swagger.

## Padrões Aplicados

- **Singleton**: Gerenciamento de instância única em Java puro e via injeção de dependências (`@Bean` / `@Autowired`) no Spring.
- **Strategy**: Comportamentos intercambiáveis via interfaces (`Comportamento` no módulo Java puro e `ClienteService` no módulo Spring).
- **Facade**: Abstração da complexidade de integração entre subsistemas (`CepApi` + `CrmService` e `ClienteRestController` + `ViaCepService`).
- **Observer (Diferencial Implementado)**: Desacoplamento de auditoria e logs de ciclo de vida de clientes utilizando `ApplicationEventPublisher` e `@EventListener` (`ClienteAuditListener`).

## Como Executar o Módulo Spring Boot

```bash
cd lab-padroes-projeto-spring
mvn spring-boot:run
# 1. Grava o README.md completo
@'
# Explorando Padrões de Projetos na Prática com Java

Repositório desenvolvido para o desafio de projeto da **DIO (Digital Innovation One)**, explorando a implementação de Design Patterns clássicos (GoF) em Java puro e sua aplicação prática no ecossistema **Spring Framework**.

## Estrutura do Projeto

1. **`lab-padroes-projeto-java`**: Implementação pura dos padrões **Singleton** (Lazy, Eager e Lazy Holder), **Strategy** e **Facade**.
2. **`lab-padroes-projeto-spring`**: API RESTful desenvolvida com Spring Boot 3, Spring Data JPA, Banco H2, OpenFeign (integração ViaCEP) e documentação OpenAPI/Swagger.

## Padrões Aplicados

- **Singleton**: Gerenciamento de instância única em Java puro e via injeção de dependências (`@Bean` / `@Autowired`) no Spring.
- **Strategy**: Comportamentos intercambiáveis via interfaces (`Comportamento` no módulo Java puro e `ClienteService` no módulo Spring).
- **Facade**: Abstração da complexidade de integração entre subsistemas (`CepApi` + `CrmService` e `ClienteRestController` + `ViaCepService`).
- **Observer (Diferencial Implementado)**: Desacoplamento de auditoria e logs de ciclo de vida de clientes utilizando `ApplicationEventPublisher` e `@EventListener` (`ClienteAuditListener`).

## Como Executar o Módulo Spring Boot

    cd lab-padroes-projeto-spring
    mvn spring-boot:run

Acesse a interface interativa do Swagger em: `http://localhost:8080/swagger-ui.html`
