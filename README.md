# 🏦 Banco Digital em Java

Projeto prático para reforçar os conceitos de **Programação Orientada a Objetos (POO)** em Java, simulando um **banco digital** simples. Este projeto explora os pilares da POO: **abstração, encapsulamento, herança e polimorfismo**.

---

## 🎯 Objetivo

Reforçar o conhecimento em POO através da implementação de um sistema bancário básico, inspirado em desafios práticos de mercado e projetos educacionais.

---

## 🧠 Conceitos Aplicados

* Abstração com classes e métodos abstratos
* Herança entre tipos de conta
* Polimorfismo no método `imprimirExtrato()`
* Encapsulamento de atributos
* Organização em pacotes (`package`)

---

## 📁 Estrutura do Projeto

```
banco-em-java
└── src
    └── br
        └── com
            └── banco
                ├── Banco.java
                ├── Conta.java
                ├── ContaCorrente.java
                ├── ContaPoupanca.java
                └── Cliente.java
```

---

## 📄 Descrição dos Arquivos

### `Banco.java`

Classe principal com o método `main`. Responsável por iniciar a aplicação e testar as funcionalidades.

### `Conta.java`

Classe abstrata que define atributos e comportamentos comuns às contas bancárias.

### `ContaCorrente.java`

Especialização da classe `Conta`, representando uma conta corrente.

### `ContaPoupanca.java`

Especialização da classe `Conta`, representando uma conta poupança.

### `Cliente.java`

Classe que representa o cliente do banco.

---

## ▶️ Como Executar no VS Code

### 1️⃣ Pré-requisitos

* Java JDK 17 ou superior
* VS Code
* Extensão **Extension Pack for Java**

### 2️⃣ Abrir o projeto

No VS Code:

```
File → Open Folder → banco-em-java
```

### 3️⃣ Executar

Abra o arquivo `Banco.java` e clique em:

▶ **Run**

Ou pelo terminal integrado:

```bash
javac src/br/com/banco/*.java
java -cp src br.com.banco.Banco
```
git clone https://github.com/Matheus140406/bancoemJAVA.git
---

## 🧪 Exemplo de Saída

```
=== Extrato Conta Corrente ===
Titular: Matheus
Saldo: 1000.00
```

---

## 🚀 Possíveis Evoluções

* Transferência entre contas
* Histórico de transações
* Menu interativo no terminal
* Testes unitários com JUnit
* Conversão para Maven ou Gradle

---

## 📚 Requisitos Técnicos

* Conhecimentos básicos de Java
* Noções de Programação Orientada a Objetos
* Familiaridade com VS Code (recomendado)

---

## 📌 Autor

Projeto desenvolvido para fins educacionais, com foco em aprendizado prático de Java e POO.

---

✅ **Sinta-se à vontade para evoluir este projeto e implementar novas funcionalidades!**
