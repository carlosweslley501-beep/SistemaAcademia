# Sistema de Gerenciamento de Academia

Sistema desenvolvido em Java para gerenciar alunos e avaliações físicas de uma academia, utilizando banco de dados MySQL e integração com a API ViaCEP.

## 1. Sobre o projeto

O Sistema de Gerenciamento de Academia foi desenvolvido como projeto acadêmico para praticar conceitos de Programação Orientada a Objetos (POO), operações CRUD, conexão com banco de dados e consumo de API externa.

O sistema permite cadastrar, consultar, atualizar e excluir alunos e avaliações físicas por meio de um menu interativo no terminal.

## 2. Funcionalidades

### Gerenciamento de alunos

- Cadastrar alunos.
- Listar todos os alunos.
- Buscar aluno pelo ID.
- Atualizar dados de um aluno.
- Excluir aluno.

### Gerenciamento de avaliações físicas

- Cadastrar avaliação física para um aluno.
- Listar avaliações físicas.
- Buscar avaliação pelo ID.
- Atualizar avaliação física.
- Excluir avaliação física.
- Calcular automaticamente o IMC.

### Integração com API externa

O sistema utiliza a API ViaCEP para consultar o endereço do aluno a partir do CEP informado.

## 3. Tecnologias utilizadas

- Java 21
- Maven
- MySQL
- JDBC
- Gson
- API ViaCEP
- IntelliJ IDEA

## 4. Estrutura do banco de dados

O projeto utiliza o banco de dados `sistema_academia`, composto por duas tabelas relacionadas:

**Tabela `alunos`**

Armazena os dados pessoais e o endereço dos alunos.

**Tabela `avaliacoes_fisicas`**

Armazena os dados das avaliações físicas, incluindo peso, altura, IMC, data e observações.

### Relacionamento

Um aluno pode possuir várias avaliações físicas. Cada avaliação pertence a um único aluno.

Relacionamento: **1 para N (um para muitos).**

## 5. Configuração do banco de dados

Antes de executar o sistema, é necessário ter o MySQL instalado.

Crie o banco de dados:

```sql
CREATE DATABASE sistema_academia;
USE sistema_academia;
```

Crie a tabela de alunos:

```sql
CREATE TABLE alunos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    email VARCHAR(100),
    telefone VARCHAR(20),
    cep VARCHAR(9),
    rua VARCHAR(150),
    bairro VARCHAR(100),
    cidade VARCHAR(100),
    estado VARCHAR(2)
);
```

Crie a tabela de avaliações físicas:

```sql
CREATE TABLE avaliacoes_fisicas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    peso DOUBLE NOT NULL,
    altura DOUBLE NOT NULL,
    imc DOUBLE NOT NULL,
    data_avaliacao DATE NOT NULL,
    observacoes TEXT,
    aluno_id BIGINT NOT NULL,
    CONSTRAINT fk_avaliacao_aluno
    FOREIGN KEY (aluno_id)
    REFERENCES alunos(id)
    ON DELETE CASCADE
);
```

## 6. Configuração do arquivo .env

Na pasta principal do projeto, crie um arquivo chamado `.env`.

Adicione as configurações da conexão com o banco:

```dotenv
DB_URL=jdbc:mysql://localhost:3306/sistema_academia
DB_USER=root
DB_PASSWORD=
```

No campo `DB_PASSWORD`, informe a senha configurada no seu MySQL. Se o banco não possuir senha, deixe o campo vazio.

O arquivo `.env` contém configurações locais e não deve ser enviado ao GitHub.

O projeto também disponibiliza o arquivo `.env.example` como modelo de configuração.

## 7. Como executar o projeto

1. Instale o JDK 21.
2. Instale o MySQL Server.
3. Abra o projeto no IntelliJ IDEA.
4. Crie o banco de dados e as tabelas utilizando os comandos SQL deste README.
5. Configure o arquivo `.env`.
6. Aguarde o Maven carregar as dependências.
7. Execute a classe `MenuPrincipal.java`.

## 8. Menu principal

Ao executar o programa, será apresentado o seguinte menu:

```text
===== SISTEMA DE GERENCIAMENTO DE ACADEMIA =====

1 - Cadastrar aluno
2 - Listar alunos
3 - Buscar aluno por ID
4 - Atualizar aluno
5 - Excluir aluno

6 - Cadastrar avaliação física
7 - Listar avaliações físicas
8 - Buscar avaliação por ID
9 - Atualizar avaliação física
10 - Excluir avaliação física

0 - Sair
```

O usuário escolhe uma opção e informa os dados solicitados pelo sistema.

## 9. Validações

O sistema possui validações básicas para evitar o cadastro de informações incorretas, incluindo:

- Nome obrigatório.
- CPF com 11 dígitos e rejeição de sequências com todos os números iguais.
- Validação básica do formato do e-mail.
- CEP com 8 dígitos.
- Consulta do CEP na API ViaCEP.
- Peso maior que zero.
- Altura maior que zero e limitada a 3 metros.
- Identificação dos registros pelo ID.
- Confirmação antes da exclusão de registros.

## 10. Organização do projeto

```text
SistemaAcademia/
│
├── src/
│   └── main/
│       └── java/
│           └── br/
│               └── edu/
│                   └── poo/
│                       └── m0032/
│                           ├── database/
│                           │   └── Conexao.java
│                           │
│                           ├── model/
│                           │   ├── Aluno.java
│                           │   └── AvaliacaoFisica.java
│                           │
│                           ├── dao/
│                           │   ├── AlunoDAO.java
│                           │   └── AvaliacaoFisicaDAO.java
│                           │
│                           ├── service/
│                           │   └── ViaCepService.java
│                           │
│                           ├── MenuPrincipal.java
│                           └── TesteConexao.java
│
├── .env.example
├── .gitignore
├── pom.xml
└── README.md
```

## 11. Banco de dados e persistência

A persistência dos dados é realizada utilizando JDBC, permitindo que o sistema execute operações SQL diretamente no MySQL.

As classes DAO são responsáveis pelas operações de cadastro, consulta, atualização e exclusão dos registros.

## 12. API externa

O sistema utiliza a API pública ViaCEP para consultar informações de endereço.

Documentação: https://viacep.com.br/

## 13. Autor

Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos.

**Aluno:** Carlos Weslley

**Linguagem:** Java

**Banco de dados:** MySQL

**IDE:** IntelliJ IDEA