# API Documentation

## Visão Geral
Esta documentação descreve as APIs REST e GraphQL do Demo Portfolio, um sistema de gerenciamento de tarefas desenvolvido como demonstração de competências.

## Base URL
- **REST API**: `http://localhost:8080/api`
- **GraphQL**: `http://localhost:8080/graphql`
- **GraphiQL**: `http://localhost:8080/graphiql`

## Autenticação
Todas as rotas protegidas requerem um token JWT no header:
```
Authorization: Bearer <token>
```

## REST API Endpoints

### Autenticação

#### POST /api/auth/login
Realiza login do usuário.

**Request:**
```json
{
  "email": "demo@daviddamasceno.com",
  "password": "demo123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": 1,
    "name": "David Damasceno",
    "email": "demo@daviddamasceno.com",
    "role": "ADMIN"
  }
}
```

#### POST /api/auth/register
Registra novo usuário.

#### GET /api/auth/me
Retorna dados do usuário atual.

### Tasks

#### GET /api/tasks
Lista todas as tarefas do usuário.

**Query Parameters:**
- `page`: Número da página (default: 0)
- `size`: Itens por página (default: 10)
- `sort`: Campo para ordenação (default: createdAt)

**Response:**
```json
{
  "content": [
    {
      "id": 1,
      "title": "Configurar Backend Spring Boot",
      "description": "Implementar APIs REST e GraphQL",
      "status": "COMPLETED",
      "priority": "HIGH",
      "dueDate": "2025-08-06T10:00:00",
      "createdAt": "2025-08-04T14:30:00",
      "updatedAt": null,
      "completedAt": "2025-08-04T16:00:00",
      "assignedTo": {
        "id": 1,
        "name": "David Damasceno",
        "email": "demo@daviddamasceno.com"
      }
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10
  },
  "totalElements": 8,
  "totalPages": 1
}
```

#### GET /api/tasks/{id}
Busca tarefa por ID.

#### POST /api/tasks
Cria nova tarefa.

**Request:**
```json
{
  "title": "Nova Tarefa",
  "description": "Descrição da tarefa",
  "priority": "MEDIUM",
  "dueDate": "2025-08-10T10:00:00"
}
```

#### PUT /api/tasks/{id}
Atualiza tarefa existente.

#### DELETE /api/tasks/{id}
Remove tarefa.

#### GET /api/tasks/search?query={text}
Busca tarefas por texto.

#### GET /api/tasks/status/{status}
Lista tarefas por status.

**Status válidos:** PENDING, IN_PROGRESS, COMPLETED, CANCELLED

#### PATCH /api/tasks/{id}/status
Atualiza apenas o status da tarefa.

**Request:**
```json
{
  "status": "COMPLETED"
}
```

#### GET /api/tasks/overdue
Lista tarefas atrasadas.

#### GET /api/tasks/stats
Retorna estatísticas das tarefas.

**Response:**
```json
{
  "total": 8,
  "pending": 3,
  "inProgress": 2,
  "completed": 3,
  "cancelled": 0,
  "overdue": 1
}
```

## GraphQL API

### Schema
```graphql
type Query {
    tasks: [Task!]!
    task(id: ID!): Task
    tasksByStatus(status: String!): [Task!]!
}

type Mutation {
    createTask(input: TaskInput!): Task!
    updateTask(id: ID!, input: TaskInput!): Task!
    deleteTask(id: ID!): Boolean!
}
```

### Exemplos de Queries

#### Buscar todas as tarefas
```graphql
query {
  tasks {
    id
    title
    description
    status
    priority
    createdAt
    assignedTo {
      name
      email
    }
  }
}
```

#### Buscar tarefa por ID
```graphql
query {
  task(id: "1") {
    id
    title
    description
    status
    priority
    dueDate
    createdAt
    assignedTo {
      name
    }
  }
}
```

#### Criar nova tarefa
```graphql
mutation {
  createTask(input: {
    title: "Nova Tarefa GraphQL"
    description: "Criada via GraphQL"
    priority: "HIGH"
  }) {
    id
    title
    status
    createdAt
  }
}
```

#### Atualizar tarefa
```graphql
mutation {
  updateTask(id: "1", input: {
    title: "Tarefa Atualizada"
    description: "Descrição atualizada"
    priority: "URGENT"
  }) {
    id
    title
    updatedAt
  }
}
```

## Códigos de Status

- **200 OK**: Sucesso
- **201 Created**: Recurso criado
- **204 No Content**: Sucesso sem conteúdo
- **400 Bad Request**: Dados inválidos
- **401 Unauthorized**: Não autenticado
- **403 Forbidden**: Não autorizado
- **404 Not Found**: Recurso não encontrado
- **500 Internal Server Error**: Erro do servidor

## Tratamento de Erros

### REST API
```json
{
  "timestamp": "2025-08-04T14:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Título é obrigatório",
  "path": "/api/tasks"
}
```

### GraphQL
```json
{
  "data": null,
  "errors": [
    {
      "message": "Task não encontrada",
      "locations": [{"line": 2, "column": 3}],
      "path": ["task"]
    }
  ]
}
```

## Rate Limiting
- 100 requests por minuto por IP
- 1000 requests por hora por usuário autenticado

## Versionamento
A API atualmente está na versão 1.0. Futuras versões serão versionadas via URL:
- `/api/v2/tasks`
