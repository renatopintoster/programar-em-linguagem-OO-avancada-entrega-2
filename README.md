# Biblioteca de Jogos — Java + JDBC (MySQL / MariaDB)

Projeto referente à segunda entrega da disciplina **Programar em Linguagem Orientada à Objeto Avançada**, do curso superior de Análise e Desenvolvimento de Sistemas.

Equipe:
Renato Pinto Cavalcanti, matrícula: 2615050032

## Resumo

Evolução do sistema da Entrega 1: o armazenamento em vetor (`FilaCircular`) foi substituído por persistência em banco de dados relacional (MySQL) utilizando JDBC e o padrão DAO.

O banco possui duas tabelas relacionadas por chave estrangeira (`plataformas` e `jogos`), e ambas contam com todas as operações CRUD no menu interativo:

- **SELECT todos** (`listarTodos`)
- **SELECT por ID** (`buscarPorId`)
- **INSERT** (`inserir`)
- **UPDATE** (`atualizar`)
- **DELETE** (`deletar`)

## Estrutura do Projeto

```text
├── db.properties.example          # Modelo de configuração da conexão JDBC
├── lib/
│   └── mysql-connector-j-9.1.0.jar
├── sql/
│   └── schema.sql                 # Script de criação do banco, tabelas e dados iniciais (DBeaver)
└── src/
    ├── application/
    │   └── BibliotecaJogos.java   # Classe principal com o menu interativo CRUD
    ├── dao/
    │   ├── JogoDAO.java           # Queries JDBC para a tabela jogos (com JOIN em plataformas)
    │   └── PlataformaDAO.java     # Queries JDBC para a tabela plataformas
    ├── db/
    │   ├── DatabaseConnection.java# Gerenciamento da conexão JDBC via db.properties
    │   └── DbException.java       # Exceção para erros de acesso ao banco
    └── entities/
        ├── Jogo.java              # Entidade Jogo
        └── Plataforma.java        # Entidade Plataforma
```