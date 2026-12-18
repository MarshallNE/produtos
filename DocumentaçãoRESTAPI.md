# 🚀 API REST – Gerenciamento de Produtos

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?logo=springboot)
![H2 Database](https://img.shields.io/badge/Database-H2-blue)
![API](https://img.shields.io/badge/API-REST-005571)
![JSON](https://img.shields.io/badge/Data-JSON-lightgrey)

API REST desenvolvida em **Java com Spring Boot** para gerenciamento de produtos, utilizando operações CRUD e banco de dados em memória H2.

O projeto foi desenvolvido como parte de um teste técnico, com o objetivo de demonstrar conhecimentos em desenvolvimento de APIs REST, manipulação de dados e integração com banco de dados.

---

## 📌 Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java | Linguagem de programação |
| Spring Boot | Desenvolvimento da API REST |
| Spring Data JPA | Persistência e manipulação de dados |
| H2 Database | Banco de dados em memória |
| Maven | Gerenciamento de dependências |
| Eclipse IDE | Ambiente de desenvolvimento |
| Postman | Testes das requisições HTTP |
| JSON | Formato de troca de dados |

---

## 📦 Estrutura dos dados

A API trabalha com as seguintes informações:

| Campo | Tipo | Descrição |
|---|---|---|
| codigo | Long | Identificador do produto |
| nome | String | Nome do produto |
| preco | BigDecimal | Preço do produto |
| marca | String | Marca do produto |

### Exemplo de JSON

```json
{
  "codigo": 1,
  "nome": "Notebook",
  "preco": 3499.90,
  "marca": "Dell"
}
```

---

## 🌐 Endpoints da API

A API disponibiliza cinco operações principais para gerenciamento dos produtos.

### 🟢 1. Cadastrar produto

`POST /produtos`

Realiza o cadastro de um novo produto no banco de dados.

**Requisição:**

```json
{
  "codigo": 1,
  "nome": "Notebook",
  "preco": 3499.90,
  "marca": "Dell"
}
```

**Resposta de sucesso:**

<kbd>201 CREATED</kbd>

```json
{
  "codigo": 1,
  "nome": "Notebook",
  "preco": 3499.90,
  "marca": "Dell"
}
```

**Possíveis retornos:**

- `201 Created` – Produto cadastrado com sucesso.
- `400 Bad Request` – Erro durante o cadastro ou dados inválidos.

---

### 🔵 2. Listar todos os produtos

`GET /produtos`

Retorna todos os produtos cadastrados no banco de dados.

**Resposta de sucesso:**

<kbd>200 OK</kbd>

```json
[
  {
    "codigo": 1,
    "nome": "Notebook",
    "preco": 3499.90,
    "marca": "Dell"
  },
  {
    "codigo": 2,
    "nome": "Mouse",
    "preco": 129.90,
    "marca": "Logitech"
  }
]
```

---

### 🔵 3. Buscar produto por código

`GET /produtos/{codigo}`

Busca um produto específico utilizando seu código como identificador.

**Exemplo de requisição:**

```http
GET /produtos/1
```

**Resposta de sucesso:**

<kbd>200 OK</kbd>

```json
{
  "codigo": 1,
  "nome": "Notebook",
  "preco": 3499.90,
  "marca": "Dell"
}
```

**Possíveis retornos:**

- `200 OK` – Produto encontrado.
- `404 Not Found` – Produto não encontrado.

---

### 🟡 4. Atualizar produto

`PUT /produtos/{codigo}`

Atualiza as informações de um produto existente, identificado pelo código.

**Exemplo de requisição:**

```http
PUT /produtos/1
```

**Corpo da requisição:**

```json
{
  "codigo": 1,
  "nome": "Notebook Gamer",
  "preco": 4599.90,
  "marca": "Acer"
}
```

**Resposta de sucesso:**

<kbd>200 OK</kbd>

```json
{
  "codigo": 1,
  "nome": "Notebook Gamer",
  "preco": 4599.90,
  "marca": "Acer"
}
```

**Possíveis retornos:**

- `200 OK` – Produto atualizado com sucesso.
- `400 Bad Request` – Erro durante a atualização ou dados inválidos.

---

### 🔴 5. Remover produto

`DELETE /produtos/{codigo}`

Remove um produto do banco de dados utilizando seu código.

**Exemplo de requisição:**

```http
DELETE /produtos/1
```

**Resposta de sucesso:**

<kbd>200 OK</kbd>

```json
{
  "mensagem": "Produto removido com sucesso."
}
```

**Possíveis retornos:**

- `200 OK` – Produto removido com sucesso.
- `400 Bad Request` – Erro durante a exclusão.

---

## 📋 Resumo dos endpoints

| Método HTTP | Endpoint | Funcionalidade |
|:---:|---|---|
| 🟢 POST | `/produtos` | Cadastrar produto |
| 🔵 GET | `/produtos` | Listar produtos |
| 🔵 GET | `/produtos/{codigo}` | Buscar produto por código |
| 🟡 PUT | `/produtos/{codigo}` | Atualizar produto |
| 🔴 DELETE | `/produtos/{codigo}` | Remover produto |

---

## 🗄️ Banco de dados H2

O projeto utiliza o H2 Database, um banco de dados relacional em memória.

**Características:**

- Não necessita de instalação de um servidor de banco de dados.
- Os dados são armazenados temporariamente em memória.
- Permite consultas e manipulação de dados durante a execução da aplicação.
- Os dados são perdidos quando a aplicação é encerrada, caso não seja configurada persistência em arquivo.

### Console H2

Caso habilitado na aplicação, o console pode ser acessado pelo navegador:

```http
http://localhost:8080/h2-console
```

As credenciais de acesso devem corresponder às configurações definidas no projeto.

---

## ▶️ Como executar o projeto

**1. Pré-requisitos**

- Java JDK instalado.
- Eclipse IDE.
- Maven.
- Postman.

**2. Importar o projeto**

1. Abra o Eclipse.
2. Acesse `File > Import`.
3. Selecione `Existing Maven Projects`.
4. Localize a pasta do projeto.
5. Finalize a importação.

**3. Executar a aplicação**

Localize a classe principal do Spring Boot, que contém a anotação `@SpringBootApplication`.

Clique com o botão direito e selecione:

`Run As > Spring Boot App`

Após iniciar, a API estará disponível em:

```http
http://localhost:8080
```

---

## 🧪 Testando com Postman

As requisições podem ser realizadas utilizando o Postman.

**Configuração:**

- Método HTTP conforme o endpoint.
- URL: `http://localhost:8080/produtos`.
- Body: selecionar `raw`.
- Formato: `JSON`.
- Header: `Content-Type: application/json`.

**Fluxo sugerido para testes:**

1. Cadastrar um produto utilizando POST.
2. Listar os produtos utilizando GET.
3. Buscar um produto pelo código.
4. Atualizar os dados utilizando PUT.
5. Remover o produto utilizando DELETE.
6. Realizar uma nova consulta para verificar a exclusão.

---

## 📊 Códigos HTTP utilizados

| Código | Significado | Aplicação |
|---|---|---|
| `200` | OK | Consulta, atualização e exclusão |
| `201` | Created | Cadastro realizado |
| `400` | Bad Request | Operação inválida ou erro na requisição |
| `404` | Not Found | Produto não encontrado |

---

## 👨‍💻 Considerações finais

Este projeto tem como objetivo aplicar os conceitos fundamentais de uma API REST utilizando Java e Spring Boot.

As funcionalidades implementadas permitem realizar as operações de criação, consulta, atualização e exclusão de produtos, utilizando JSON para comunicação e H2 para armazenamento temporário dos dados.

**Projeto desenvolvido para fins de avaliação técnica e aprendizado.**
