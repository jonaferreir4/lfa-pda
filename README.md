# 🤖 UFC-PDA-Java — Autômato de Pilha (Pushdown Automaton)

![Java Version](https://img.shields.io/badge/Java-8%2B-orange.svg)
![Course](https://img.shields.io/badge/Disciplina-Linguagens%20Formais%20e%20Aut%C3%B4matos-blue)
![Institution](https://img.shields.io/badge/Institui%C3%A7%C3%A3o-UFC-red)

Projeto desenvolvido para a disciplina de **Linguagens Formais e Autômatos (LFA)** da **Universidade Federal do Ceará (UFC)**. Trata-se de uma implementação orientada a objetos em **Java** de um **Autômato de Pilha Não-Determinístico (PDA - Pushdown Automaton)**, capaz de reconhecer Linguagens Livres de Contexto (LLC / CFL) e validar estruturas gramaticais complexas através de manipulação de pilha e computação recursiva com *backtracking*.

---

## 📋 Sumário
- [Fundamentação Teórica](#-fundamentação-teórica)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Componentes do Sistema](#-componentes-do-sistema)
- [Linguagens e Testes Implementados](#-linguagens-e-testes-implementados)
- [Como Executar](#-como-executar)
- [Exemplo de Uso](#-exemplo-de-uso)

---

## 🧮 Fundamentação Teórica

Um **Autômato de Pilha (PDA)** é uma quíntupla/séptupla formal definida como:

$$M = (Q, \Sigma, \Gamma, \delta, q_0, Z_0, F)$$

Onde:
- $Q$: Conjunto finito de estados.
- $\Sigma$: Alfabeto de entrada.
- $\Gamma$: Alfabeto da pilha.
- $\delta$: Função de transição $\delta: Q \times (\Sigma \cup \{\epsilon\}) \times (\Gamma \cup \{\epsilon\}) \rightarrow \mathcal{P}(Q \times \Gamma^*)$.
- $q_0 \in Q$: Estado inicial.
- $Z_0 \in \Gamma$: Símbolo inicial da pilha (no projeto, representado por `'#'`).
- $F \subseteq Q$: Conjunto de estados finais/de aceitação.

### Não-Determinismo e Manipulação de Pilha
Para lidar com o **não-determinismo**, a implementação utiliza busca recursiva com clonagem de pilha (`Stack.clone()`). Isso garante que cada ramo de transição alternativa explore de forma independente seu próprio estado e conteúdo de pilha, retornando `true` assim que um ramo válido alcance a condição de aceitação (fim da cadeia em estado final).

---

## 📁 Estrutura do Projeto

```text
UFC-PDA-Java/
├── lib/
│   └── pda_automata_lib.jar  # Biblioteca base com interfaces (IPDA, IState, ITransition, IEdge)
├── src/
│   ├── AppMain.java          # Classe principal de execução
│   ├── PDAImpl.java          # Implementação do motor do autômato de pilha recursivo
│   ├── State.java            # Representação de estados e adição de transições
│   ├── Transition.java       # Modelagem da transição (Estado Destino + Aresta)
│   ├── Edge.java             # Definição dos símbolos (Caractere lido, Pop, Push)
│   ├── Util.java             # Utilitários de I/O e log de verificação
│   ├── Test.java             # Suíte de autômatos pré-configurados para testes
│   └── fonte.txt             # Arquivo texto de entrada para testes de gramática/código
├── .classpath                # Configuração de classpath do Eclipse/IDE
├── .project                  # Metadados do projeto Eclipse
└── README.md                 # Documentação do projeto
```

---

## 🛠️ Componentes do Sistema

### 1. `PDAImpl` (`IPDA`)
Motor de execução do autômato. Inicializa a pilha com o caractere de fundo `#` e executa o algoritmo recursivo `recursiveRun` para explorar:
- **Transições com consumo de símbolo de entrada** (com base no caractere atual e topo da pilha).
- **Transições vazias ($\epsilon$ / Lambda)** (ocorrem sem avançar o ponteiro da string de entrada).

### 2. `State` (`IState`)
Gerencia o nome do estado, a marcação se é um estado final (`setFinal()`) e a lista de transições sainte. Possui busca otimizada de transições compatíveis dado o caractere lido e o topo da pilha.

### 3. `Edge` (`IEdge`) & `Transition` (`ITransition`)
- `Edge`: Armazena a tripla `(c, pop, push)` correspondente ao símbolo lido da cadeia (`c`), símbolo a desempilhar (`pop`) e símbolo a empilhar (`push`).
- `Transition`: Vincula uma `Edge` ao estado de destino.

### 4. `Util`
Fornece funções auxiliares como testes de nulidade/igualdade de caracteres, utilitários de fábrica (`instance`), leitura/escrita de arquivos (`readFile`, `writeFile`) e exibição de mensagens de sucesso/falha (`checkout`).

---

## 🧪 Linguagens e Testes Implementados (`Test.java`)

O arquivo [Test.java](file:///home/jona/Documentos/Faculdade/LFA/AV2/AV2-PA/Codigos/UFC-PDA-Java/src/Test.java) contém autômatos pré-construídos para demonstrar diferentes gramáticas e linguagens:

| Método | Descrição da Linguagem / Gramática | Exemplo de Entrada Aceita | Exemplo de Rejeição |
| :--- | :--- | :--- | :--- |
| `calc(String w)` | Reconhecedor de expressões aritméticas bem-formadas com operadores `+`, `*`, parênteses `()` e operandos `a`. | `"a*a+(a+a)"` | `"a*+a"` |
| `reverso(String w)` | Palíndromos sobre alfabeto $\{0, 1\}$ no formato $L = \{ w w^R \mid w \in \{0,1\}^* \}$. | `"1001001001"` | `"1010"` |
| `teste_y_x(String w)` | Reconhecedor de números binários múltiplos de 3. | `"00001111"` | `"10"` |
| `enquanto(String w)` | Reconhecedor de estruturas de controle aninhadas (laços/condicionais tipo `while`/`eqt`). | `"W=eqt(a){eqt(a){}}"` | `"W=eqt(a){"` |

---

## 🚀 Como Executar

### Pré-requisitos
- **Java Development Kit (JDK 8 ou superior)** instalado.

### Linha de Comando (Terminal)

1. **Navegue até a raiz do projeto:**
   ```bash
   cd UFC-PDA-Java
   ```

2. **Compile as classes Java incluindo a biblioteca `pda_automata_lib.jar` no classpath:**
   ```bash
   javac -cp "lib/pda_automata_lib.jar:src" -d bin src/*.java
   ```

3. **Execute a aplicação principal:**
   ```bash
   java -cp "lib/pda_automata_lib.jar:bin" AppMain
   ```

### Execução via IDE (Eclipse / VS Code / IntelliJ)
1. Importe a pasta do projeto na sua IDE Java preferida.
2. Certifique-se de adicionar o arquivo `lib/pda_automata_lib.jar` como biblioteca externa do projeto (*Build Path* / *Dependencies*).
3. Execute a classe `AppMain.java`.

---

## 📊 Exemplo de Uso

No arquivo [AppMain.java](file:///home/jona/Documentos/Faculdade/LFA/AV2/AV2-PA/Codigos/UFC-PDA-Java/src/AppMain.java):

```java
public class AppMain {
    public static void main(String[] args) throws Exception {
        String entrada = "W=eqt(a){eqt(a){eqt(a){}}}";
        Test.enquanto(entrada);
    }
}
```

**Saída esperada no terminal:**
```text
reconheceu: W=eqt(a){eqt(a){eqt(a){}}}
```

---

## 🎓 Autor & Créditos

- **Disciplina:** Linguagens Formais e Autômatos (LFA)
- **Instituição:** Universidade Federal do Ceará (UFC)
- **Implementação:** Projeto prático de Autômatos de Pilha (PDA) em Java.
