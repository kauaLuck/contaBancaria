# 🏦 Sistema de Conta Bancária em Java

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)
![Git](https://img.shields.io/badge/git-%23F05033.svg?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/github-%23121011.svg?style=for-the-badge&logo=github&logoColor=white)

Projeto desenvolvido em **Java** focado na simulação das operações essenciais de um sistema bancário, aplicando os conceitos fundamentais da **Programação Orientada a Objetos (POO)**.

---

## 📌 Funcionalidades

- [x] **Cadastro de Conta:** Abertura de conta com dados do cliente (Nome, Agência, Número da Conta).
- [x] **Consulta de Saldo:** Exibição do saldo atualizado em tempo real.
- [x] **Depósito:** Adição de valores à conta bancária.
- [x] **Saque:** Retirada de valores com verificação prévia de saldo disponível.
- [x] **Extrato/Resumo:** Exibição detalhada das informações da conta e movimentações.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java (JDK 17+)
- **IDE:** IntelliJ IDEA
- **Controle de Versão:** Git & GitHub

---

## 📂 Estrutura do Projeto

```text
contaBancaria/
│
├── src/
│   ├── Conta.java          # Classe base com os atributos e métodos principais
│   ├── ContaTerminal.java  # Leitura de dados via console (Scanner)
│   └── Main.java           # Ponto de entrada do aplicativo
│
├── .gitignore
└── README.md
