# 🏦 Javando — Estudos de Java com foco em Banco

Projeto de estudos da trilha **DIO**, onde pratico os fundamentos da linguagem
**Java** e de **Programação Orientada a Objetos (POO)** usando um domínio bancário
(contas, agências e funcionários de um banco) como exemplo.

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
| **Herança (`extends`)** | `Gerente extends Dev` — o gerente herda atributos e métodos do `Dev` |
| **Pacotes** | código separado em `org.example.contas` e `org.example.itau` |
| **Build com Maven** | `pom.xml` configurando o projeto e o Java 21 |

---

## 🗂️ Estrutura do projeto

```
javando/
├── pom.xml                         # configuração do Maven (Java 21)
└── src/main/java/org/example/
    ├── contas/
    │   ├── ContaBancaria.java      # classe de conta: número + saldo (encapsulada)
    │   ├── Agencia.java            # record com dados da agência
    │   └── Main.java               # classe principal que executa os exemplos
    └── itau/
        ├── Dev.java                # classe base: nome, cargo e salário
        ├── Gerente.java            # herda de Dev (extends) + login, senha e comissão
        ├── AgenteBancario.java     # funcionário com contas de clientes e documentos
        └── Itau.java               # main que testa a herança
```

## 📦 Pacote `contas`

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

## 📦 Pacote `itau` — Herança

### `Dev`
Classe base com os atributos comuns de um funcionário (`name`, `cargo`,
`salario`), todos `private` e acessados por *getters* e *setters*.

### `Gerente extends Dev`
Aqui entra a **herança**: com a palavra-chave `extends`, o `Gerente` passa a
ter tudo que o `Dev` tem (nome, cargo, salário e seus métodos públicos) e ainda
acrescenta o que é só dele: `login`, `password` e `comission`.

```java
public class Gerente extends Dev {
    private String password;
    private String login;
    private double comission;
    // getters e setters...
}
```

Por isso, no `Itau.java`, é possível chamar um método que **não foi escrito**
na classe `Gerente`, mas que veio herdado do `Dev`:

```java
Gerente deyvin = new Gerente();
deyvin.setSalario(100); // método definido em Dev, herdado pelo Gerente
```

> 💡 Atributos `private` do `Dev` não são acessados diretamente pelo `Gerente`
> (ex.: `this.salario`), mas sim pelos métodos públicos herdados (`getSalario`,
> `setSalario`). Isso mantém o **encapsulamento** mesmo com herança.

### `AgenteBancario`
Outro tipo de funcionário, ainda sem herança, com `contasClientes` e
`documentos`.

---

## ▶️ Como executar

Pré-requisitos: **JDK 21** e **Maven** instalados.

```bash
# compilar o projeto
mvn compile

# executar a classe Main (pacote contas)
mvn exec:java -Dexec.mainClass="org.example.contas.Main"

# executar o exemplo de herança (pacote itau)
mvn exec:java -Dexec.mainClass="org.example.itau.Itau"
```

> Também é possível rodar direto pela IDE (IntelliJ IDEA), clicando no ícone
> ▶️ ao lado do método `main`.

**Saída esperada (`contas.Main`):**
```
Conta de Antonia Raqueline Nº: 000823 Saldo: 200.0
Agencia{  Nubank 00234 30000 Rua Rui Barbosa  }
```

---

## 🛠️ Tecnologias

- **Java 21**
- **Maven**
- **IntelliJ IDEA**

---

*Projeto pessoal de aprendizado — trilha de Java da DIO.* 🚀
