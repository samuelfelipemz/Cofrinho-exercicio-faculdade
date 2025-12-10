# 🪙 Sistema de Cofrinho de Moedas

Sistema desenvolvido em Java para gerenciar um cofrinho virtual com diferentes tipos de moedas.

## 📋 Descrição

Trabalho prático da disciplina de Programação Orientada a Objetos que implementa um sistema de cofrinho capaz de:

- ➕ Adicionar moedas (Real, Dólar, Euro)
- ➖ Remover moedas específicas
- 📋 Listar todas as moedas armazenadas
- 💰 Calcular valor total convertido para Real

## 🎯 Conceitos Aplicados

- **Herança**: Classes Real, Dolar e Euro herdam de Moeda
- **Polimorfismo**: Cada moeda implementa conversão de forma específica
- **Encapsulamento**: Atributos privados com getters/setters
- **Classe Abstrata**: Moeda como classe base abstrata
- **Coleções**: ArrayList para armazenar moedas

## 🛠️ Tecnologias

- Java
- IntelliJ IDEA

## 📦 Estrutura do Projeto
```
src/
├── application/
│   └── Principal.java
└── model/
    ├── entities/
    │   ├── Moeda.java
    │   ├── Real.java
    │   ├── Dolar.java
    │   └── Euro.java
    └── Cofrinho.java
```

## 🚀 Como Executar

1. Clone o repositório
2. Abra no IntelliJ IDEA
3. Execute a classe `Principal.java`

## 👨‍💻 Autor

Samuel Felipe - Trabalho de POO