# API de Controle de Estoque

Este projeto é uma API REST desenvolvida para uma atividade diagnóstica sobre testes
unitários e testes de integração. A aplicação representa um controle simplificado de
estoque de produtos e serve como base para praticar JUnit 5, Mockito, Spring Boot,
MockMvc e banco H2.

## Objetivo

A API permite cadastrar, consultar, atualizar e remover produtos. Também contém regras
de negócio que possibilitam testar cenários válidos, inválidos e valores-limite.

As principais regras são:

- O nome do produto não pode ser nulo, vazio ou conter apenas espaços.
- A quantidade em estoque deve ser igual ou superior a zero.
- A data de validade não pode estar no passado.
- Um produto está em estoque crítico quando possui até 20 unidades.
- Um produto está próximo do vencimento quando sua validade está entre a data atual e
  os próximos 30 dias.
- Produtos inválidos retornam `400 Bad Request` e não são persistidos.

## Tecnologias

- Java 25
- Spring Boot 4.1
- Spring Web MVC
- Spring Data JPA
- Maven
- MySQL para execução da aplicação
- H2 para testes de integração
- JUnit 5, Mockito e MockMvc

## Estrutura

O código está organizado nas camadas:

- `ProdutoController`: disponibiliza os endpoints HTTP.
- `ProdutoService`: aplica as regras de negócio.
- `ProdutoRepository`: realiza o acesso ao banco de dados.
- `Produto`: representa a entidade persistida.

## Executando a aplicação

O MySQL deve estar em execução. A configuração atual utiliza:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/adtapi?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
```

Entre na pasta da API e execute:

```bash
cd adt-api
mvn spring-boot:run
```

A aplicação ficará disponível em:

```text
http://localhost:9000
```

O arquivo `data.sql` insere produtos fictícios durante a inicialização. Como o projeto
está configurado com `spring.jpa.hibernate.ddl-auto=create`, a tabela é recriada quando
a aplicação inicia.

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/produtos` | Cadastra um produto |
| GET | `/api/produtos/consultar` | Lista ou pesquisa produtos |
| GET | `/api/produtos/consultar/{id}` | Consulta um produto pelo ID |
| GET | `/api/produtos/estoque-critico` | Lista produtos com até 20 unidades |
| GET | `/api/produtos/proximos-do-vencimento` | Lista produtos que vencem em até 30 dias |
| PUT | `/api/produtos/atualizar` | Atualiza um produto |
| DELETE | `/api/produtos/remover/{id}` | Remove um produto |

As rotas também estão disponíveis com o prefixo `/produtos` para manter compatibilidade
com a versão inicial do projeto.

### Exemplo de cadastro

```http
POST /api/produtos
Content-Type: application/json
```

```json
{
  "nome": "Arroz integral 1 kg",
  "dataValidade": "2027-08-15",
  "quantidadeEstoque": 20
}
```

O cadastro válido retorna `201 Created` com o produto persistido. O JSON de resposta
também apresenta a propriedade calculada `proximoDoVencimento`.

## Preparação para os testes

O perfil `test` utiliza um banco H2 em memória e não carrega o `data.sql`. Dessa forma,
os testes de integração podem preparar e limpar seus próprios dados sem modificar o
banco MySQL.

Os testes unitários deverão exercitar o `ProdutoService` com Mockito, sem carregar o
contexto do Spring ou acessar um banco. Os testes de integração deverão utilizar o
controller, service, repository, MockMvc e H2 reais.

Para executar os testes quando forem implementados:

```bash
mvn test
```
