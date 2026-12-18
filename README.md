# 📦 API RESTful de Produtos

API para gerenciamento de produtos com operações **CRUD** (*Create, Read, Update, Delete*), implementadas em Java e Spring Boot. Este é o primeiro projeto desenvolvido em Java.

## ⚙️ Stack utilizada

| Categoria | Tecnologia |
|---|---|
| Linguagem | Java 25 |
| Framework | Spring Boot 4.2.0 |
| Framework web | Spring Web MVC |
| Persistência e acesso a dados | Spring Data JPA |
| Banco de dados | H2 em memória |
| Gerenciamento de build e dependências | Maven Wrapper |

## ✨ Recursos da API

- Endpoint para listar produtos
- Endpoint para cadastrar produtos
- Endpoint para consultar um produto por código
- Endpoint para atualizar um produto existente
- Endpoint para excluir um produto

## 🚀 Execução

**Pré-requisito:** JDK 25 instalado.

Na raiz do projeto, execute:

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux ou macOS

```bash
./mvnw spring-boot:run
```

Após a inicialização, a aplicação fica disponível em `http://localhost:8080`.

Para executar os testes automatizados:

### Windows

```powershell
.\mvnw.cmd test
```

### Linux ou macOS

```bash
./mvnw test
```

## 🔌 Endpoints HTTP

| Método | Rota | Operação | Respostas principais |
|---|---|---|---|
| `GET` | `/produtos` | Consulta a coleção de produtos | `200 OK` |
| `POST` | `/produtos` | Cria um produto | `201 Created` |
| `GET` | `/produtos/{codigo}` | Consulta um produto por identificador | `200 OK` ou `404 Not Found` |
| `PUT` | `/produtos/{codigo}` | Atualiza um produto existente | `200 OK` ou `400 Bad Request` |
| `DELETE` | `/produto/{codigo}` | Remove um produto por identificador | `200 OK` ou `400 Bad Request` |

> A rota `DELETE` está definida no singular: `/produto/{codigo}`.

## 📄 Payload JSON

As operações `POST` e `PUT` recebem um payload JSON com os campos da entidade `Produto`:

```json
{
  "codigo": 1,
  "nome": "Caderno",
  "preco": 15.5,
  "marca": "Exemplo"
}
```

O campo `codigo` é o identificador da entidade e deve ser informado no payload de cadastro. Nas requisições `PUT`, o código da URL é usado como identificador do produto atualizado.

No Postman, selecione o método HTTP e a rota. Para `POST` e `PUT`, configure **Body → raw → JSON** e envie o payload.

### Exemplos de requisição

```text
GET    http://localhost:8080/produtos
GET    http://localhost:8080/produtos/1
POST   http://localhost:8080/produtos
PUT    http://localhost:8080/produtos/1
DELETE http://localhost:8080/produto/1
```

## 🗃️ Persistência

A aplicação utiliza o H2 como banco de dados em memória. Os registros ficam disponíveis durante a execução da aplicação e são descartados quando ela é encerrada.

[Documentação REST API](./DocumentaçãoRESTAPI.md)
