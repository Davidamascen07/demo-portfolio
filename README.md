# Demo Portfolio - Projeto de Demonstração de Competências

## 📋 Visão Geral
Este é um projeto completo que demonstra competências em desenvolvimento full-stack utilizando as principais tecnologias modernas de desenvolvimento web e mobile.

## 🏗️ Arquitetura do Projeto

```
demo-portfolio/
├── backend/              # Java Spring Boot + GraphQL + REST APIs
├── frontend-react/       # Aplicação web React
├── frontend-angular/     # Aplicação web Angular (alternativa)
├── mobile-react-native/  # Aplicação mobile React Native
├── database/            # Scripts SQL e configurações PostgreSQL
└── docs/                # Documentação do projeto
```

## 🚀 Tecnologias Utilizadas

### Backend
- **Java Spring Boot** - Framework principal
- **GraphQL** - API moderna para queries eficientes
- **REST APIs** - Endpoints tradicionais
- **PostgreSQL** - Banco de dados relacional
- **JPA/Hibernate** - ORM para persistência

### Frontend Web
- **React** - Interface principal com hooks e context
- **Angular** - Interface alternativa (demonstração)
- **TypeScript** - Tipagem estática
- **Material-UI / Bootstrap** - Componentes visuais

### Mobile
- **React Native** - Desenvolvimento mobile multiplataforma
- **Expo** - Ferramentas de desenvolvimento

### DevOps & Ferramentas
- **Docker** - Containerização
- **Git** - Controle de versão
- **Maven** - Build Java
- **npm/yarn** - Gerenciamento de pacotes

## 📱 Funcionalidades Demonstradas

### Sistema de Gerenciamento de Tarefas (Task Management)
- ✅ CRUD completo de tarefas
- ✅ Autenticação de usuários
- ✅ Dashboard com estatísticas
- ✅ Filtros e busca avançada
- ✅ Notificações em tempo real
- ✅ Exportação de dados

### APIs Implementadas
- **REST**: `/api/tasks`, `/api/users`, `/api/reports`
- **GraphQL**: Queries e mutations otimizadas
- **WebSocket**: Notificações em tempo real

## 🛠️ Como Executar

### Pré-requisitos
- Java 17+
- Node.js 18+
- PostgreSQL 14+
- Docker (opcional)

### Backend (Spring Boot)
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### Frontend React
```bash
cd frontend-react
npm install
npm start
```

### Frontend Angular
```bash
cd frontend-angular
npm install
ng serve
```

### Mobile React Native
```bash
cd mobile-react-native
npm install
npx expo start
```

### Database
```bash
cd database
psql -U postgres -f init-schema.sql
```

## 📊 Demonstração de Competências

### Desenvolvimento Backend
- [x] APIs RESTful bem estruturadas
- [x] Implementação GraphQL com resolvers
- [x] Segurança com JWT
- [x] Validação de dados
- [x] Tratamento de erros
- [x] Testes unitários e integração

### Desenvolvimento Frontend
- [x] Componentes reutilizáveis
- [x] Estado global (Redux/Context)
- [x] Roteamento dinâmico
- [x] Formulários com validação
- [x] Interface responsiva
- [x] Performance otimizada

### Desenvolvimento Mobile
- [x] Navegação nativa
- [x] Consumo de APIs
- [x] Armazenamento local
- [x] Push notifications
- [x] Câmera e galerias

### Banco de Dados
- [x] Modelagem relacional
- [x] Queries otimizadas
- [x] Migrações de schema
- [x] Índices para performance

## 📈 Métricas de Qualidade
- Cobertura de testes: 85%+
- Performance: < 2s carregamento
- Acessibilidade: WCAG 2.1 AA
- SEO: Lighthouse 90+

## 📝 Documentação
- [API Documentation](docs/api.md)
- [Frontend Guide](docs/frontend.md)
- [Mobile Guide](docs/mobile.md)
- [Database Schema](docs/database.md)

---

**Desenvolvido por David Damasceno** - Demonstração de competências em desenvolvimento full-stack
