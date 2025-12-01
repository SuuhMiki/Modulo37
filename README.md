# Projeto Maven com Bibliotecas Java

Este projeto demonstra o uso de diversas bibliotecas populares do ecossistema Java.

## Bibliotecas Incluídas

### Utilitários

- **Apache Commons Lang3** - Utilitários para Strings, números, arrays, etc.
- **Apache Commons Collections4** - Estruturas de dados adicionais
- **Google Guava** - Biblioteca rica em utilitários do Google

### JSON

- **Gson** - Biblioteca do Google para trabalhar com JSON
- **Jackson** - Biblioteca popular para serialização/desserialização JSON

### HTTP

- **Apache HttpClient5** - Cliente HTTP robusto

### Logging

- **SLF4J** - API de logging
- **Logback** - Implementação de logging

### Produtividade

- **Lombok** - Reduz código boilerplate (getters, setters, construtores, etc.)

### Framework

- **Spring Context** - Núcleo do Spring Framework para injeção de dependências

### Testes

- **JUnit Jupiter** - Framework de testes unitários
- **Mockito** - Framework para criar mocks em testes

## Estrutura do Projeto

```
projeto-maven/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/exemplo/
│   │   │       ├── Main.java
│   │   │       ├── model/
│   │   │       │   └── Pessoa.java
│   │   │       └── util/
│   │   │           └── StringHelper.java
│   │   └── resources/
│   │       └── logback.xml
│   └── test/
│       └── java/
│           └── com/exemplo/util/
│               └── StringHelperTest.java
└── pom.xml
```

## Como Compilar

```bash
mvn clean compile
```

## Como Executar

```bash
mvn exec:java -Dexec.mainClass="com.exemplo.Main"
```

## Como Executar os Testes

```bash
mvn test
```

## Requisitos

- Java 17 ou superior
- Maven 3.6 ou superior
