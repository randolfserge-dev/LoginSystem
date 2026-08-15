# 🔐 Sistema de Autenticação e Cadastro em Java

Um sistema interativo via terminal (CLI) desenvolvido em Java para simular o fluxo real de **cadastro de usuário**, **validação de login** e **bloqueio de segurança por excesso de tentativas incorretas**.

---

## 📌 Sobre o Projeto

Este projeto foi construído para consolidar conceitos fundamentais de lógica de programação em Java, com foco em estruturas de repetição, condicionais encadeadas e controle de estado através de variáveis de sinalização (*flags*).

### 🛠️ Funcionalidades
- **Cadastro Simulado:** Captura e armazena credenciais (usuário e senha).
- **Validação de Login:** Checagem das credenciais informadas contra os dados cadastrados.
- **Controle de Tentativas:** Permite até 3 tentativas de acesso antes de suspender a conta.
- **Tratamento de Mensagens:** Exibe avisos dinâmicos alertando se o usuário ainda possui tentativas restantes.
- **Interface no Terminal:** Layout estilizado em ASCII art para organizar as etapas de cadastro e login.

---

## 🚀 Conceitos de Java Aplicados

* **Estruturas de Repetição (`while`):** Controle do fluxo de tentativas de login até atingir o sucesso ou o limite pré-definido.
* **Estruturas Condicionais (`if` / `else`):** Validação de igualdade de credenciais e controle de mensagens dinâmicas.
* **Manipulação de Strings (`.equals()`):** Comparação correta do conteúdo textual de variáveis do tipo `String`.
* **Arrays Unidimensionais:** Armazenamento de dados do usuário e senha em vetores.
* **Entrada de Dados (`Scanner`):** Leitura de dados inseridos pelo usuário via console.

---

## 💻 Como Executar o Projeto

### Pré-requisitos
- **JDK (Java Development Kit)** instalado (versão 11 ou superior recomendada).
- Uma IDE (IntelliJ IDEA, Eclipse, VS Code) ou o terminal do seu sistema operacional.

### Passo a passo

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/seu-usuario/nome-do-repositorio.git](https://github.com/seu-usuario/nome-do-repositorio.git)