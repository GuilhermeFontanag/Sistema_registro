![GitHub](https://img.shields.io/badge/github-%23121011.svg?style=for-the-badge&logo=github&logoColor=white) ![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white) ![MySQL](https://img.shields.io/badge/mysql-%234479A1.svg?style=for-the-badge&logo=mysql&logoColor=white) ![Postman](https://img.shields.io/badge/Postman-%23FF6C37.svg?style=for-the-badge&logo=postman&logoColor=white) ![Git](https://img.shields.io/badge/git-%23F05033.svg?style=for-the-badge&logo=git&logoColor=white)
# API de Gerenciamento de Usuários (Spring Boot)

## Tecnologias Utilizadas

| Tecnologia | Finalidade |
| :--- | :--- |
| **Java** | Linguagem principal da aplicação |
| **Spring Boot** | Framework base para criação da API REST |
| **Spring Web** | Mapeamento de rotas e requisições HTTP (`@RestController`) |
| **Spring Data JPA** | Persistência de dados e abstração do banco (`JpaRepository`) |
| **Jakarta Validation / Hibernate Validator** | Validação de campos da entidade (incluindo validação de CPF) |

---

## Estrutura do Projeto

```text
src/main/java/com/senai/based/
├── Controller/
│   │
│   └── UserController.java       
├── Entities/
│   │
│   └── User.java                 
└── repositories/
    │
    └── UserRepository.java       
```

---

## Modelo de Dados (`User`)

| Campo | Tipo | Obrigatório | Validações / Restrições |
| :--- | :--- | :---: | :--- |
| `id` | `Integer` | Automático | Chave primária (`GenerationType.IDENTITY`) |
| `name` | `String` | Sim | `@NotBlank` (não pode ser nulo ou vazio) |
| `email` | `String` | Não | `@Email` (deve estar em formato de e-mail válido) |
| `pass` | `String` | Não | `@Size(min = 6, max = 20)` — *"tamanho deve ser entre 6 e 20 caracteres"* |
| `cpf` | `String` | Não | `@CPF` (validação de CPF brasileiro via Hibernate Validator) |
| `age` | `int` | Sim | `@NotNull` |

---

## Endpoints da API

**URL Base:** `/api/user`

| Método | Rota | Descrição | Retorno |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/user` | Cadastra um novo usuário | `"User salvo"` |
| `GET` | `/api/user` | Lista todos os usuários cadastrados | `List<User>` (JSON) |
| `PUT` | `/api/user/{id}` | Atualiza os dados de um usuário pelo ID | `void` (200 OK) |
| `DELETE` | `/api/user/{id}` | Remove um usuário pelo ID | `"user deletado com sucesso"` |

### Exemplos de Requisições

#### 1. Criar usuário (`POST /api/user`)

```json
{
  "name": "João Silva",
  "email": "joao.silva@email.com",
  "pass": "senha1234",
  "cpf": "12345678909",
  "age": 25
}
```

#### 2. Listar usuários (`GET /api/user`)

**Exemplo de resposta:**

```json
[
  {
    "id": 1,
    "name": "João Silva",
    "email": "joao.silva@email.com",
    "pass": "senha1234",
    "cpf": "12345678909",
    "age": 25
  }
]
```

#### 3. Atualizar usuário (`PUT /api/user/{id}`)

```json
{
  "name": "João Silva Atualizado",
  "email": "joao.novo@email.com",
  "pass": "novaSenha123",
  "cpf": "12345678909",
  "age": 26
}
```

#### 4. Deletar usuário (`DELETE /api/user/{id}`)

```bash
curl -X DELETE http://localhost:8080/api/user/1
```

## Como Executar o Projeto

### Pré-requisitos

* **JDK 21+** instalado
* **Maven** 
* Banco de dados configurado no `application.properties em Mysql

### Passo a passo

1. Clone o repositório:
   ```bash
   git clone <url-do-repositorio>
   cd <pasta-do-projeto>
   ```
2. Configure a conexão com o banco de dados em 
`src/main/resources/application.properties`.

3. Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
4. A API estará disponível em `http://localhost:8080/api/user`.