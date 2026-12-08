# 💰 Finance Manager

Sistema desktop de gerenciamento financeiro pessoal desenvolvido em Java, com o objetivo de facilitar o controle de receitas, despesas e organização financeira.

## 📌 Sobre o projeto

O Finance Manager permite que o usuário gerencie suas movimentações financeiras, organize categorias, acompanhe seu saldo e visualize relatórios com informações sobre sua vida financeira.

O projeto foi desenvolvido utilizando conceitos de Programação Orientada a Objetos, arquitetura MVC e persistência de dados com Hibernate.

## 🚀 Funcionalidades

- Cadastro, edição e exclusão de categorias.
- Cadastro, edição e exclusão de movimentações.
- Controle de receitas e despesas.
- Filtros por data, categoria e tipo de movimentação.
- Dashboard com saldo, receitas e despesas.
- Relatórios financeiros com gráficos.
- Tela de configurações.
- Teste de conexão com o banco de dados.

## 🛠️ Tecnologias utilizadas

- Java 21
- Java Swing
- Maven
- Hibernate ORM 6.6
- MariaDB 10.11
- JDBC
- Eclipse IDE
- Git e GitHub

## 🏗️ Arquitetura

O projeto utiliza uma organização baseada no padrão MVC e na separação de responsabilidades:

- **Model:** entidades e regras de representação dos dados.
- **View:** interfaces gráficas desenvolvidas com Swing.
- **Controller:** comunicação entre as telas e a camada de serviço.
- **Service:** validações e regras de negócio.
- **DAO:** operações de persistência no banco de dados.
- **Util:** configurações e inicialização do Hibernate.

## 🗄️ Banco de dados

O sistema utiliza MariaDB para armazenar as informações.

Para configurar a conexão:

1. Crie um banco de dados chamado `finance_manager`.
2. Copie o arquivo `hibernate.cfg.example.xml`.
3. Renomeie a cópia para `hibernate.cfg.xml`.
4. Informe seu usuário e senha do MariaDB.
5. Execute o projeto.

O Hibernate está configurado para atualizar automaticamente a estrutura das tabelas durante o desenvolvimento.

## ▶️ Como executar

1. Clone este repositório.
2. Importe o projeto no Eclipse como um projeto Maven existente.
3. Configure o banco de dados MariaDB.
4. Configure o arquivo `hibernate.cfg.xml`.
5. Aguarde o Maven baixar as dependências.
6. Execute a classe principal do sistema.

## 🎯 Objetivo

Este projeto foi desenvolvido como parte da minha evolução acadêmica e profissional em Ciência da Computação, colocando em prática conhecimentos de Java, Programação Orientada a Objetos, desenvolvimento desktop, persistência de dados e arquitetura de software.

## 📸 Screenshots

### Visão Geral
![Dashboard](screenshots/dashboard.png)

### Movimentações
![Movimentações](screenshots/movimentacoes.png)

### Categorias
![Categorias](screenshots/categorias.png)

### Relatórios
![Relatórios](screenshots/relatorios.png)

### Configurações
![Configurações](screenshots/configuracoes.png)


---

Desenvolvido por **Julio Cesar Rubini**.
