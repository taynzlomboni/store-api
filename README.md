# Store API - Sistema de Gerenciamento de Loja Online

Uma API REST robusta e escalável desenvolvida em Spring Boot para gerenciar clientes, produtos e pedidos de uma loja online. Inclui documentação automática via OpenAPI/Swagger, tratamento de exceções, testes unitários e relatórios de vendas.

## 🚀 Características

- **Gerenciamento de Clientes**: CRUD completo com validação de email
- **Catálogo de Produtos**: Cadastro, atualização e busca por nome
- **Sistema de Pedidos**: Criação e rastreamento com status
- **Relatórios de Vendas**: Estatísticas e métricas de vendas
- **Documentação OpenAPI**: Swagger UI integrado
- **Tratamento de Exceções**: Respostas padronizadas
- **Testes Unitários**: Cobertura de serviços e mappers
- **CORS Habilitado**: Suporte a requisições cross-origin
- **Banco de Dados H2**: Banco em memória para testes rápidos
- **Lombok**: Redução de código boilerplate
- **Validação**: Constraint validation do Jakarta
- **Logging**: SLF4J integrado

## 📋 Pré-requisitos

- Java 17+
- Maven 3.6+
- Git

## 🔧 Como Executar

### 1. Clone o repositório
```bash
git clone <seu-repositorio>
cd store-api
```

### 2. Compile o projeto
```bash
./mvnw clean compile
```

### 3. Execute a aplicação
```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## 📚 Documentação da API

### Swagger UI
Acesse a documentação interativa em: http://localhost:8080/swagger-ui.html

### OpenAPI JSON
Schema completo disponível em: http://localhost:8080/v3/api-docs

### Health Check
Verifique o status da aplicação em: http://localhost:8080/health

## 🔌 Endpoints Principais

### Clientes
- `POST /api/clientes` - Criar cliente
- `GET /api/clientes` - Listar clientes
- `GET /api/clientes/{id}` - Obter cliente por ID
- `PUT /api/clientes/{id}` - Atualizar cliente
- `DELETE /api/clientes/{id}` - Deletar cliente

### Produtos
- `POST /api/produtos` - Criar produto
- `GET /api/produtos` - Listar produtos (com filtro por nome)
- `GET /api/produtos/{id}` - Obter produto por ID
- `PUT /api/produtos/{id}` - Atualizar produto
- `DELETE /api/produtos/{id}` - Deletar produto

### Pedidos
- `POST /api/pedidos` - Criar pedido
- `GET /api/pedidos` - Listar pedidos (com filtro por status)
- `GET /api/pedidos/{id}` - Obter pedido por ID
- `GET /api/pedidos/cliente/{clienteId}` - Listar pedidos de um cliente
- `PATCH /api/pedidos/{id}/status` - Atualizar status
- `DELETE /api/pedidos/{id}` - Deletar pedido

### Relatórios
- `GET /api/relatorios/vendas` - Relatório de vendas por período
- `GET /api/relatorios/resumo` - Resumo geral da loja

## 📊 Estrutura do Projeto

```
store-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/store/
│   │   │   ├── config/          # Configurações (OpenAPI, CORS)
│   │   │   ├── controller/      # Controladores REST
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── exception/       # Exceções customizadas e handler
│   │   │   ├── listener/        # Entity Listeners (JPA)
│   │   │   ├── mapper/          # Mapeadores DTO <-> Entity
│   │   │   ├── model/           # Entidades JPA
│   │   │   ├── repository/      # Repositórios Spring Data
│   │   │   ├── service/         # Lógica de negócio
│   │   │   ├── util/            # Utilitários
│   │   │   └── StoreApiApplication.java  # Classe principal
│   │   └── resources/
│   │       └── application.properties     # Configurações
│   └── test/
│       └── java/com/example/store/        # Testes unitários
├── pom.xml                      # Dependências Maven
└── README.md                    # Este arquivo
```

## 🔐 Tratamento de Erros

A API retorna respostas padronizadas para erros:

```json
{
  "status": 404,
  "mensagem": "Cliente não encontrado com id: 999",
  "timestamp": "2025-12-26T10:30:00"
}
```

### Códigos de Resposta
- `200 OK` - Sucesso
- `201 Created` - Recurso criado
- `204 No Content` - Sucesso sem conteúdo
- `400 Bad Request` - Validação falhou
- `404 Not Found` - Recurso não encontrado
- `409 Conflict` - Conflito (ex: email duplicado)
- `500 Internal Server Error` - Erro no servidor

## 🧪 Testes

Execute os testes unitários:
```bash
./mvnw test
```

Executar testes de uma classe específica:
```bash
./mvnw test -Dtest=ClienteServiceTest
```

## 📦 Dependências Principais

- Spring Boot 3.2.6
- Spring Data JPA
- Validation (Jakarta)
- Lombok
- H2 Database
- SpringDoc OpenAPI 2.1.0
- JUnit 5
- Mockito

## 📝 Histórico de Commits

1. **Initial commit** - Projeto Store API com modelos básicos
2. **Commit 1** - Adicionar repositórios, serviços e lógica de negócio
3. **Commit 2** - Adicionar tratamento de exceções e controllers REST
4. **Commit 3** - Adicionar DTOs e mapeadores
5. **Commit 4** - Adicionar configurações OpenAPI, CORS e utilitários
6. **Commit 5** - Adicionar testes unitários para services e mappers
7. **Commit 6** - Melhorar modelos com índices JPA, constraints e otimizações
8. **Commit 7** - Adicionar endpoints de relatórios e health check

## 🎯 Próximas Melhorias

- [ ] Autenticação e autorização (JWT)
- [ ] Paginação nas listagens
- [ ] Cache com Redis
- [ ] Integração com banco de dados PostgreSQL
- [ ] Deploy com Docker
- [ ] CI/CD com GitHub Actions
- [ ] Testes de integração
- [ ] Auditoria de alterações

## 📄 Licença

Este projeto está sob a licença Apache 2.0.

## 👨‍💻 Autor

Desenvolvido como exemplo de portfolio.

## 📞 Suporte

Para dúvidas ou sugestões, entre em contato através do email de suporte.
