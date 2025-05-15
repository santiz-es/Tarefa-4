# 2025-Employee-Docker

Este repositório contém uma aplicação de exemplo empacotada com Docker.

## 🐳 Como criar e executar a imagem Docker

1. **Clone este repositório** (caso ainda não tenha feito):

   ```bash
   git clone https://github.com/victorvmalves/2025-employee-docker
   cd 2025-employee-docker
   ```

2. **Crie a imagem Docker:**

   ```bash
   docker build -t api .
   ```

3. **Execute o contêiner:**

   ```bash
   docker run -p 8081:8080 api
   ```

   Isso irá mapear a porta interna `8080` do contêiner para a porta `8081` da sua máquina local.

## 📡 Testando a API

Você pode interagir com o recurso `employees` utilizando os seguintes endpoints:

- **GET** – Listar todos os funcionários:
  ```
  GET http://127.0.0.1:8081/employees
  ```

- **GET** – Buscar funcionário por ID:
  ```
  GET http://127.0.0.1:8081/employees/{id}
  ```

- **POST** – Criar novo funcionário (enviar JSON no corpo):
  ```
  POST http://127.0.0.1:8081/employees
  ```
  Exemplo de corpo (JSON):
  ```json
  {
    "name": "João da Silva",
    "role": "Desenvolvedor"
  }
  ```

- **PUT** – Atualizar funcionário existente (por ID):
  ```
  PUT http://127.0.0.1:8081/employees/{id}
  ```
  Exemplo de corpo (JSON):
  ```json
  {
    "name": "João da Silva",
    "role": "Analista de Sistemas"
  }
  ```

- **DELETE** – Remover funcionário (por ID):
  ```
  DELETE http://127.0.0.1:8081/employees/{id}
  ```

## 🗃️ Acessando o gerenciador do banco de dados H2

Você pode acessar a interface web do banco de dados H2 através da seguinte URL:

```
http://127.0.0.1:8081/h2-ui
```

> Na tela de login, verifique se o campo JDBC URL está preenchido com:
```
jdbc:h2:mem:testdb
```
```

> Certifique-se de que o contêiner está em execução para acessar essa rota.

## 🛠️ Requisitos

- [Docker](https://www.docker.com/) instalado em sua máquina.
