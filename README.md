# 🏦 Bank API - Spring Boot

Projeto de API REST desenvolvido em Java com Spring Boot, simulando operações bancárias e integração com uma API externa (Open Bank Project).

## 🎯 Objetivo
Demonstrar conhecimentos em:
- Desenvolvimento de APIs REST
- Arquitetura em camadas (Controller, Service, Repository)
- Consumo de APIs externas
- Boas práticas de código
- Integração com banco de dados via JPA
- Serialização e desserialização JSON com Gson

## 🛠️ Tecnologias Utilizadas
- Java 17
- Spring Boot
- Spring Data JPA
- Gson
- Maven
- API Open Bank Project (Sandbox)

## 📂 Estrutura do Projeto

src
└── main
└── java
└── com.daniel.bank.bank_api
├── api
├── controller
├── dto
├── model
├── repository
└── service

## 🔐 Autenticação
A aplicação utiliza autenticação via **Direct Login** da Open Bank Project, com geração de token e uso em headers HTTP para acessar endpoints protegidos.

## 🚧 Status do Projeto
Em desenvolvimento — funcionalidades sendo implementadas progressivamente.

## 👤 Autor
Daniel Victor

