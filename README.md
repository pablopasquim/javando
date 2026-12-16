# 🏦 Javando — Estudos de Java com foco em Banco

Projeto de estudos da trilha **DIO**, onde pratico os fundamentos da linguagem
**Java** e de **Programação Orientada a Objetos (POO)** usando um domínio bancário
(contas e agências) como exemplo.

---

## 📚 O que estou estudando

Através dos códigos deste repositório estou aprendendo:

| Tema | Onde aparece no código |
|------|------------------------|
| **Classes e objetos** | `ContaBancaria` — criação de uma classe e instâncias com `new` |
| **Encapsulamento** | atributos `private` (`numero`, `saldo`) acessados por *getters* e *setters* |
| **`final` / imutabilidade** | o campo `numero` é `final` (não muda após criado) |
| **Construtores** | `ContaBancaria(String numero, double saldo)` para inicializar o objeto |
| **Records (Java 16+)** | `Agencia` é um `record`, forma enxuta de criar classes de dados |
| **Sobrescrita de método** | `@Override` do `toString()` na `Agencia` |
| **Método `main` / ponto de entrada** | `Main.java` roda e testa os objetos |
| **`var` (inferência de tipo)** | `var ContaRaque = new ContaBancaria(...)` |
| **Build com Maven** | `pom.xml` configurando o projeto e o Java 21 |

---

## 🗂️ Estrutura do projeto

```
javando/
├── pom.xml                         # configuração do Maven (Java 21)
└── src/main/java/org/example/
    ├── ContaBancaria.java          # classe de conta: número + saldo (encapsulada)
    ├── Agencia.java                # record com dados da agência
    └── Main.java                   # classe principal que executa os exemplos
```

### `ContaBancaria`
Classe tradicional que representa uma conta. Mostra **encapsulamento**: os
atributos são `private` e só podem ser lidos/alterados pelos métodos públicos
(`getSaldo`, `setSaldo`, `getNumero`). O `numero` é `final`, ou seja, definido
uma vez no construtor e nunca mais alterado.

### `Agencia`
Escrita como **`record`**, recurso moderno do Java que gera automaticamente
construtor, *getters*, `equals`, `hashCode` e `toString`. Aqui o `toString()`
foi **sobrescrito** para exibir os dados de forma personalizada.

### `Main`
Ponto de entrada da aplicação. Cria uma conta e uma agência e imprime os dados
no console, servindo como teste manual do que foi construído.

---

## ▶️ Como executar

Pré-requisitos: **JDK 21** e **Maven** instalados.

```bash
# compilar o projeto
mvn compile

# executar a classe Main
mvn exec:java -Dexec.mainClass="org.example.Main"
```

> Também é possível rodar direto pela IDE (IntelliJ IDEA), clicando no ícone
> ▶️ ao lado do método `main`.

**Saída esperada:**
```
Conta de Antonia Raqueline Nº: 000823 Saldo: 200.0
Agencia{  Nubank 00234 30000 Rua Rui Barbosa  }
```

---

## 🎯 Próximos passos de estudo

- [ ] Adicionar métodos de **depósito** e **saque** na `ContaBancaria`
- [ ] Validar operações (ex.: impedir saque maior que o saldo)
- [ ] Relacionar `Agencia` e `ContaBancaria` (uma agência com várias contas)
- [ ] Criar **herança** (ex.: `ContaCorrente` e `ContaPoupanca`)
- [ ] Usar **interfaces** e **polimorfismo**
- [ ] Escrever **testes automatizados** com JUnit

---

## 🛠️ Tecnologias

- **Java 21**
- **Maven**
- **IntelliJ IDEA**

---

*Projeto pessoal de aprendizado — trilha de Java da DIO.* 🚀
