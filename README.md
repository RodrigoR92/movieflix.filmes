# MovieFlix 🎬

MovieFlix é uma **API REST** desenvolvida em **Spring Boot** que gerencia um catálogo de filmes com suporte a múltiplas plataformas de streaming, autenticação por JWT e categorização de conteúdo.

---

## 🎯 Funcionalidades

- **Autenticação e Autorização**: Sistema de login com geração de tokens JWT
- **Gerenciamento de Filmes**: CRUD completo de filmes com informações detalhadas
- **Categorização**: Organização de filmes por categorias
- **Streaming**: Associação de filmes com múltiplas plataformas de streaming
- **Gerenciamento de Usuários**: Criação e gestão de perfis de usuários
- **Validação de Dados**: Validação robusta em todas as requisições
- **Tratamento de Erros**: Respostas de erro estruturadas e informativas

---

## 🛠 Tecnologias Utilizadas

- **Java 21**: Linguagem de programação
- **Spring Boot 4.1.1**: Framework web
- **Spring Data JPA**: ORM para acesso a dados
- **Spring Security**: Segurança e autenticação
- **JWT (JSON Web Token)**: Autenticação stateless
- **PostgreSQL**: Banco de dados relacional
- **Flyway**: Versionamento e migração de banco de dados
- **Lombok**: Redução de boilerplate
- **Maven**: Gerenciamento de dependências

---

## 📋 Pré-requisitos

- **Java 21** ou superior
- **Maven 3.8+**
- **PostgreSQL 12+**
- **Git**

---

## 🚀 Como Executar

### 1. Clonar o Repositório
```bash
git clone https://github.com/seu-usuario/movieflix.git
cd movieflix
```

### 2. Configurar Banco de Dados

Criar um banco de dados PostgreSQL:
```sql
CREATE DATABASE movieflix;
```

Atualizar as credenciais no arquivo `application.properties` (ou `application.yml`):
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/movieflix
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=validate
```

### 3. Executar Migrações (Flyway)

O Flyway executará automaticamente as migrações ao iniciar a aplicação.

### 4. Compilar e Executar

```bash
./mvnw clean install
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

---

## 📚 Endpoints da API

### Autenticação
- `POST /api/auth/login` - Fazer login
- `POST /api/auth/register` - Registrar novo usuário

### Filmes
- `GET /api/movies` - Listar todos os filmes
- `GET /api/movies/{id}` - Obter filme por ID
- `POST /api/movies` - Criar novo filme
- `PUT /api/movies/{id}` - Atualizar filme
- `DELETE /api/movies/{id}` - Deletar filme

### Categorias
- `GET /api/categories` - Listar categorias
- `GET /api/categories/{id}` - Obter categoria por ID
- `POST /api/categories` - Criar categoria
- `PUT /api/categories/{id}` - Atualizar categoria
- `DELETE /api/categories/{id}` - Deletar categoria

### Streaming
- `GET /api/streaming` - Listar plataformas de streaming
- `GET /api/streaming/{id}` - Obter streaming por ID
- `POST /api/streaming` - Criar plataforma
- `PUT /api/streaming/{id}` - Atualizar plataforma
- `DELETE /api/streaming/{id}` - Deletar plataforma

---

## 🔐 Autenticação

A API utiliza **JWT (JSON Web Token)** para autenticação. 

### Fluxo de Autenticação

1. **Fazer Login**:
```bash
POST /api/auth/login
Content-Type: application/json

{
  "email": "usuario@email.com",
  "password": "senha123"
}
```

2. **Resposta**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "expiresIn": 3600
}
```

3. **Usar Token**: Adicionar o token no header das requisições subsequentes:
```bash
Authorization: Bearer {token}
```

---

## 📂 Estrutura do Projeto

```
movieflix/
├── src/
│   ├── main/
│   │   ├── java/com/movieflix/filmes/
│   │   │   ├── config/                 # Configurações da aplicação
│   │   │   ├── controller/             # Controllers REST
│   │   │   ├── entity/                 # Entidades JPA
│   │   │   ├── repository/             # Repositórios (Data Access Layer)
│   │   │   ├── service/                # Serviços (Business Logic)
│   │   │   └── MovieflixApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/migration/           # Scripts SQL do Flyway
│   └── test/                           # Testes unitários e de integração
├── pom.xml                             # Dependências Maven
└── README.md
```

---

## 🔧 Configurações

### application.properties

```properties
# Servidor
server.port=8080
server.servlet.context-path=/api

# Banco de Dados
spring.datasource.url=jdbc:postgresql://localhost:5432/movieflix
spring.datasource.username=postgres
spring.datasource.password=password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect

# JWT
app.jwt.secret=sua-chave-secreta-aqui
app.jwt.expiration=86400000 # 24 horas em milissegundos

# Flyway
spring.flyway.baseline-on-migrate=true
```

---

## 🧪 Testes

Executar todos os testes:
```bash
./mvnw test
```

Executar com cobertura:
```bash
./mvnw clean test jacoco:report
```

---

## 📝 Exemplos de Requisições

### 1. Registrar Usuário
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "João Silva",
    "email": "joao@email.com",
    "password": "senha123"
  }'
```

### 2. Fazer Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "joao@email.com",
    "password": "senha123"
  }'
```

### 3. Listar Filmes (com autenticação)
```bash
curl -X GET http://localhost:8080/api/movies \
  -H "Authorization: Bearer {seu-token-jwt}"
```

### 4. Criar Filme
```bash
curl -X POST http://localhost:8080/api/movies \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {seu-token-jwt}" \
  -d '{
    "title": "Inception",
    "description": "Um ladrão que rouba segredos corporativos...",
    "releaseYear": 2010,
    "duration": 148,
    "categoryId": 1,
    "streamingId": 1
  }'
```

---

## 🐛 Tratamento de Erros

A API retorna respostas de erro estruturadas:

```json
{
  "timestamp": "2024-01-15T10:30:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Email já cadastrado",
  "path": "/api/auth/register"
}
```

Códigos de status utilizados:
- `200 OK`: Requisição bem-sucedida
- `201 Created`: Recurso criado com sucesso
- `204 No Content`: Requisição bem-sucedida sem corpo de resposta
- `400 Bad Request`: Dados inválidos
- `401 Unauthorized`: Não autenticado
- `403 Forbidden`: Sem permissão
- `404 Not Found`: Recurso não encontrado
- `500 Internal Server Error`: Erro no servidor

---

## 🤝 Contribuindo

1. Faça um Fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

---

## 📄 Licença

Este projeto está licenciado sob a MIT License - veja o arquivo LICENSE para detalhes.

---

## 📧 Suporte

Para dúvidas ou problemas, abra uma issue no repositório ou entre em contato através do email.

---

## 🎓 Aprendizado

Este projeto demonstra boas práticas em desenvolvimento de APIs REST com Spring Boot, incluindo:
- Arquitetura em camadas (Controller → Service → Repository)
- Autenticação e autorização com JWT
- Validação de dados com Bean Validation
- Tratamento global de exceções
- Migração de banco de dados com Flyway
- Testes unitários e de integração

---

**Desenvolvido com ❤️ usando Spring Boot**
