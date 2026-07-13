# Sistema de Gerenciamento de Motoristas e Veículos

Aplicação desktop desenvolvida em **Java** para gerenciamento de usuários, motoristas e veículos. O sistema implementa as operações completas de **CRUD (Create, Read, Update e Delete)** utilizando **Java Swing** para a interface gráfica e **SQLite** para persistência dos dados.

---

## Funcionalidades

- Cadastro de usuários
- Cadastro de motoristas
- Cadastro de veículos
- Edição de registros
- Exclusão de registros
- Consulta de informações
- Armazenamento em banco SQLite
- Criação automática das tabelas na primeira execução

---

## Tecnologias Utilizadas

- Java
- Java Swing
- SQLite
- JDBC
- Programação Orientada a Objetos (POO)

---

## Arquitetura

O projeto segue uma arquitetura em camadas, separando responsabilidades para facilitar manutenção e evolução.

```
┌─────────────────────┐
│     Interface       │
│     Java Swing      │
└─────────┬───────────┘
          │
          ▼
┌─────────────────────┐
│   Regras de Negócio │
└─────────┬───────────┘
          │
          ▼
┌─────────────────────┐
│ DAO (JDBC + SQLite) │
└─────────┬───────────┘
          │
          ▼
┌─────────────────────┐
│     Banco SQLite    │
└─────────────────────┘
```

---

## Como Executar

### Pré-requisitos

- Java JDK 17 ou superior
- IDE (IntelliJ IDEA, Eclipse ou NetBeans)

### Passos

1. Clone o repositório

```bash
git clone https://github.com/lucasngordon/Registro_Usuario_CRUD.git
```

2. Abra o projeto na IDE.

3. Execute a classe principal (`Main.java`).

4. O banco SQLite será criado automaticamente caso ainda não exista.

---

## Conceitos Aplicados

- Programação Orientada a Objetos
- CRUD
- Persistência de Dados
- JDBC
- SQLite
- Interface Gráfica
- Organização em Camadas

---
