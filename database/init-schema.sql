-- Demo Portfolio Database Schema
-- PostgreSQL Database

-- Create database
CREATE DATABASE demo_portfolio;

-- Use the database
\c demo_portfolio;

-- Create users table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    is_active BOOLEAN DEFAULT true
);

-- Create tasks table
CREATE TABLE tasks (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    priority VARCHAR(20) NOT NULL DEFAULT 'MEDIUM',
    due_date TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    completed_at TIMESTAMP,
    user_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_tasks_user_id ON tasks(user_id);
CREATE INDEX idx_tasks_status ON tasks(status);
CREATE INDEX idx_tasks_priority ON tasks(priority);
CREATE INDEX idx_tasks_due_date ON tasks(due_date);
CREATE INDEX idx_tasks_created_at ON tasks(created_at);
CREATE INDEX idx_users_email ON users(email);

-- Insert demo user
INSERT INTO users (name, email, password, role) VALUES 
('David Damasceno', 'demo@daviddamasceno.com', '$2a$10$8K9IWXXgRKtHyQF8GqWJ6OE1CqY7N3B8F4A5P6Q9R2S7T8U0V1W2X3', 'ADMIN');

-- Insert demo tasks
INSERT INTO tasks (title, description, status, priority, user_id, due_date) VALUES 
('Configurar Backend Spring Boot', 'Implementar APIs REST e GraphQL para gerenciamento de tarefas', 'COMPLETED', 'HIGH', 1, NOW() - INTERVAL '2 days'),
('Desenvolver Frontend React', 'Criar interface responsiva com Material-UI para consumo das APIs', 'IN_PROGRESS', 'HIGH', 1, NOW() + INTERVAL '1 day'),
('Implementar Autenticação JWT', 'Adicionar sistema de login e controle de acesso', 'COMPLETED', 'URGENT', 1, NOW() - INTERVAL '1 day'),
('Criar App Mobile React Native', 'Desenvolver versão mobile da aplicação', 'PENDING', 'MEDIUM', 1, NOW() + INTERVAL '3 days'),
('Configurar Banco PostgreSQL', 'Modelar schema e configurar relacionamentos', 'COMPLETED', 'HIGH', 1, NOW() - INTERVAL '3 days'),
('Implementar Testes Unitários', 'Adicionar cobertura de testes para backend e frontend', 'PENDING', 'MEDIUM', 1, NOW() + INTERVAL '5 days'),
('Deploy em Produção', 'Configurar Docker e deploy em ambiente de produção', 'PENDING', 'LOW', 1, NOW() + INTERVAL '7 days'),
('Documentação da API', 'Criar documentação completa das APIs REST e GraphQL', 'IN_PROGRESS', 'MEDIUM', 1, NOW() + INTERVAL '2 days');

-- Create function to update updated_at timestamp
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

-- Create triggers to automatically update updated_at
CREATE TRIGGER update_users_updated_at BEFORE UPDATE ON users
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_tasks_updated_at BEFORE UPDATE ON tasks
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
