# Desafio Loja — Backend

API REST desenvolvida em Java com Spring Boot para gerenciamento de produtos e processamento de pagamentos de uma loja virtual.

A aplicação disponibiliza endpoints para consulta de produtos e registro de pagamentos, utilizando PostgreSQL para persistência dos dados e um gateway de pagamento simulado para demonstrar o fluxo de processamento de transações.

## Tecnologias utilizadas

- Java 11
- Spring Boot 2.5.6
- Maven
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- PostgreSQL JDBC Driver 42.2.5

## Funcionalidades

- Consulta de produtos cadastrados.
- Busca de produto pelo identificador.
- Recebimento de solicitações de pagamento.
- Consulta do preço do produto diretamente no banco de dados.
- Processamento de pagamentos por meio de gateway simulado.
- Geração de identificador único para cada transação.
- Atualização do status e da mensagem do pagamento.
- Persistência dos pagamentos no PostgreSQL.
- Registro de operações por meio de logs.

## Arquitetura do projeto

O projeto utiliza uma organização em camadas, separando as responsabilidades da aplicação.

```text
src/
└── main/
    ├── java/
    │   └── desafio/
    │       ├── Controller/
    │       ├── dto/
    │       ├── gateway/
    │       ├── model/
    │       ├── repository/
    │       ├── service/
    │       └── DesafioApplication.java
    │
    └── resources/
        └── application.properties

backup/
└── desafio_loja_backup.sql
```

### Responsabilidades das camadas

- **Controller:** recebe as requisições HTTP e disponibiliza os endpoints REST.
- **Service:** concentra as regras de negócio e coordena o processamento dos pagamentos.
- **Repository:** realiza as operações de persistência utilizando Spring Data JPA.
- **Model:** contém as entidades que representam os dados da aplicação.
- **DTO:** transporta os dados das requisições e respostas.
- **Gateway:** responsável pela simulação do processamento do pagamento.

## Banco de dados

O projeto utiliza PostgreSQL.

Nome do banco de dados:

```text
desafio
```

### Configuração

Antes de executar a aplicação, configure as credenciais do PostgreSQL no arquivo:

`src/main/resources/application.properties`

Exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/desafio
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
```

Ajuste o usuário e a senha conforme a configuração do PostgreSQL instalado no ambiente.

### Backup do banco de dados

O projeto disponibiliza um arquivo de backup:

```text
backup/desafio_loja_backup.sql
```

Para restaurar o banco, primeiro crie o banco de dados:

```sql
CREATE DATABASE desafio;
```

Em seguida, execute no terminal:

```bash
psql -U SEU_USUARIO -d desafio -f backup/desafio_loja_backup.sql
```

O comando pressupõe que o PostgreSQL e o utilitário `psql` estejam instalados e disponíveis no terminal.

## Instalação e execução

### Pré-requisitos

- JDK 11.
- Maven.
- PostgreSQL.
- Banco de dados configurado.

### Clonar o repositório

```bash
git clone URL_DO_REPOSITORIO
```

Acesse a pasta do projeto:

```bash
cd desafio-loja
```

### Executar a aplicação

Com o banco de dados configurado, execute:

```bash
mvn spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080
```

## Endpoints da API

### 1. Listar produtos

**Método:** GET

**Endpoint:**

```http
http://localhost:8080/produto
```

Retorna a lista de produtos cadastrados.

### 2. Buscar produto para compra

**Método:** GET

**Endpoint:**

```http
http://localhost:8080/pagamento/produto/{id}
```

Exemplo:

```http
http://localhost:8080/pagamento/produto/4
```

Retorna os dados do produto correspondente ao identificador informado.

### 3. Criar pagamento

**Método:** POST

**Endpoint:**

```http
http://localhost:8080/pagamento
```

**Content-Type:** application/json

Exemplo de requisição:

```json
{
  "idProduto": 4,
  "nome": "Maria Antonia",
  "email": "maria@email.com",
  "metodo": "PIX"
}
```

A API recebe os dados do cliente e o identificador do produto. O valor da compra é consultado diretamente no banco de dados.

O endpoint retorna HTTP `201 Created` quando o pagamento é criado com sucesso.

## Fluxo de processamento do pagamento

O processamento acontece seguindo as seguintes etapas:

1. O Controller recebe a solicitação de pagamento.
2. O PagamentoService consulta o produto pelo identificador informado.
3. O valor do pagamento é obtido diretamente do cadastro do produto no banco de dados.
4. O pagamento é criado inicialmente com o status `PENDENTE`.
5. O GatewayPagamentoSimulado recebe os dados do pagamento.
6. O gateway gera um identificador único utilizando UUID.
7. A simulação retorna o status `APROVADO` e uma mensagem de confirmação.
8. O PagamentoService atualiza os dados da transação.
9. O pagamento é persistido no PostgreSQL.
10. A API retorna os dados do pagamento processado.

## Gateway de pagamento simulado

A aplicação utiliza a classe `GatewayPagamentoSimulado` para representar a comunicação com um serviço de pagamento externo.

Atualmente, o gateway:

- Gera um identificador único para cada transação.
- Retorna o status `APROVADO`.
- Retorna uma mensagem de confirmação.
- Não realiza transações financeiras reais.

**Importante:** trata-se de uma implementação simulada para demonstrar o fluxo de processamento e integração entre as camadas da aplicação. Não existe comunicação com uma instituição financeira ou gateway externo real.

## Logs

A aplicação utiliza `java.util.logging.Logger` para registrar informações importantes durante a execução.

Os registros permitem acompanhar:

- Recebimento da solicitação de pagamento.
- Busca do produto.
- Execução do gateway simulado.
- Identificador da operação.
- Status retornado pelo gateway.
- Resultado do processamento.

## Build

Para compilar e empacotar a aplicação:

```bash
mvn clean package
```

O arquivo JAR será gerado no diretório:

```text
target/
```

## Integração com o frontend

O backend disponibiliza os endpoints REST consumidos pela aplicação frontend desenvolvida em Angular 19.

A comunicação ocorre por meio de requisições HTTP, utilizando JSON para envio e recebimento de dados.

O frontend permite consultar os produtos, preencher os dados da compra e visualizar o resultado retornado pela API.

---

**Projeto desenvolvido como parte de um desafio técnico de desenvolvimento Full Stack.**
