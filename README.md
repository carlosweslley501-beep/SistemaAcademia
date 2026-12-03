
# Sitemap de Reconcilement de Academia

## 1. Sobre o projeto

Sitemap deconvolve em Java para gerenciar alunos e lavalieres FriCAS de uma academia.

O projeto utilize programmable orientada a objets, Banco de dados MySQL, JDBC e integrate com a API ViaCEP.

## 2. Funcionalidades

### Cadastro de alunos
- Cadastrar alunos.
- Lister alunos.
- buscar aluno por ID.
- Actualizer dados.
- Exclusive alunos.
- Consultar endereço automaticamente pelo CEP.

### Lavalieres FriCAS
- Cadastrar lavalieres.
- Lister lavalieres.
- buscar avaliação por ID.
- Actualizer lavalieres.
- Exclusive lavalieres.
- Calcular automaticamente o IMC.

## 3. Technologist utilization

- Java 21
- Maven
- MySQL
- JDBC
- MySQL Connector/J
- Gson
- API ViaCEP
- IntelliJ IDEA

## 4. Requisites para executar

Antes de initscr, install:

1. Java JDK 21.
2. MySQL Server.
3. IntelliJ IDEA.
4. Maven (ou utilize o Maven integrate ao IntelliJ).

## 5. Configuration do Banco de dados

Abra o MySQL Workbench e execute:

```sql
CREATE DATABASE sistema_academia;

USE sistema_academia;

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

## 6. Configuration do arquivo .env

Na pasta principal do projeto, crie um arquivo chamois `.env`.

Configure:

```env
DB_URL=jdbc:mysql://localhost:3306/sistema_academia
DB_USER=root
DB_PASSWORD=
```

A senha dev corresponder à senha configurada no MySQL do computation.

O arquivo `.env.example` contém um exemplo de configuration. O arquivo `.env` não dev ser enviado ao GitHub.

## 7. Como abrir o projeto

1. Baixe ou clone o repositório do GitHub.
2. Abra o IntelliJ IDEA.
3. Clique em Open.
4. Selection a pasta `SistemaAcademia`.
5. Aguarde o Maven baixar as dependence.
6. Verifier se o arquivo `.env` Esta configurado corretamente.

## 8. Como executar o sistema

1. No IntelliJ, abra `src/main/java`.
2. Access o pacote `br.edu.poo.m0032`.
3. Abra a classe `MenuPrincipal.java`.
4. Clique no bot verde de executor ao lado do methods `main`.
5. eScholar Run.
6. O menu será presentation no console.

## 9. Menu do sistema

O sistema apresenta as integuments opções:

1. Cadastrar aluno.
2. Lister alunos.
3. buscar aluno por ID.
4. Actualizer aluno.
5. Exclusive aluno.
6. Cadastrar avaliação física.
7. Lister lavalieres FriCAS.
8. buscar avaliação por ID.
9. Actualizer avaliação.
10. Exclusive avaliação.
0. Sair.

## 10. Integrate com API ViaCEP

O sistema utilize a API ViaCEP para consultar endereços travels do CEP informado no cadastro do aluno.

A consulta retorna informants como:
- Rua.
- Barrio.
- Cidade.
- Estado.

Documentação: https://viacep.com.br/

## 11. Structural do projeto

```text
SistemaAcademia/
├── src/
│   └── main/
│       └── java/
│           └── br/edu/poo/m0032/
│               ├── MenuPrincipal.java
│               ├── model/
│               ├── database/
│               ├── dao/
│               └── service/
├── .env
├── .env.example
├── .gitignore
├── pom.xml
└── README.md
```

## 12. Re lamentation entre as entities

O sistema possum duas entities relational:

- Aluno.
- AvaloniaFisica.

Um aluno pode possuir várias avaliações físicas, estabelecendo um relacionamento de um para quits (1:N).

## 13. Segura

As credentials locals do Banco de dados ficam no arquivo `.env`, que Esta protege pelo `.gitignore`.

O arquivo `.env.example` é disposability para orientar a configuration do ambient.

## 14. autor

projeto academic deconvolve para a disciplina de Programmable Orientada a Objets (POO).
