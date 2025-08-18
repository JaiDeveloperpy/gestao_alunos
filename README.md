# 👨‍💻Desafio de Seleção – Sistema de Gestão de Alunos 👨‍💻

## 💻 Sobre o desafio: 💻

Este projeto é uma aplicação desenvolvida em Java para o Desafio de Seleção da UnMEP. O objetivo principal é criar um sistema que leia um arquivo JSON com 1000 registros de alunos e permita visualizar, filtrar e classificar esses dados.

A intenção é demonstrar minha capacidade de trabalhar com dados, organizar o código, implementar regras de negócio e apresentar uma interface funcional.

## 🚀 Tecnologias Utilizadas:

* **Java 21**: Linguagem de programação principal do projeto.
* **Maven**: Gerenciador de dependências e build do projeto.
* **Gson**: Biblioteca para manipulação de JSON.

### 📚 Estrutura do Projeto

├── src
│   ├── main
│   │   ├── java
│   │   │   ├── Controller
│   │   │   ├── Model
│   │   │   │   └── Aluno.java
│   │   │   ├── Service
│   │   │   │   └── AlunoService.java
│   │   │   ├── View
│   │   │   │   └── AlunoView.java
│   │   └── resources
│   │       └── alunos.json
├── test
├── target
├── .gitignore
├── pom.xml
└── README.md

## 💡 Como Executar

1.  **Pré-requisitos**: Certifique-se de ter o **Java 21** e o **Maven** instalados em sua máquina.
2.  **Clone o Repositório**:
    ```bash
    git clone [https://github.com/JaiDeveloperPy/gestao-alunos.git](https://github.com/JaiDeveloperPy/gestao-alunos.git)
    cd gestao-alunos
    ```
3.  **Construa o Projeto com Maven**:
    ```bash
    mvn clean install
    ```
    Este comando irá baixar as dependências e gerar o arquivo `.jar` na pasta `target`.
4.  **Execute a Aplicação**:
    ```bash
    java -jar target/gestao_alunos-1.0-SNAPSHOT.jar
    ```
