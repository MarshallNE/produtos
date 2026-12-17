# 📦 Meu projeto de produtos

Este é um projeto que estou construindo para aprender, na prática, como funciona uma API com Java e Spring Boot. Com ele, dá para cadastrar produtos e depois consultar, atualizar ou excluir cada um.

OBS: Primeiro contato/projeto com JAVA.

Ainda é um projeto de estudo, então algumas partes podem evoluir com o tempo. O objetivo é ir aprendendo e melhorando uma etapa de cada vez. 🌱

## O que dá para fazer

- Ver todos os produtos cadastrados
- Cadastrar um produto
- Buscar um produto pelo código
- Atualizar os dados de um produto
- Excluir um produto

## O que estou usando

- **Java 25** para escrever o programa
- **Spring Boot 4.2.0** para iniciar a aplicação
- **Spring Web MVC** para receber as requisições da API
- **Spring Data JPA** para conversar com o banco
- **H2** como banco de dados em memória
- **Maven Wrapper** para executar o projeto

## Como iniciar

É preciso ter o **JDK 25** instalado. Abra o terminal na pasta do projeto e rode o comando correspondente ao seu sistema:

**Windows**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux ou macOS**

```bash
./mvnw spring-boot:run
```

Quando a aplicação iniciar, ela estará disponível em `http://localhost:8080`.

Para rodar o teste que acompanha o projeto:

**Windows**

```powershell
.\mvnw.cmd test
```

**Linux ou macOS**

```bash
./mvnw test
```

## Rotas da API

| Método | Endereço | Para que serve |
|---|---|---|
| `GET` | `/produtos` | Mostra todos os produtos |
| `POST` | `/produtos` | Cadastra um produto |
| `GET` | `/produtos/{codigo}` | Busca um produto pelo código |
| `PUT` | `/produtos/{codigo}` | Atualiza um produto existente |
| `DELETE` | `/produto/{codigo}` | Exclui um produto |

A rota `DELETE` está no singular (`/produto`); as outras usam `/produtos`. Por enquanto, use o endereço exatamente como está na tabela.

## Exemplo de produto

Para cadastrar ou atualizar um produto, envie um JSON como este:

```json
{
  "codigo": 1,
  "nome": "Caderno",
  "preco": 15.5,
  "marca": "Exemplo"
}
```

No Postman, escolha `POST` ou `PUT`, abra **Body → raw → JSON**, cole o conteúdo e envie. Para atualizar, use o código do produto no endereço, por exemplo `http://localhost:8080/produtos/1`, e mude os dados do JSON.

O código é informado manualmente no campo `codigo`.

## Sobre o banco

O projeto usa o H2 em memória. Isso é prático para aprender e testar sem instalar outro banco, mas os produtos cadastrados desaparecem quando a aplicação é encerrada ou reiniciada.

---

Feito com curiosidade e vontade de aprender, uma parte de cada vez. ✨
