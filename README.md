# 📚 API REST de Livros — Guia Prático & Estudo Dirigido

> **Um projeto pedagógico focado no aprendizado de Arquitetura em Camadas, DTOs e na construção passo a passo de uma API REST.**

---

## 🎯 Sobre o Projeto

Este repositório foi desenvolvido com **fins exclusivamente educativos**. O objetivo principal não é apenas entregar um CRUD de livros funcional, mas **mapear e documentar todo o fluxo de desenvolvimento de uma API REST profissional**, servindo como material de consulta e estudo.

O grande diferencial deste projeto está no **histórico de commits**: cada passo da construção foi registrado de forma extremamente detalhada, explicando o *porquê* de cada classe, anotação e tomada de decisão arquitetural.

---

## 🏗️ Arquitetura e Padrões de Projeto

A aplicação segue a **Arquitetura em Camadas (Layered Architecture)**, garantindo a separação de responsabilidades e desacoplamento do código:
┌─────────────────────────────────────────────────────────┐
│              Controller (Camada de Exposição)           │
│   - Recebe as requisições HTTP (Endpoints REST)          │
│   - Utiliza DTOs para validação e tráfego de dados       │
└───────────────────────────┬─────────────────────────────┘
│
▼
┌─────────────────────────────────────────────────────────┐
│                Service (Camada de Negócio)              │
│   - Contém as regras de negócio e validações            │
│   - Converte DTOs em Entidades e vice-versa             │
└───────────────────────────┬─────────────────────────────┘
│
▼
┌─────────────────────────────────────────────────────────┐
│              Repository (Camada de Persistência)        │
│   - Comunicação direta com o Banco de Dados             │
│   - Executa consultas e operações CRUD                  │
└─────────────────────────────────────────────────────────┘

### 💡 Por que DTOs (Data Transfer Objects)?
* **Segurança:** Evita expor diretamente o modelo de dados do banco.
* **Validação:** Permite aplicar regras de validação direto no payload da requisição.
* **Flexibilidade:** Transmite apenas os campos necessários para cada operação (ex: criação vs. resposta).

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java
* **Banco de Dados:** MySQL
* **Gerenciador de Dependências:** Maven

---

## 📍 Endpoints da API

A API disponibiliza os seguintes endpoints para gerenciamento de livros:

| Método | Endpoint           | Descrição                         | Body (Request)       | Status |
| :---   | :---               | :---                              | :---                 | :---   |
| `POST` | `/api/criar-livro` | Cadastra um novo livro            | `LivroRequestDTO`     | `201`  |
| `GET`  | `/api/buscar-livro`| Lista os livros conforme a busca do usuário |`LivroRequestDTO`| `200`  |

---

## 📖 Como Acompanhar pelo Histórico de Commits

Para aproveitar ao máximo o caráter pedagógico deste repositório, recomenda-se navegar pelo **histórico de commits** do Git.

### 🔍 Comandos úteis para estudar os commits:

Ver o histórico resumido e explicativo:
```bash
git log --oneline --graph

🚀 Como Executar o Projeto Localmente
Pré-requisitos
Git instalado na sua máquina.

SDK da sua linguagem (ex: Java JDK 17+, .NET 8+, ou Node.js 18+).

Passo a Passo
1. Clonar o repositório:
git clone [https://github.com/kalebeyuuzaki-dotcom/Livro-API-Passo-a-Passo.git](https://github.com/kalebeyuuzaki-dotcom/Livro-API-Passo-a-Passo.git)

2. Acessar a pasta do projeto:

Bash
cd Livro-API-Passo-a-Passo

🤝 Contribuição & Dúvidas
Projeto criado para fins de aprendizado! Se tiver dúvidas sobre a arquitetura, sugestões de melhoria ou quiser discutir sobre o código, sinta-se à vontade para abrir uma Issue ou enviar um Pull Request.
