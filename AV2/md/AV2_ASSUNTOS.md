<h1 align="center">
  AV2 · Assuntos da Prova
  <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg"
       width="32"
       style="vertical-align: middle;">
  <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/spring/spring-original.svg"
       width="32"
       style="vertical-align: middle;">
</h1>

<h3 align="center">Generics, ArrayList, Exceções, Threads e Spring Boot 📚</h3>

<p align="center">
    <img src="https://img.shields.io/badge/-Java-111827?style=for-the-badge&logo=openjdk&logoColor=E76F00" height="28"/>
    <img src="https://img.shields.io/badge/-Spring_Boot-111827?style=for-the-badge&logo=springboot&logoColor=6DB33F" height="28"/>
    <img src="https://img.shields.io/badge/Avalia%C3%A7%C3%A3o-AV2-6f42c1?style=for-the-badge" alt="Avaliação"/>
    <img src="https://img.shields.io/badge/Tema-Unidade%202-blue?style=for-the-badge" alt="Tema"/>
    <img src="https://img.shields.io/badge/N%C3%ADvel-Revis%C3%A3o-orange?style=for-the-badge" alt="Nível"/>
    <img src="https://img.shields.io/badge/Status-Em%20estudo-yellow?style=for-the-badge" alt="Status"/>
</p>

> Material de estudo da AV2 de POO (prof. Maurício Braga). A **Parte 1** revisa o que vem da 1ª unidade e continua caindo, agora com exceções no lugar do `println` de erro. A **Parte 2** cobre os assuntos novos. A **Parte 3** é treino, com a resposta escondida: tente responder antes de abrir. Todos os trechos de código e todas as saídas deste arquivo foram compilados e executados (as regras do Java 17, versão da disciplina, conferidas com `javac --release 17`). Complementa as [Perguntas dos Slides](../../exércicios%20-%20POO%202/md/PERGUNTAS_Slides.md) e os exercícios em [`AV2/`](../).

<h2 align="left">🧭 Sumário: </h2>

**Parte 1 · Base da 1ª unidade (continua caindo)**

1. [Importação de bibliotecas (`import` e `package`)](#1-import)
2. [Getters e setters](#2-getset)
3. [Sobrecarga de construtor](#3-sobrecarga)
4. [Validação com if / else](#4-if)
5. [Laço for (e for-each)](#5-for)

**Parte 2 · Assuntos novos da AV2**

6. [Generics](#6-generics)
7. [ArrayList](#7-arraylist)
8. [Exceções](#8-excecoes)
9. [Threads](#9-threads)
10. [Spring Boot](#10-spring)

**Parte 3 · Treino**

11. [Perguntas rápidas](#11-perguntas)
12. [O que imprime? Compila?](#12-imprime)
13. [Simulado no estilo da AV2](#13-simulado)
14. [Checklist da véspera](#14-checklist)

---

<h2 align="left" id="1-import">📥 1. Importação de bibliotecas (<code>import</code> e <code>package</code>)</h2>

A ordem dentro de um `.java` é obrigatória:

```java
package br.com.minhaempresa.primeiroexemplo;   // 1º: o pacote (a "pasta") da classe (opcional)

import java.util.ArrayList;                     // 2º: os imports
import java.util.List;

public class ProdutoService                     // 3º: a(s) classe(s)
{
    private List<String> nomes = new ArrayList<>();
}
```

O `import` só serve para você escrever o **nome curto** da classe (`ArrayList`) em vez do **nome completo** (`java.util.ArrayList`). Sintaxe: `import pacote.subpacote.Classe;`.

### O que precisa (e o que não precisa) de import

| Classe | Pacote | Precisa de import? |
|---|---|---|
| `String`, `Math`, `System`, `Integer`, `Double`, `Object` | `java.lang` | ❌ Não: `java.lang` é importado automaticamente |
| `Exception`, `RuntimeException`, `IllegalArgumentException`, `IllegalStateException`, `NullPointerException`, `ArithmeticException` | `java.lang` | ❌ Não |
| `Thread`, `Runnable`, `InterruptedException` | `java.lang` | ❌ Não |
| `ArrayList`, `List`, `Scanner`, `Random`, `Collections` | `java.util` | ✅ `import java.util.ArrayList;` |
| `Year`, `LocalDate` | `java.time` | ✅ `import java.time.Year;` (usado no [Exercicio9](../Exercicio9.java)) |
| `IOException`, `FileNotFoundException` | `java.io` | ✅ |
| `@RestController`, `@GetMapping`... | `org.springframework.web.bind.annotation` | ✅ (e a biblioteca precisa estar no `pom.xml`) |
| Classe do **mesmo pacote** | — | ❌ Não |

> **Pegadinha:** `IllegalArgumentException`, `IllegalStateException`, `Thread` e `Runnable` **não** precisam de import. `ArrayList` e `List` precisam. Repare que o [Exercicio10.java](../Exercicio10.java) só importa `java.util.ArrayList` e usa as duas exceções sem import nenhum.

### Jeitos de usar uma classe de outro pacote

| Forma | Exemplo | Observação |
|---|---|---|
| Import da classe | `import java.util.ArrayList;` | ✅ boa prática (slides) |
| Import curinga | `import java.util.*;` | importa todas as classes de `java.util`, mas **não** os subpacotes (`java.util.concurrent` fica de fora) |
| Nome completo | `java.util.ArrayList<String> l = new java.util.ArrayList<>();` | não precisa de import; útil quando dois pacotes têm classes com o mesmo nome |
| Import estático | `import static java.lang.Math.sqrt;` → `sqrt(16)` | importa membros `static` (métodos e constantes), não classes |

Conflito de nomes com curinga:

```java
import java.util.*;
import java.awt.*;   // java.awt também tem uma classe chamada List

class A
{
    List l;          // ❌ "reference to List is ambiguous"
}
```

Solução: acrescentar `import java.util.List;`. O import explícito ganha do curinga.

### `import` não é a mesma coisa que dependência

| | `import` (no `.java`) | Dependência (no `pom.xml`) |
|---|---|---|
| O que faz | Libera o nome curto de uma classe que **já está** no projeto | **Baixa** a biblioteca (`.jar`) e coloca no projeto |
| Quem resolve | Compilador (`javac`) | Maven |
| Exemplo | `import org.springframework.web.bind.annotation.GetMapping;` | `<artifactId>spring-boot-starter-web</artifactId>` |

Sem a dependência no [pom.xml](../../pom.xml), o import do Spring falha com `package org.springframework.web.bind.annotation does not exist`. O import não baixa nada.

### Regra do arquivo: uma `public class` por arquivo

- No máximo **uma** classe `public` por arquivo, e ela precisa ter **o mesmo nome do arquivo**.
- As outras classes do arquivo ficam sem modificador (*default*), como nos exercícios [9](../Exercicio9.java) e [10](../Exercicio10.java).
- O `package` precisa bater com a pasta: `package AV2;` → arquivo dentro de `AV2/`.

> ⚠️ **Isso está acontecendo no seu [PilhaCheiaException.java](../PilhaCheiaException.java):** as duas exceções estão como `public class`, e o arquivo não compila:
>
> ```
> error: class PilhaVaziaException is public, should be declared in a file named PilhaVaziaException.java
> ```
>
> Para corrigir, tire o `public` da `PilhaVaziaException` ou mova a classe para um arquivo `PilhaVaziaException.java`.

---

<h2 align="left" id="2-getset">🔐 2. Getters e setters</h2>

Atributos `private` + métodos públicos de acesso = **encapsulamento**. O getter lê, o setter altera, e é no setter que fica a **validação**.

| Método | Convenção | Exemplo |
|---|---|---|
| Getter | `get` + Atributo, sem parâmetro, retorna o tipo do atributo | `public String getNome()` |
| Getter de `boolean` | `is` + Atributo | `public boolean isAtivo()` |
| Setter | `set` + Atributo, 1 parâmetro, `void` | `public void setNome(String nome)` |

> Os nomes importam de verdade: o Spring monta o JSON chamando os getters, e `getNome()` vira `"nome": ...` (ver [seção 10](#10-spring)).

### A evolução AV1 → AV2: de `println` para `throw`

```java
// AV1 (Usuario): avisa no console e ignora
public void setIdade(int idade)
{
    if (idade < 0 || idade > 130)
    {
        System.out.println("Idade inválida!");
        return;
    }
    this.idade = idade;
}

// AV2 (Cliente): lança exceção
public void setCodigo(int codigo)
{
    if (codigo <= 0)
    {
        throw new IllegalArgumentException("Código inválido: " + codigo);
    }
    this.codigo = codigo;
}
```

| | AV1: `println` ([Usuario](../../exércicios%20-%20POO%202/java/2-Usuario/Usuario.java)) | AV2: `throw` ([Cliente](../Cliente.java)) |
|---|---|---|
| Quem chamou fica sabendo? | Não: só aparece um texto na tela | Sim: recebe a exceção |
| O objeto pode ficar inválido? | Sim (ex.: `nome` continua `null`) | Não: a atribuição nunca acontece |
| Dá para ignorar o erro sem querer? | Dá | Não: ou trata (`try/catch`) ou o programa para |

### Construtor chamando os setters

```java
public Cliente(int codigo, String nome, String cpf)
{
    setCodigo(codigo);   // a validação mora no setter...
    setNome(nome);       // ...e o construtor reaproveita
    setCpf(cpf);
}
```

A validação fica escrita **uma vez só**, e é impossível existir um `Cliente` inválido, seja na criação, seja numa alteração depois ([Cliente.java](../Cliente.java), `Livro` do [Exercicio9.java](../Exercicio9.java)).

> 💡 **Repare no seu [Cliente.java](../Cliente.java):** além do construtor completo, ele tem um `public Cliente() {}` vazio. Compila, mas deixa nascer um `Cliente` com `codigo = 0`, `nome = null` e `cpf = null`, pulando toda a validação. A solução do professor não tem esse construtor. (No Spring um construtor vazio às vezes é necessário, ver [seção 10](#10-spring).)

### Só getter, só setter

- **Somente leitura** (só getter): `saldo` da [ContaBancaria](../../exércicios%20-%20POO%202/java/3-ContaBancaria/ContaBancaria.java). Ele muda só por `depositar()` e `sacar()`, que têm regras.
- **Somente escrita** (só setter): `senha` do [Usuario](../../exércicios%20-%20POO%202/java/2-Usuario/Usuario.java). Ela nunca sai do objeto; em vez de `getSenha()`, existe `autenticar(senha)`.

### Getter de lista: devolva uma cópia

```java
private ArrayList<Double> notas = new ArrayList<>();

public ArrayList<Double> getNotas()
{
    return new ArrayList<>(notas);   // cópia: quem chamar não mexe na lista original
}
```

Se o getter devolver `notas` direto, quem chama pode fazer `aluno.getNotas().add(-50.0)` e **furar a validação** do `adicionarNota()`.

### Pegadinha: setter sem `this`

```java
public void setNome(String nome)
{
    nome = nome;   // ❌ atribui o parâmetro a ele mesmo; o atributo continua null
}
```

Compila sem erro nenhum, e `getNome()` devolve `null`. O certo é `this.nome = nome;`.

---

<h2 align="left" id="3-sobrecarga">🏗️ 3. Sobrecarga de construtor</h2>

Vários construtores na mesma classe, todos com o nome da classe, mas com **listas de parâmetros diferentes**. O Java escolhe qual rodar pelos argumentos passados no `new`. Base teórica: [2-Construtores.md](../../exércicios%20-%20POO/md/2-Construtores.md).

### O que diferencia uma sobrecarga

| Os construtores diferem em... | Vale como sobrecarga? |
|---|---|
| Quantidade de parâmetros: `(String)` × `(String, double)` | ✅ |
| Tipo: `(int)` × `(double)` | ✅ |
| Ordem dos tipos: `(int, String)` × `(String, int)` | ✅ |
| Só o **nome** dos parâmetros: `(int a)` × `(int b)` | ❌ `constructor A(int) is already defined in class A` |
| (Em métodos) só o **tipo de retorno** | ❌ `method m(int) is already defined in class A` |

### Encadeando com `this(...)`

Mesma ideia do [4-Produto](../../exércicios%20-%20POO%202/java/4-Produto/Produto.java) e do [15-PedidoSobrecarga](../../exércicios%20-%20POO/java/15-PedidoSobrecarga/Pedido.java):

```java
public class Produto
{
    private String codigo;
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    // 1. Construtor completo: o único que realmente atribui
    public Produto(String codigo, String nome, double preco, int quantidadeEstoque)
    {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // 2. Sem estoque: repassa 0
    public Produto(String codigo, String nome, double preco)
    {
        this(codigo, nome, preco, 0);
    }

    // 3. Só código e nome: repassa preço 0.0
    public Produto(String codigo, String nome)
    {
        this(codigo, nome, 0.0);
    }
}
```

`new Produto("A3", "Monitor")` chama o 3, que chama o 2, que chama o 1. A atribuição acontece num lugar só.

### Regras (caem em "compila?")

| Regra | Se quebrar... |
|---|---|
| `this(...)` tem que ser a **primeira linha** do construtor | não compila no Java 17¹ |
| Não dá para ter `this(...)` **e** `super(...)` no mesmo construtor | não compila |
| Se você escreve **qualquer** construtor, o construtor padrão (sem parâmetros) some | `new Produto()` → `constructor Produto in class Produto cannot be applied to given types` |
| Construtor **não é herdado**; a filha precisa chamar `super(...)` se a mãe não tiver construtor sem parâmetros | não compila |
| Construtor não tem tipo de retorno, nem `void` | `public void Produto() {}` compila, mas vira um **método** comum com o nome da classe, não um construtor |

¹ A partir do Java 25 dá para colocar código antes do `this(...)`, desde que ele não use `this`. Na prova, siga a regra dos slides: primeira linha.

### Sobrecarga + validação: o padrão completo

```java
public Aluno(String matricula, String nome)
{
    setMatricula(matricula);        // valida
    setNome(nome);                  // valida
    this.notas = new ArrayList<>();
}

public Aluno(String matricula, String nome, double notaInicial)
{
    this(matricula, nome);          // reaproveita as validações acima
    adicionarNota(notaInicial);     // valida a nota
}
```

(É a classe da [Questão 3 do simulado](#13-simulado).)

### Qual construtor o Java escolhe?

```java
public Ponto(int x, int y)       { System.out.println("Ponto(int, int)"); }
public Ponto(double x, double y) { System.out.println("Ponto(double, double)"); }
public Ponto(String rotulo)      { System.out.println("Ponto(String)"); }

new Ponto(1, 2);       // Ponto(int, int):       encaixe exato
new Ponto(1.5, 2);     // Ponto(double, double): o 2 é promovido para 2.0
new Ponto('a', 'b');   // Ponto(int, int):       char é promovido para int!
new Ponto("origem");   // Ponto(String)
```

Primeiro o Java procura o encaixe exato; se não houver, aceita **promoção** (alargamento `char → int → long → float → double`), a mesma da [pergunta 5 da AV1](../../exércicios%20-%20POO%202/md/PERGUNTAS_Slides.md).

---

<h2 align="left" id="4-if">🚦 4. Validação com if / else</h2>

### Estrutura

```java
if (media >= 7)
{
    situacao = "Aprovado";
}
else if (media >= 5)
{
    situacao = "Final";
}
else
{
    situacao = "Reprovado";
}
```

Só **um** bloco executa: o primeiro cuja condição for verdadeira. Os de baixo nem são testados.

> **Pegadinha da ordem:** se trocar para `if (media >= 5) ... else if (media >= 7) ...`, uma média 8.5 imprime **"Final"**. O `>= 5` já é verdadeiro e o `>= 7` nunca é testado. Teste sempre do mais restrito para o mais amplo.

### Operadores

| Operador | Significado | Exemplo |
|---|---|---|
| `==` `!=` | igual / diferente (primitivos e `null`) | `codigo == 0`, `nome != null` |
| `>` `>=` `<` `<=` | comparação | `preco <= 0` |
| `&&` | E: as duas precisam ser verdadeiras | `nota >= 0 && nota <= 10` |
| `\|\|` | OU: basta uma ser verdadeira | `nota < 0 \|\| nota > 10` |
| `!` | NÃO | `!email.contains("@")` |

### Curto-circuito: a ordem do `||` importa

```java
if (nome == null || nome.equals(""))   // ✅ se nome é null, o Java nem avalia o lado direito
if (nome.equals("") || nome == null)   // ❌ se nome é null → NullPointerException
```

`&&` e `||` param assim que o resultado já está decidido. Por isso o teste de `null` vem **sempre primeiro**, como em todos os setters do professor.

### Dentro × fora da faixa

| Quero testar | Condição | Erro comum |
|---|---|---|
| valor **válido** (dentro) | `nota >= 0 && nota <= 10` | — |
| valor **inválido** (fora) | `nota < 0 \|\| nota > 10` | `nota < 0 && nota > 10` → **nunca** é verdadeiro |

Inverter uma condição troca `&&` por `||` e cada comparação pela oposta (lei de De Morgan).

### Comparando Strings

```java
String a = "abc";
String b = new String("abc");

a == b;                   // false: compara se é o MESMO objeto na memória
a.equals(b);              // true:  compara o conteúdo
"DESC10".equals(cupom);   // seguro mesmo com cupom == null (dá false)
cupom.equals("DESC10");   // NullPointerException se cupom == null
```

O truque do literal na frente está no [Ingresso.java](../../exércicios%20-%20POO%202/java/5-Ingresso/Ingresso.java).

| Com `String s = "   ";` | Resultado | Uso |
|---|---|---|
| `s.isEmpty()` | `false` (tem 3 espaços) | só detecta `""` |
| `s.isBlank()` | `true` | vazio **ou** só espaços |
| `s.trim().isEmpty()` | `true` | mesma ideia, jeito antigo ([Exercicio9](../Exercicio9.java)) |

> Na solução do professor, `nome.equals("")` deixa passar `"   "`. O `isBlank()` é mais rigoroso.

### Cláusula de guarda (o formato de todo setter da AV2)

```java
public void setPreco(double preco)
{
    if (preco <= 0)                                                      // 1. testa o caso ERRADO
    {
        throw new IllegalArgumentException("Preço inválido: " + preco);  // 2. sai na hora
    }
    this.preco = preco;                                                  // 3. caminho feliz, sem else
}
```

Não precisa de `else`: o `throw` (assim como o `return`) encerra o método.

### Pegadinha: `if` sem chaves

```java
int x = -5;
if (x > 0)
    System.out.println("positivo");
    System.out.println("fim");   // NÃO faz parte do if: sempre executa
```

Saída: `fim`. Sem `{ }`, o `if` controla **só a próxima instrução**. A indentação não conta.

### Atalhos

```java
// if que só devolve true/false: devolva a própria condição
public boolean estaVazia()
{
    return indice == 0;   // em vez de: if (indice == 0) return true; return false;
}

// operador ternário: condição ? valorSeVerdadeiro : valorSeFalso
String faixa = (idade >= 18) ? "maior" : "menor";
```

---

<h2 align="left" id="5-for">🔁 5. Laço for (e for-each)</h2>

### Anatomia

```java
for (int i = 0; i < 3; i++)
{
    System.out.print(i + " ");   // 0 1 2
}
```

| Parte | Quando roda |
|---|---|
| `int i = 0` (inicialização) | **uma vez**, antes de tudo |
| `i < 3` (condição) | antes de **cada** volta; se der `false`, o laço acaba |
| `{ ... }` (corpo) | se a condição for `true` |
| `i++` (atualização) | **depois** de cada volta |

### Teste de mesa

`for (int i = 10; i > 0; i -= 3)`:

| Volta | `i` | `i > 0`? | Imprime |
|---|---|---|---|
| 1 | 10 | sim | 10 |
| 2 | 7 | sim | 7 |
| 3 | 4 | sim | 4 |
| 4 | 1 | sim | 1 |
| — | -2 | **não** | (sai) |

Saída: `10 7 4 1`

### for clássico × for-each

```java
for (int i = 0; i < nomes.size(); i++)   // clássico: tenho o índice
{
    System.out.println(i + ": " + nomes.get(i));
}

for (String nome : nomes)                // for-each: "para cada nome em nomes"
{
    System.out.println(nome);
}
```

| Preciso de... | Use |
|---|---|
| só percorrer e ler | for-each |
| o índice (posição, `[i]`, separador entre itens) | clássico |
| começar do meio, pular de 2 em 2, andar de trás para frente | clássico |
| remover itens enquanto percorre | nenhum dos dois direto: `removeIf` (ver [ArrayList](#7-arraylist)) |

### `length` × `length()` × `size()` (clássica de prova)

| Estrutura | Tamanho | Tipo |
|---|---|---|
| array `int[] v` | `v.length` | atributo (sem parênteses) |
| `String s` | `s.length()` | método |
| `ArrayList<T> lista` | `lista.size()` | método |

### O `elementos()` da Pilha, explicado

```java
public String elementos()
{
    String s = "";
    for (int i = 0; i < indice; i++)   // até indice (posições ocupadas), não até conteudo.length
    {
        s = s + conteudo[i];
        if (i < (indice - 1))          // vírgula em todos, menos no último
        {
            s = s + ", ";
        }
    }
    return s;                          // "primeiro, segundo, terceiro"
}
```

### Pegadinhas

```java
int[] v = {1, 2, 3};
for (int i = 0; i <= v.length; i++)   // ❌ o <= deixa chegar em i = 3
{
    System.out.print(v[i] + " ");
}
// imprime "1 2 3 " e depois: ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
```

- Índices vão de `0` a `tamanho - 1`: use `<`, não `<=`.
- A variável `i` declarada no `for` **só existe dentro dele**.
- `break` sai do laço; `continue` pula para a próxima volta:

```java
for (int i = 0; i < 5; i++)
{
    if (i == 1)
    {
        continue;   // pula o 1
    }
    if (i == 4)
    {
        break;      // para no 4
    }
    System.out.print(i + " ");
}
// 0 2 3
```

### Padrões que caem

```java
// Acumulador (soma / média)
double soma = 0;
for (double n : notas)
{
    soma += n;
}
double media = soma / notas.size();

// Maior elemento (a mesma lógica do Estante.maior do Exercicio9)
int maior = numeros.get(0);
for (int i = 1; i < numeros.size(); i++)
{
    if (numeros.get(i) > maior)
    {
        maior = numeros.get(i);
    }
}
```

`while` (testa antes, pode rodar 0 vezes) e `do-while` (testa depois, roda pelo menos 1 vez) são as alternativas quando não se sabe quantas voltas serão.

---

<h2 align="left" id="6-generics">🧬 6. Generics</h2>

Generics permitem passar **um tipo como parâmetro** para uma classe, interface ou método. Você escreve o código uma vez com um tipo coringa `T` e, na hora de usar, diz qual é o tipo real: `Caixa<String>`, `Caixa<Livro>`...

### O problema que eles resolvem

```java
// Sem generics ("raw type"): tudo vira Object
ArrayList lista = new ArrayList();
lista.add("texto");
lista.add(42);                       // compila: aceita qualquer coisa misturada
String s = (String) lista.get(1);    // compila, mas estoura ClassCastException ao RODAR

// Com generics
ArrayList<String> nomes = new ArrayList<>();
nomes.add("texto");
nomes.add(42);                       // ❌ erro de COMPILAÇÃO: int cannot be converted to String
String n = nomes.get(0);             // ✅ sem cast
```

| | Sem generics (`Object`) | Com generics (`<T>`) |
|---|---|---|
| Mistura tipos? | Sim | Não: o compilador barra |
| Precisa de cast ao tirar? | Sim | Não |
| Quando o erro aparece | Em execução (`ClassCastException`) | Em compilação |

É exatamente a diferença entre a `Pilha` do professor (`Object[]`, [Pilha.java](../Pilha.java)) e a `CaixaLimitada<T>` do [Exercicio10](../Exercicio10.java).

### Vocabulário

| Termo | Exemplo | O que é |
|---|---|---|
| Parâmetro de tipo | `class Caixa<T>` | o "buraco" na declaração |
| Argumento de tipo | `Caixa<String>` | o tipo real escolhido no uso |
| Diamante | `new Caixa<>()` | o compilador deduz o tipo pelo lado esquerdo |
| Tipo limitado | `<T extends Comparable<T>>` | restringe quais tipos podem entrar |

Letras por convenção: `T` (Type), `E` (Element), `K` (Key), `V` (Value), `N` (Number).

### 1) Classe genérica ([17-Caixa](../../exércicios%20-%20POO/java/17-Caixa/Caixa.java))

```java
public class Caixa<T>
{
    private T conteudo;

    public void guardar(T conteudo)
    {
        this.conteudo = conteudo;
    }

    public T retirar()
    {
        T retirado = this.conteudo;
        this.conteudo = null;
        return retirado;
    }
}

Caixa<String> c = new Caixa<>();
c.guardar("oi");
String s = c.retirar();   // sem cast
```

### 2) Mais de um tipo ([18-Par](../../exércicios%20-%20POO/java/18-Par/Par.java))

```java
public class Par<K, V>
{
    private K chave;
    private V valor;
    // construtor e getters
}

Par<String, Integer> p = new Par<>("idade", 20);
int x = p.getValor() + 1;   // 21: o Integer vira int sozinho (unboxing)
```

### 3) Interface genérica ([Exercicio10](../Exercicio10.java))

```java
interface Caixa<T>
{
    void guardar(T item);
    T retirar();
    boolean estaVazia();
}

class CaixaLimitada<T> implements Caixa<T> { ... }    // continua genérica
class CaixaDeTexto implements Caixa<String> { ... }   // fixa o tipo: T vira String
```

Na segunda forma, os métodos implementados ficam `public void guardar(String item)` e `public String retirar()`.

### 4) Método genérico ([7-Repositorio](../../exércicios%20-%20POO%202/java/7-Repositorio/Repositorio.java))

```java
// o <T> antes do retorno declara um T só deste método
public static <T> void trocar(T[] vetor, int i, int j)
{
    T aux = vetor[i];
    vetor[i] = vetor[j];
    vetor[j] = aux;
}

Repositorio.trocar(nomes, 0, 2);     // T = String
Repositorio.trocar(numeros, 0, 1);   // T = Integer
```

Método `static` **não enxerga** o `T` da classe (o `T` da classe é de cada objeto), por isso declara o seu próprio.

### 5) Tipo limitado (`extends`)

```java
public static <T extends Comparable<T>> T maior(T a, T b)
{
    if (a.compareTo(b) >= 0)
    {
        return a;
    }
    return b;
}

maior(3, 7);                  // 7
maior("banana", "abacaxi");   // "banana" (ordem alfabética)
```

Só com `<T>`, o compilador sabe apenas que `T` é um `Object`, e `Object` não tem `compareTo()`: erro de compilação. O `extends` garante que todo `T` tem aquele método. Dentro do `< >` usa-se `extends` até para interfaces (nunca `implements`):

- `Repositorio<T extends Identificavel>` → pode chamar `item.getId()` ([7-Repositorio](../../exércicios%20-%20POO%202/java/7-Repositorio/Repositorio.java))
- `<T extends Comparable<T>> T maior(Estante<T> estante)` → pode chamar `compareTo()` ([Exercicio9](../Exercicio9.java))

### Wrappers e autoboxing

Generics só aceitam **objetos** (tipos de referência), nunca primitivos:

| Primitivo | Wrapper |
|---|---|
| `int` | `Integer` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |
| `long` | `Long` |

Em `ArrayList<Integer> nums; nums.add(7);` o Java converte `int → Integer` sozinho (**autoboxing**); na volta, `Integer → int` (**unboxing**).

### O que NÃO compila

| Código | Erro | Por quê |
|---|---|---|
| `ArrayList<int> l;` | `unexpected type` | primitivo não entra; use `Integer` |
| `T t = new T();` | `unexpected type` | o `T` some depois da compilação (*type erasure*), então não dá para instanciar |
| `class A<T> { static T valor; }` | `non-static type variable T cannot be referenced from a static context` | `static` é da classe; `T` é de cada objeto |
| `Repositorio<String> r;` (com `T extends Identificavel`) | `type argument String is not within bounds of type-variable T` | `String` não implementa `Identificavel` |
| `ArrayList<Object> l = new ArrayList<String>();` | `incompatible types` | `ArrayList<String>` **não** é um `ArrayList<Object>`, mesmo `String` sendo um `Object` |

> **Se aparecer `?` (curinga):** `List<?>` é uma lista de qualquer tipo (só para ler); `List<? extends Number>` é uma lista de `Number` ou de qualquer filha (`Integer`, `Double`...). É o jeito de contornar a última linha da tabela.

---

<h2 align="left" id="7-arraylist">📋 7. ArrayList</h2>

`ArrayList<E>` é uma lista que **cresce sozinha**, do pacote `java.util` (precisa de `import java.util.ArrayList;`). Por dentro é um array, que o Java troca por um maior quando enche.

### Array × ArrayList

| | Array `String[]` | `ArrayList<String>` |
|---|---|---|
| Tamanho | Fixo no `new String[10]` | Cresce e diminui |
| Primitivos | Aceita (`int[]`) | Não (`ArrayList<Integer>`) |
| Ler / gravar | `v[i]`, `v[i] = x` | `lista.get(i)`, `lista.set(i, x)` |
| Tamanho | `v.length` | `lista.size()` |
| Import | Não precisa | `java.util.ArrayList` |
| `System.out.println(...)` | `[Ljava.lang.String;@1b6d3586` (tipo + endereço) | `[a, b, c]` |

### Criando

```java
import java.util.ArrayList;
import java.util.List;

ArrayList<String> nomes = new ArrayList<>();
List<String> nomes2 = new ArrayList<>();   // variável do tipo da INTERFACE (polimorfismo da AV1)
```

A segunda forma é a preferida, e é a que aparece no Spring: quem usa a variável só depende de `List`, e a implementação pode mudar sem mexer no resto.

### Métodos (com os resultados reais)

```java
ArrayList<String> frutas = new ArrayList<>();
frutas.add("maçã");          // [maçã]
frutas.add("banana");        // [maçã, banana]
frutas.add(0, "uva");        // [uva, maçã, banana]  ← insere na posição 0 e empurra os outros
frutas.size();               // 3
frutas.get(1);               // "maçã"
frutas.set(1, "pera");       // [uva, pera, banana]  ← troca (e devolve o antigo: "maçã")
frutas.contains("banana");   // true
frutas.indexOf("kiwi");      // -1 (não achou)
frutas.remove("banana");     // true → [uva, pera]
frutas.isEmpty();            // false
frutas.clear();              // []
```

| Método | Faz | Retorna |
|---|---|---|
| `add(e)` | adiciona no fim | `true` |
| `add(i, e)` | insere na posição `i` | — |
| `get(i)` | lê a posição `i` | o elemento |
| `set(i, e)` | troca a posição `i` | o elemento antigo |
| `remove(int i)` | remove pela **posição** | o elemento removido |
| `remove(Object o)` | remove pelo **valor** (1ª ocorrência) | `true` / `false` |
| `size()` | quantidade | `int` |
| `isEmpty()` | está vazia? | `boolean` |
| `contains(o)` | existe? | `boolean` |
| `indexOf(o)` | posição da 1ª ocorrência | `int` (`-1` se não achar) |
| `clear()` | esvazia | — |
| `removeIf(cond)` | remove todos que atendem à condição | `boolean` |

### Pilha × Fila com ArrayList

| Estrutura | Entra no | Sai do | Código da saída |
|---|---|---|---|
| Pilha (LIFO: último a entrar, primeiro a sair) | fim | **fim** | `itens.remove(itens.size() - 1)` |
| Fila (FIFO: primeiro a entrar, primeiro a sair) | fim | **começo** | `itens.remove(0)` |

A `CaixaLimitada` do [Exercicio10](../Exercicio10.java) é uma pilha. A [Questão 1 do simulado](#13-simulado) é uma fila.

### O molde que já caiu duas vezes (Estante e CaixaLimitada)

```java
class Colecao<T>
{
    private ArrayList<T> itens;    // 1. lista genérica privada
    private int capacidade;        // 2. limite

    public Colecao(int capacidade)
    {
        if (capacidade <= 0)       // 3. valida o construtor → IllegalArgumentException
        {
            throw new IllegalArgumentException("Capacidade inválida");
        }
        this.capacidade = capacidade;
        this.itens = new ArrayList<>();   // 4. NÃO esqueça de criar a lista (senão NullPointerException)
    }

    public void adicionar(T item)
    {
        if (item == null)                 // argumento ruim → IllegalArgumentException
        {
            throw new IllegalArgumentException("Item nulo");
        }
        if (itens.size() == capacidade)   // estado ruim → IllegalStateException
        {
            throw new IllegalStateException("Cheia");
        }
        itens.add(item);
    }
}
```

### Pegadinhas

**`remove(int)` × `remove(Object)` com `Integer`:**

```java
ArrayList<Integer> nums = new ArrayList<>();
nums.add(10);
nums.add(20);
nums.add(30);
nums.add(1);

nums.remove(1);                    // remove a POSIÇÃO 1 (o 20) → [10, 30, 1]
nums.remove(Integer.valueOf(1));   // remove o VALOR 1          → [10, 30]
```

**Remover dentro do for-each:**

```java
for (String s : letras)
{
    if (s.equals("A"))
    {
        letras.remove(s);   // ❌ ConcurrentModificationException
    }
}

letras.removeIf(s -> s.equals("A"));   // ✅
```

Também funciona um `for` clássico de trás para frente: `for (int i = lista.size() - 1; i >= 0; i--)`.

**`contains`, `indexOf` e `remove(Object)` usam `equals()`:** se a sua classe não sobrescrever `equals()`, eles comparam **referência** (mesmo objeto na memória), não conteúdo (perguntas 38 e 39 das [Perguntas dos Slides](../../exércicios%20-%20POO%202/md/PERGUNTAS_Slides.md)).

**Posição inexistente:** `new ArrayList<String>().get(0)` → `IndexOutOfBoundsException: Index 0 out of bounds for length 0`.

**Ordenar:** `Collections.sort(lista)` (de `java.util.Collections`) só funciona se o tipo for `Comparable`. Com o `Livro` do [Exercicio9](../Exercicio9.java), que compara por preço, sai `[O Cortiço, Dom Casmurro, Clean Code]`.

---

<h2 align="left" id="8-excecoes">💥 8. Exceções</h2>

Exceção é um **objeto** que representa um erro em tempo de execução. Quando ela é **lançada** (`throw`), o fluxo normal para na hora e o Java procura, subindo pelos métodos que fizeram a chamada, um `catch` que trate aquele tipo. Se ninguém tratar, o programa termina e imprime o *stack trace*. Material base: [POO - Exercícios exceções.pdf](../../pdf/POO%20-%20Exercícios%20exceções.pdf).

### Hierarquia

```mermaid
flowchart TD
    T[Throwable] --> ER["Error<br/>(problema da JVM: não se trata)"]
    T --> EX["Exception<br/>CHECKED"]
    EX --> IO[IOException]
    EX --> IE[InterruptedException]
    EX --> PC["PilhaCheiaException<br/>(sua: extends Exception)"]
    EX --> RT["RuntimeException<br/>UNCHECKED"]
    RT --> IAE[IllegalArgumentException]
    IAE --> NFE[NumberFormatException]
    RT --> ISE[IllegalStateException]
    RT --> NPE[NullPointerException]
    RT --> AE[ArithmeticException]
    RT --> IOOBE[IndexOutOfBoundsException]
    IOOBE --> AIOOBE[ArrayIndexOutOfBoundsException]
    RT --> CCE[ClassCastException]
```

### Checked × unchecked (a pergunta mais provável)

| | Checked | Unchecked |
|---|---|---|
| Herda de | `Exception` (mas não de `RuntimeException`) | `RuntimeException` |
| O compilador obriga a tratar? | **Sim**: ou `try/catch`, ou `throws` na assinatura | Não |
| Representa | problema externo e previsível (arquivo, rede, interrupção) | erro de programação, argumento ou estado inválido |
| Exemplos | `IOException`, `InterruptedException`, `PilhaCheiaException` | `IllegalArgumentException`, `IllegalStateException`, `NullPointerException`, `ArithmeticException` |

`Error` (ex.: `StackOverflowError`, `OutOfMemoryError`) também não é verificado pelo compilador, mas é problema da JVM, não se trata.

### As 5 palavras

| Palavra | Onde | Para quê |
|---|---|---|
| `try` | bloco | código que pode lançar exceção |
| `catch (Tipo e)` | depois do `try` | trata um tipo de exceção |
| `finally` | depois dos `catch` | roda **sempre** (com ou sem exceção, até com `return`) |
| `throw` | dentro do método | **lança**: `throw new IllegalArgumentException("...");` |
| `throws` | assinatura do método | **avisa** que pode lançar: `public void acrescenta(Object o) throws PilhaCheiaException` |

> `throw` (sem s) é a ação e vem seguido de um **objeto**. `throws` (com s) é o aviso e vem seguido de **nomes de classes**.

### Fluxo do try / catch / finally

```java
public static int dividir(int a, int b)
{
    try
    {
        System.out.println("A");
        int r = a / b;
        System.out.println("B");
        return r;
    }
    catch (ArithmeticException e)
    {
        System.out.println("C: " + e.getMessage());
        return -1;
    }
    finally
    {
        System.out.println("D");
    }
}
```

| Chamada | Saída | O que aconteceu |
|---|---|---|
| `dividir(10, 2)` | `A` `B` `D`, retorna `5` | sem exceção: o try inteiro, depois o finally |
| `dividir(10, 0)` | `A` `C: / by zero` `D`, retorna `-1` | exceção na divisão: o resto do try (`B`) é **pulado** |

Regras:

1. Deu exceção dentro do `try` → as linhas seguintes do `try` **não executam**.
2. O Java testa os `catch` **de cima para baixo** e entra só no **primeiro compatível** (mesmo tipo ou classe mãe).
3. O `finally` roda sempre, mesmo se o `try` ou o `catch` tiver `return`.
4. Depois disso o programa **continua normalmente** na linha seguinte ao bloco.
5. Se nenhum `catch` for compatível, o `finally` roda e a exceção **continua subindo**.

### Propagação: a exceção "sobe"

```java
static void nivel3(int x)
{
    if (x < 0)
    {
        throw new IllegalArgumentException("x negativo");
    }
    System.out.println("nivel3 ok");
}

static void nivel2(int x)
{
    System.out.println("entrando no nivel2");
    nivel3(x);
    System.out.println("saindo do nivel2");   // não executa
}

// no main:
try
{
    nivel2(-1);
}
catch (IllegalArgumentException e)
{
    System.out.println("main tratou: " + e.getMessage());
}
```

Saída: `entrando no nivel2` e `main tratou: x negativo`.

### Ordem dos catch: do mais específico para o mais genérico

```java
try
{
    Integer.parseInt("x");
}
catch (Exception e)                   // pega TUDO...
{
}
catch (IllegalArgumentException e)    // ❌ "exception IllegalArgumentException has already been caught"
{
}
```

Multi-catch (um bloco para vários tipos):

```java
catch (IllegalArgumentException | IllegalStateException e)   // ✅ trata os dois igual
catch (NumberFormatException | IllegalArgumentException e)   // ❌ uma é filha da outra
```

### IllegalArgumentException × IllegalStateException

| | `IllegalArgumentException` | `IllegalStateException` |
|---|---|---|
| O problema está... | no **argumento** recebido | no **estado** atual do objeto |
| O mesmo valor funcionaria depois? | Não, é inválido sempre | Sim, se o estado mudar |
| Exemplos | `guardar(null)`, preço `-10`, capacidade `0`, posição que não existe | `guardar(x)` com a caixa cheia, `retirar()` com ela vazia |

Em uma linha (é a resposta do item c do [Exercicio10](../Exercicio10.java)): *argumento errado → Argument; argumento certo na hora errada → State.*

### Criando a sua própria exceção

```java
// checked: herda de Exception → quem chama é OBRIGADO a tratar
class PilhaCheiaException extends Exception
{
    public PilhaCheiaException()
    {
        super("Pilha cheia.");   // mensagem padrão
    }

    public PilhaCheiaException(String mensagem)
    {
        super(mensagem);         // mensagem personalizada
    }
}

// unchecked: herda de RuntimeException → tratar é opcional
class SaldoInsuficienteException extends RuntimeException
{
    public SaldoInsuficienteException(String mensagem)
    {
        super(mensagem);
    }
}
```

- O nome termina em `Exception` (convenção).
- O `super(mensagem)` guarda o texto que depois sai em `e.getMessage()`.
- Sendo checked, o método que lança declara `throws PilhaCheiaException`, e quem chama trata ou repassa. Se esquecer: `unreported exception PilhaCheiaException; must be caught or declared to be thrown`.

### Usando uma exceção checked: tratar ou repassar

```java
// Opção 1: tratar
try
{
    p.acrescenta("x");
}
catch (PilhaCheiaException e)
{
    System.out.println("Erro: " + e.getMessage());   // Erro: Pilha cheia.
}

// Opção 2: repassar para quem chamou
public static void main(String[] args) throws PilhaCheiaException
{
    p.acrescenta("x");
}
```

### Exceções comuns (com a mensagem real)

| Exceção | Causa | Exemplo |
|---|---|---|
| `NullPointerException` | chamar método em `null` | `String s = null; s.length();` |
| `ArithmeticException` | divisão **inteira** por zero | `10 / 0` → `/ by zero` |
| `ArrayIndexOutOfBoundsException` | posição fora do array | `Index 3 out of bounds for length 3` |
| `IndexOutOfBoundsException` | posição fora da lista | `lista.get(0)` numa lista vazia |
| `NumberFormatException` | converter texto que não é número | `Integer.parseInt("abc")` → `For input string: "abc"` |
| `ClassCastException` | cast para o tipo errado | `(Integer) objetoQueEraString` |
| `ConcurrentModificationException` | alterar a lista dentro do for-each | ver [ArrayList](#7-arraylist) |
| `IllegalThreadStateException` | `start()` duas vezes na mesma thread | ver [Threads](#9-threads) |
| `InterruptedException` (checked) | thread interrompida no `sleep` / `join` | ver [Threads](#9-threads) |

> **Pegadinha:** `10.0 / 0` **não** lança exceção: dá `Infinity` (e `0.0 / 0` dá `NaN`). Só a divisão de **inteiros** por zero lança `ArithmeticException`.

### Métodos úteis da exceção

- `e.getMessage()` → a mensagem passada no construtor.
- `e.printStackTrace()` → imprime o tipo, a mensagem e o caminho das chamadas.
- `e.getClass().getSimpleName()` → só o nome do tipo (`"NumberFormatException"`).

### Más práticas

```java
catch (Exception e) { }   // ❌ "engole" qualquer erro em silêncio (é o que está no main do PDF)
```

Um `catch` vazio esconde até bugs, como um `NullPointerException`. Prefira capturar o tipo específico e, no mínimo, imprimir `e.getMessage()`.

### try-with-resources (se aparecer)

```java
try (Scanner sc = new Scanner(System.in))
{
    int n = sc.nextInt();
}
// o Scanner é fechado sozinho no fim, com ou sem exceção
```

---

<h2 align="left" id="9-threads">🧵 9. Threads</h2>

Uma **thread** é uma linha de execução dentro do programa. Todo programa Java começa com uma, a thread **`main`**. Criando outras, o programa faz várias coisas "ao mesmo tempo" (**concorrência**).

| | Processo | Thread |
|---|---|---|
| O que é | um programa rodando | uma linha de execução **dentro** do processo |
| Memória | própria, isolada | **compartilhada** com as outras threads do processo |
| Custo | pesado | leve |

Onde aparece: o loop do jogo no seu [a.java](../../a.java) (Demon Attack), servidores (o Tomcat do Spring atende cada requisição numa thread), downloads, telas que não podem travar.

### Três jeitos de criar

**1. Herdando de `Thread`**

```java
class MinhaThread extends Thread
{
    private String nome;

    public MinhaThread(String nome)
    {
        this.nome = nome;
    }

    @Override
    public void run()   // o que a thread vai fazer
    {
        for (int i = 1; i <= 3; i++)
        {
            System.out.println(nome + " -> " + i);
        }
    }
}

MinhaThread t = new MinhaThread("M");
t.start();
```

**2. Implementando `Runnable` (o preferido)**

```java
class Tarefa implements Runnable
{
    @Override
    public void run()
    {
        System.out.println("trabalhando em " + Thread.currentThread().getName());
    }
}

Thread t = new Thread(new Tarefa());   // a Thread recebe a tarefa no construtor
t.start();
```

**3. Lambda (um Runnable em uma linha)**

```java
Thread t = new Thread(() -> System.out.println("oi de outra thread"));
t.start();
```

| | `extends Thread` | `implements Runnable` |
|---|---|---|
| Herança | gasta a única herança da classe | a classe continua livre para herdar de outra |
| Separação | a tarefa **é** a thread | a tarefa fica separada de quem a executa |
| Quando usar | exemplos simples | quase sempre |

> **Exemplo real no repositório:** o [a.java](../../a.java) declara `public class a extends Canvas implements Runnable`. Como ele **já herda de `Canvas`** (e Java não tem herança múltipla), o único jeito de virar uma thread é pelo `Runnable`. Depois ele faz `new Thread(this).start();`, passando a si mesmo como tarefa, e o `run()` vira o loop do jogo.

### `start()` × `run()` (pegadinha nº 1)

```java
Thread t = new Thread(() -> System.out.println("rodando em: " + Thread.currentThread().getName()));
t.run();     // rodando em: main      ← chamada comum de método: NÃO cria thread
t.start();   // rodando em: Thread-0  ← cria a thread nova, e ELA chama o run()
```

| | `t.start()` | `t.run()` |
|---|---|---|
| Cria uma thread nova? | ✅ | ❌ |
| Onde o código roda | na thread nova | na thread que chamou (ex.: `main`) |
| Pode chamar 2 vezes? | ❌ `IllegalThreadStateException` | sim (é só um método) |

### `sleep` e `join`, e a ligação com exceções

```java
Thread.sleep(100);   // pausa a thread ATUAL por 100 ms
t.join();            // a thread atual espera t terminar
```

Os dois lançam `InterruptedException`, que é **checked**, então é obrigatório tratar ou declarar.

Dentro do `run()` **não dá** para usar `throws`: o `run()` do `Runnable` não declara nenhuma exceção, e quem sobrescreve não pode acrescentar exceção checked (`run() in A cannot implement run() in Runnable`). Então o `try/catch` fica lá dentro:

```java
@Override
public void run()
{
    for (int i = 1; i <= 3; i++)
    {
        System.out.println(nome + " -> " + i);
        try
        {
            Thread.sleep(100);
        }
        catch (InterruptedException e)
        {
            System.out.println(nome + " foi interrompida");
            return;
        }
    }
}
```

No `main` dá para só repassar: `public static void main(String[] args) throws InterruptedException`.

### A ordem não é garantida

Duas threads `X` e `Y` com o `run()` acima (pausando 100 ms a cada volta). Uma saída possível:

```
X -> 1
Y -> 1
X -> 2
Y -> 2
X -> 3
Y -> 3
```

Quem decide quem roda e quando é o **escalonador** do sistema operacional. Numa questão de "o que imprime?", se não houver `join()` controlando, a resposta é: **a ordem pode variar**.

Com `join()` a ordem fica garantida:

```java
Thread t1 = new Thread(() -> System.out.println("T1 trabalhando"));
System.out.println("antes");
t1.start();
t1.join();                      // main espera o t1 acabar
System.out.println("depois");
// antes / T1 trabalhando / depois  (sempre nessa ordem)
```

### Estados de uma thread

| Estado | Quando |
|---|---|
| `NEW` | criada com `new`, ainda sem `start()` |
| `RUNNABLE` | rodando ou pronta para rodar |
| `BLOCKED` | esperando para entrar num trecho `synchronized` |
| `WAITING` | esperando sem prazo (ex.: `join()`) |
| `TIMED_WAITING` | esperando com prazo (ex.: `sleep(100)`) |
| `TERMINATED` | o `run()` terminou |

`t.getState()` mostra o estado: antes do `start()` dá `NEW`; depois do `join()`, `TERMINATED`.

### Condição de corrida e `synchronized`

Duas threads somando 100 000 cada uma no mesmo contador:

```java
class Contador
{
    private int valor = 0;

    public void incrementar()
    {
        valor++;   // parece 1 passo, mas são 3: ler, somar 1, gravar
    }

    public int getValor()
    {
        return valor;
    }
}

Contador c = new Contador();
Runnable r = () ->
{
    for (int i = 0; i < 100_000; i++)
    {
        c.incrementar();
    }
};
Thread a = new Thread(r);
Thread b = new Thread(r);
a.start();
b.start();
a.join();
b.join();
System.out.println(c.getValor());   // deveria ser 200000...
```

Rodando 3 vezes aqui deu **113063**, **197654** e **200000**. As duas threads leem o mesmo valor ao mesmo tempo e uma "atropela" a soma da outra. Às vezes, por sorte, dá certo, e é isso que torna o bug difícil de achar.

Correção: `public synchronized void incrementar()`. Assim só **uma thread por vez** entra no método, e o resultado é **200000** sempre.

> **Pegadinha:** um `try/catch` em volta do `t.start()` **não** pega exceção que aconteça dentro do `run()`. Ela acontece em outra thread, com a sua própria pilha de chamadas.

---

<h2 align="left" id="10-spring">🍃 10. Spring Boot</h2>

**Spring** é um framework Java para construir aplicações, principalmente web e APIs. **Spring Boot** é o jeito "pronto para usar" do Spring: já vem configurado e com um servidor web (**Tomcat**) embutido. Você roda o `main` e a API está no ar em `http://localhost:8080`.

| | Spring | Spring Boot |
|---|---|---|
| Configuração | manual (muita) | automática (*auto-configuration*) |
| Servidor | instalar e configurar à parte | Tomcat embutido |
| Dependências | uma a uma | *starters* (ex.: `spring-boot-starter-web` traz tudo de web) |
| Rodar | gerar e implantar no servidor | rodar o `main` |

### Vocabulário

| Termo | O que é |
|---|---|
| **Maven** | ferramenta que baixa as dependências e compila o projeto |
| **`pom.xml`** | arquivo do Maven: versão do Java, do Spring e as dependências ([o deste repositório](../../pom.xml)) |
| **groupId / artifactId** | "sobrenome" e "nome" do projeto (`br.com.minhaempresa` / `primeiroexemplo`) |
| **Starter** | pacote de dependências prontas (`spring-boot-starter-web` é o "Spring Web" do Initializr) |
| **Tomcat** | servidor HTTP que recebe as requisições (porta 8080) |
| **Rota / endpoint** | URL + método HTTP que chama um método Java (`GET /hello`) |
| **JSON** | formato de texto em que os objetos Java são devolvidos: `{"id":2,"nome":"Mouse"}` |
| **Anotação** | `@Algo` em cima de classe, método ou parâmetro, que dá instruções ao Spring |

### Criando o projeto (roteiro do professor)

1. `Ctrl + Shift + P` → **Spring Initializr: Create a Maven Project**
2. Versão do Spring Boot (no roteiro, 4.0.3) → linguagem **Java**
3. Group Id `br.com.minhaempresa` → Artifact Id `primeiroexemplo`
4. Empacotamento **Jar** → Java **17**
5. Dependência **Spring Web**
6. Escolher a pasta e abrir o projeto no VS Code

Pré-requisitos: JDK ([adoptium.net](https://adoptium.net)), VS Code, Git e as extensões **Extension Pack for Java** e **Spring Boot Extension Pack**. Roteiro completo: [Criando um primeiro projeto Spring Boot.txt](../../pdf/Criando%20um%20primeiro%20projeto%20Spring%20Boot.txt). (O [pom.xml](../../pom.xml) deste repositório está na 3.5.6; as anotações que caem na prova são as mesmas nas duas versões.)

### Estrutura gerada

```
primeiroexemplo/
├── pom.xml                                        ← dependências (Maven)
└── src/
    ├── main/
    │   ├── java/br/com/minhaempresa/primeiroexemplo/
    │   │   ├── PrimeiroExemploApplication.java    ← main + @SpringBootApplication
    │   │   └── HelloController.java               ← suas rotas
    │   └── resources/
    │       └── application.properties             ← configurações (ex.: server.port)
    └── test/                                      ← testes
```

### A classe principal

```java
package br.com.minhaempresa.primeiroexemplo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PrimeiroExemploApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(PrimeiroExemploApplication.class, args);   // sobe o Tomcat
    }
}
```

`@SpringBootApplication` junta três anotações: `@Configuration`, `@EnableAutoConfiguration` e `@ComponentScan`. A última faz o Spring **procurar as suas classes (controllers, services) no mesmo pacote e nos subpacotes**. É por isso que o roteiro manda criar o `HelloController` "no mesmo local" da classe principal: fora dali o Spring não acha a classe e a rota dá 404.

Rodando sem nenhuma rota, `http://localhost:8080` mostra a **Whitelabel Error Page**. É o erro **404** (não existe rota para `/`), não um problema no projeto.

### Primeira rota

```java
package br.com.minhaempresa.primeiroexemplo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController
{
    @GetMapping("/hello")
    public String hello()
    {
        return "Bem vindo ao Spring Boot";
    }
}
```

`GET http://localhost:8080/hello` → `Bem vindo ao Spring Boot`. Quem define a URL é o `@GetMapping`, não o nome do método. No roteiro o método se chama `Hello()`, com maiúscula, e funciona igual (mas a convenção é minúscula). Depois de mudar o código, **pare e rode de novo**.

Com parâmetro na URL:

```java
@GetMapping("/hello")
public String hello(@RequestParam(defaultValue = "mundo") String nome)
{
    return "Olá, " + nome + "!";
}
// /hello            → Olá, mundo!
// /hello?nome=Lucas → Olá, Lucas!
```

### Anotações principais

| Anotação | Onde | Para quê |
|---|---|---|
| `@SpringBootApplication` | classe do `main` | liga a configuração automática e a busca de componentes |
| `@RestController` | classe | classe que responde requisições; o retorno vai **direto** na resposta (texto ou JSON) |
| `@RequestMapping("/produtos")` | classe | prefixo comum a todas as rotas da classe |
| `@GetMapping` | método | responde `GET` (ler) |
| `@PostMapping` | método | responde `POST` (criar) |
| `@PutMapping` | método | responde `PUT` (atualizar) |
| `@DeleteMapping` | método | responde `DELETE` (apagar) |
| `@PathVariable` | parâmetro | pega um pedaço da URL: `/produtos/{id}` → `id` |
| `@RequestParam` | parâmetro | pega um parâmetro da query: `/hello?nome=Lucas` |
| `@RequestBody` | parâmetro | converte o JSON do corpo da requisição num objeto Java |
| `@Service` | classe | classe de regra de negócio; o Spring cria e gerencia o objeto |
| `@Autowired` | construtor ou atributo | pede ao Spring para injetar uma dependência (com um construtor só, é opcional) |

> `@Controller` × `@RestController`: o `@Controller` devolve o **nome de uma página** (HTML); o `@RestController` (= `@Controller` + `@ResponseBody`) devolve os **dados**. Em API usa-se o `@RestController`.

### Métodos HTTP e códigos de status

| Método | Ação |
|---|---|
| `GET` | ler |
| `POST` | criar |
| `PUT` | atualizar |
| `DELETE` | apagar |

| Código | Significado |
|---|---|
| `200` | OK |
| `201` | criado |
| `400` | requisição inválida (*Bad Request*) |
| `404` | não encontrado |
| `500` | erro no servidor (ex.: exceção não tratada) |

O navegador só faz `GET` pela barra de endereço. Para testar `POST`, use Postman, Insomnia ou `curl`:

```bash
curl -X POST -H "Content-Type: application/json" \
     -d '{"id":3,"nome":"Monitor","preco":900.0}' \
     http://localhost:8080/produtos
```

### Exemplo completo: a AV2 inteira num lugar só

**`Produto`**: encapsulamento + sobrecarga de construtor.

```java
public class Produto
{
    private int id;
    private String nome;
    private double preco;

    public Produto()   // sem parâmetros: o Spring usa para montar o objeto a partir do JSON
    {
    }

    public Produto(int id, String nome, double preco)
    {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    // getNome/setNome e getPreco/setPreco no mesmo formato
}
```

**`ProdutoService`**: `List` + `ArrayList` + for-each + exceções.

```java
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProdutoService
{
    private List<Produto> produtos = new ArrayList<>();

    public ProdutoService()
    {
        produtos.add(new Produto(1, "Teclado", 150.0));
        produtos.add(new Produto(2, "Mouse", 80.0));
    }

    public List<Produto> listar()
    {
        return produtos;
    }

    public Produto buscar(int id)
    {
        for (Produto p : produtos)
        {
            if (p.getId() == id)
            {
                return p;
            }
        }
        throw new IllegalArgumentException("Produto não encontrado: " + id);
    }

    public Produto adicionar(Produto produto)
    {
        if (produto.getNome() == null || produto.getNome().isBlank())
        {
            throw new IllegalArgumentException("Nome do produto é obrigatório");
        }
        produtos.add(produto);
        return produto;
    }
}
```

**`ProdutoController`**: rotas + injeção de dependência + exceção virando código HTTP.

```java
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/produtos")
public class ProdutoController
{
    private final ProdutoService service;

    public ProdutoController(ProdutoService service)   // o Spring passa o service aqui
    {
        this.service = service;
    }

    @GetMapping                                        // GET /produtos
    public List<Produto> listar()
    {
        return service.listar();
    }

    @GetMapping("/{id}")                               // GET /produtos/2
    public Produto buscar(@PathVariable int id)
    {
        try
        {
            return service.buscar(id);
        }
        catch (IllegalArgumentException e)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping                                       // POST /produtos (com JSON no corpo)
    public Produto criar(@RequestBody Produto produto)
    {
        try
        {
            return service.adicionar(produto);
        }
        catch (IllegalArgumentException e)
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
}
```

Resultados (testados):

| Requisição | Status | Resposta |
|---|---|---|
| `GET /produtos` | `200` | `[{"id":1,"nome":"Teclado","preco":150.0},{"id":2,"nome":"Mouse","preco":80.0}]` |
| `GET /produtos/2` | `200` | `{"id":2,"nome":"Mouse","preco":80.0}` |
| `GET /produtos/99` | `404` | o `IllegalArgumentException` do service virou `ResponseStatusException` |
| `GET /produtos/abc` | `400` | `abc` não converte para `int` |
| `POST /produtos` com `{"id":3,"nome":"Monitor","preco":900.0}` | `200` | o produto volta em JSON e passa a aparecer no `GET /produtos` |
| `POST /produtos` com `{"id":4,"nome":"","preco":10}` | `400` | a validação do service barrou |
| `GET /` | `404` | Whitelabel Error Page no navegador |

```mermaid
sequenceDiagram
    participant N as Navegador / curl
    participant T as Tomcat (porta 8080)
    participant C as ProdutoController
    participant S as ProdutoService
    N->>T: GET /produtos/2
    T->>C: buscar(2)  [@GetMapping("/{id}")]
    C->>S: service.buscar(2)
    S-->>C: objeto Produto
    C-->>N: JSON {"id":2,"nome":"Mouse","preco":80.0}
```

### Onde está a POO em cada linha

| Conceito da disciplina | Onde aparece no Spring |
|---|---|
| Classes e objetos | O Spring cria **um objeto** de cada `@RestController` e `@Service` e reaproveita esse mesmo objeto |
| Construtor | **Injeção de dependência:** o Spring chama `new ProdutoController(service)` por você, passando o `ProdutoService` que ele mesmo criou |
| Getters | O Jackson (biblioteca de JSON que vem no starter) chama `getId()`, `getNome()`... para montar o JSON. Atributo `private` sem getter **não aparece** no JSON |
| Construtor vazio + setters | No `@RequestBody`, o Jackson faz `new Produto()` e chama `setNome(...)`, `setPreco(...)` com os dados do JSON |
| Generics + ArrayList | o `List<Produto>` devolvido vira um array JSON `[...]` |
| Exceções | `ResponseStatusException` vira código HTTP (404, 400); exceção **não tratada** vira **500** |
| Threads | o Tomcat atende cada requisição numa thread, e o `ProdutoService` é um objeto só, compartilhado por todas. `ArrayList` não é segura para várias threads (ver [condição de corrida](#9-threads)) |
| Anotações | o `@Override` era só para o compilador; no Spring as anotações **comandam o comportamento** |
| Interface × implementação | variável do tipo `List`, objeto do tipo `ArrayList` |

### Pegadinhas do Spring

- Classe fora do pacote da principal → o Spring não encontra → 404.
- Mudou o código e não reiniciou → continua o comportamento antigo.
- `Port 8080 was already in use` → já tem outro projeto rodando. Pare o outro ou mude a porta no `application.properties`: `server.port=8081`.
- Esqueceu o `@RestController` → a classe vira uma classe comum e as rotas dão 404.
- Sem o starter web no `pom.xml` → os imports do Spring não compilam.
- Exceção não tratada no controller → 500.

---

<h2 align="left" id="11-perguntas">❓ 11. Perguntas rápidas</h2>

> Tente responder antes de abrir.

### Importação

**1. Precisa de import para usar `IllegalArgumentException`? E `ArrayList`?**
<details><summary>Resposta</summary>

`IllegalArgumentException` não: ela é de `java.lang`, que é importado automaticamente (assim como `String`, `Math`, `Thread` e `Exception`). `ArrayList` sim: `import java.util.ArrayList;`.
</details>

**2. `import java.util.*;` importa `java.util.concurrent.ExecutorService`?**
<details><summary>Resposta</summary>

Não. O curinga importa só as classes do próprio pacote `java.util`, não as dos subpacotes. Seria preciso `import java.util.concurrent.ExecutorService;`.
</details>

**3. Qual a diferença entre um `import` e uma dependência no `pom.xml`?**
<details><summary>Resposta</summary>

A dependência (Maven) **baixa** a biblioteca e coloca no projeto. O `import` só permite usar o nome curto de uma classe que já está disponível. Sem a dependência, o import do Spring dá `package ... does not exist`.
</details>

**4. Um arquivo pode ter duas `public class`?**
<details><summary>Resposta</summary>

Não. No máximo uma classe `public` por arquivo, com o mesmo nome do arquivo. As outras ficam sem modificador. (É o erro atual do [PilhaCheiaException.java](../PilhaCheiaException.java).)
</details>

### Getters, setters e construtores

**5. Por que validar no setter e fazer o construtor chamar o setter?**
<details><summary>Resposta</summary>

Para a regra ficar escrita num lugar só. Se o construtor atribuísse direto (`this.preco = preco`), daria para criar o objeto com valor inválido, e a regra teria de ser repetida. Chamando os setters, é impossível existir um objeto inválido.
</details>

**6. Por que lançar exceção é melhor do que dar `println("inválido")` no setter?**
<details><summary>Resposta</summary>

Com `println`, quem chamou não fica sabendo do erro e o objeto pode ficar com valor antigo ou `null`. Com `throw`, a atribuição não acontece e quem chamou é forçado a lidar com o erro (ou o programa para, mostrando onde).
</details>

**7. Quando criar só o getter, sem setter?**
<details><summary>Resposta</summary>

Quando o atributo não deve ser alterado diretamente de fora, só por métodos com regra. Ex.: `saldo` muda só por `depositar()` e `sacar()`; um `setSaldo()` deixaria criar ou sumir dinheiro sem passar pelas regras.
</details>

**8. O que é sobrecarga de construtor e para que serve o `this(...)`?**
<details><summary>Resposta</summary>

Ter vários construtores com listas de parâmetros diferentes, oferecendo várias formas de criar o objeto. O `this(...)` chama outro construtor da mesma classe, para a atribuição e a validação ficarem num lugar só. Ele tem que ser a primeira linha (Java 17).
</details>

**9. Os construtores `A(int a)` e `A(int b)` podem existir juntos?**
<details><summary>Resposta</summary>

Não. O nome do parâmetro não faz parte da assinatura; os dois são `A(int)`. Erro: `constructor A(int) is already defined in class A`.
</details>

**10. A classe só tem `Produto(String nome)`. `new Produto()` compila?**
<details><summary>Resposta</summary>

Não. Ao declarar qualquer construtor, o construtor padrão deixa de ser gerado. Para ter os dois, é preciso escrever o sem parâmetros também.
</details>

### if / else e for

**11. Por que `nome == null` vem antes de `nome.equals("")`?**
<details><summary>Resposta</summary>

Por causa do curto-circuito do `||`: se `nome == null` for verdadeiro, o lado direito nem é avaliado. Na ordem inversa, `nome.equals("")` com `nome` nulo lança `NullPointerException`.
</details>

**12. Para comparar Strings, `==` ou `equals`?**
<details><summary>Resposta</summary>

`equals`. O `==` compara se as duas variáveis apontam para o mesmo objeto na memória; `"abc" == new String("abc")` dá `false`. Para não ter problema com `null`, coloque o literal na frente: `"DESC10".equals(cupom)`.
</details>

**13. Qual a diferença entre `length`, `length()` e `size()`?**
<details><summary>Resposta</summary>

`v.length` é o tamanho de um array (atributo, sem parênteses). `s.length()` é o tamanho de uma `String` (método). `lista.size()` é a quantidade de elementos de uma `ArrayList` (método).
</details>

**14. Quando usar for-each e quando usar o for clássico?**
<details><summary>Resposta</summary>

For-each para só percorrer e ler. For clássico quando precisar do índice (posição, separador entre itens, pular, andar de trás para frente). Para remover enquanto percorre, use `removeIf` ou um for clássico de trás para frente.
</details>

### Generics e ArrayList

**15. O que são generics e quais as vantagens?**
<details><summary>Resposta</summary>

É passar tipos como parâmetro para classes, interfaces e métodos (`Caixa<T>`, `List<Cliente>`). Vantagens: o compilador checa os tipos (erro aparece na compilação, não em execução), não precisa de cast ao tirar da coleção e o mesmo código serve para qualquer tipo.
</details>

**16. Por que `ArrayList<int>` não compila?**
<details><summary>Resposta</summary>

Generics só aceitam tipos de referência (objetos). Usa-se a classe wrapper `Integer`; o autoboxing converte `int ↔ Integer` sozinho.
</details>

**17. Para que serve `<T extends Comparable<T>>`?**
<details><summary>Resposta</summary>

Limita o `T` a tipos que implementam `Comparable`, o que permite chamar `compareTo()` dentro do método. Só com `<T>`, o compilador trata `T` como `Object`, que não tem `compareTo()`.
</details>

**18. Por que um método `static` genérico declara o próprio `<T>`?**
<details><summary>Resposta</summary>

Porque o `T` da classe pertence a cada objeto, e um método `static` não depende de objeto. Ele declara um `T` só dele: `public static <T> void trocar(T[] v, int i, int j)`.
</details>

**19. Quais as diferenças entre array e `ArrayList`?**
<details><summary>Resposta</summary>

Array tem tamanho fixo, aceita primitivos e usa `v[i]` e `v.length`. `ArrayList` cresce sozinha, só aceita objetos (wrappers) e usa `get(i)`, `set(i, x)` e `size()`. A `ArrayList` precisa de `import java.util.ArrayList;`.
</details>

**20. Numa `ArrayList<Integer>` com `[10, 20, 30, 1]`, o que `remove(1)` remove?**
<details><summary>Resposta</summary>

A **posição** 1 (o `20`), porque `1` é `int` e casa com `remove(int index)`. Resultado: `[10, 30, 1]`. Para remover o **valor** 1: `remove(Integer.valueOf(1))`.
</details>

**21. O que acontece ao remover itens de uma lista dentro de um for-each?**
<details><summary>Resposta</summary>

`ConcurrentModificationException`. A lista mudou enquanto era percorrida. Use `lista.removeIf(...)` ou um for clássico de trás para frente.
</details>

### Exceções

**22. Qual a diferença entre exceção checked e unchecked?**
<details><summary>Resposta</summary>

Checked herda de `Exception` (sem passar por `RuntimeException`) e o compilador obriga a tratar com `try/catch` ou declarar com `throws` (ex.: `IOException`, `InterruptedException`, `PilhaCheiaException`). Unchecked herda de `RuntimeException` e o tratamento é opcional (ex.: `IllegalArgumentException`, `NullPointerException`).
</details>

**23. Qual a diferença entre `throw` e `throws`?**
<details><summary>Resposta</summary>

`throw` lança uma exceção agora, dentro do método, e vem seguido de um objeto: `throw new IllegalStateException("Caixa cheia");`. `throws` fica na assinatura e avisa que o método pode lançar aquele tipo: `public Object retira() throws PilhaVaziaException`.
</details>

**24. O `finally` executa mesmo com `return` dentro do `try`?**
<details><summary>Resposta</summary>

Sim. O `finally` roda antes de o método realmente retornar, com ou sem exceção.
</details>

**25. `IllegalArgumentException` ou `IllegalStateException`: quando usar cada uma?**
<details><summary>Resposta</summary>

`IllegalArgumentException` quando o **argumento** é inválido em qualquer situação (null, negativo, posição inexistente). `IllegalStateException` quando o argumento é válido, mas o **estado** do objeto não permite a operação agora (cheia, vazia).
</details>

**26. Como criar uma exceção própria checked? E unchecked?**
<details><summary>Resposta</summary>

Checked: `class MinhaException extends Exception`. Unchecked: `class MinhaException extends RuntimeException`. Nos dois casos, os construtores repassam a mensagem com `super(mensagem)`.
</details>

**27. Por que `catch (Exception e)` antes de `catch (IllegalArgumentException e)` não compila?**
<details><summary>Resposta</summary>

O primeiro `catch` já pega tudo que é `Exception`, inclusive `IllegalArgumentException`, então o segundo nunca seria alcançado. Erro: `exception IllegalArgumentException has already been caught`. Ordem certa: do mais específico para o mais genérico.
</details>

### Threads

**28. O que é uma thread e por que usar?**
<details><summary>Resposta</summary>

É uma linha de execução dentro de um processo; as threads de um processo compartilham a memória. Serve para fazer várias tarefas ao mesmo tempo: atender várias requisições, rodar o loop de um jogo sem travar a tela, fazer downloads em paralelo.
</details>

**29. `extends Thread` ou `implements Runnable`?**
<details><summary>Resposta</summary>

Os dois funcionam, mas `Runnable` é o preferido: a classe continua livre para herdar de outra (Java não tem herança múltipla) e a tarefa fica separada de quem a executa. Ex.: `a extends Canvas implements Runnable` no [a.java](../../a.java).
</details>

**30. Qual a diferença entre `start()` e `run()`?**
<details><summary>Resposta</summary>

`start()` cria uma thread nova, e é ela que executa o `run()`. Chamar `run()` direto é uma chamada comum de método: roda na thread atual (ex.: `main`), sem concorrência. Chamar `start()` duas vezes lança `IllegalThreadStateException`.
</details>

**31. Por que `Thread.sleep()` dentro do `run()` exige `try/catch`?**
<details><summary>Resposta</summary>

`sleep()` lança `InterruptedException`, que é checked. O `run()` do `Runnable` não declara exceções, e quem sobrescreve não pode acrescentar exceção checked com `throws`. Sobra tratar com `try/catch` ali dentro.
</details>

**32. Para que serve `join()`?**
<details><summary>Resposta</summary>

Faz a thread atual esperar a outra terminar. É o que garante a ordem: `t.start(); t.join(); System.out.println("depois");` só imprime "depois" quando `t` acabou.
</details>

**33. O que é condição de corrida e como evitar?**
<details><summary>Resposta</summary>

Quando duas threads mexem no mesmo dado ao mesmo tempo e o resultado depende de quem chega primeiro. Ex.: `valor++` em duas threads perde somas (113063 em vez de 200000). Evita-se com `synchronized`, que deixa só uma thread por vez entrar no método.
</details>

### Spring Boot

**34. O que é o Spring Boot e o que muda em relação ao Spring?**
<details><summary>Resposta</summary>

É o Spring com configuração automática, servidor Tomcat embutido e starters de dependências. Em vez de configurar tudo e implantar num servidor, você roda o `main` e a aplicação sobe em `localhost:8080`.
</details>

**35. O que faz o `@SpringBootApplication`?**
<details><summary>Resposta</summary>

Marca a classe principal e junta `@Configuration`, `@EnableAutoConfiguration` e `@ComponentScan`. O component scan procura controllers e services no mesmo pacote da classe principal e nos subpacotes.
</details>

**36. O que fazem `@RestController`, `@GetMapping`, `@PathVariable` e `@RequestBody`?**
<details><summary>Resposta</summary>

`@RestController`: a classe responde requisições e o retorno vai direto como texto ou JSON. `@GetMapping("/x")`: liga o método ao `GET /x`. `@PathVariable`: pega um pedaço da URL (`/produtos/{id}`). `@RequestBody`: converte o JSON do corpo da requisição num objeto Java.
</details>

**37. O que é a Whitelabel Error Page?**
<details><summary>Resposta</summary>

A página de erro padrão do Spring Boot. Ao rodar o projeto sem nenhuma rota e abrir `localhost:8080`, ela aparece com status 404: não existe rota para `/`. O projeto está funcionando.
</details>

**38. Por que o `Produto` precisa de getters e de construtor sem parâmetros numa API Spring?**
<details><summary>Resposta</summary>

O Jackson monta o JSON de resposta chamando os getters (atributo `private` sem getter não aparece). Para ler o JSON de um `@RequestBody`, ele faz `new Produto()` e chama os setters.
</details>

**39. O que é injeção de dependência?**
<details><summary>Resposta</summary>

Em vez de a classe criar o que precisa (`new ProdutoService()`), ela recebe pronto, normalmente pelo construtor. O Spring cria os objetos e chama `new ProdutoController(service)` passando o service que ele mesmo criou.
</details>

---

<h2 align="left" id="12-imprime">🖨️ 12. O que imprime? Compila?</h2>

> Saídas conferidas rodando o código.

**P1.**

```java
static String teste()
{
    try
    {
        return "try";
    }
    finally
    {
        System.out.println("finally");
    }
}

// main
System.out.println(teste());
```

<details><summary>Resposta</summary>

```
finally
try
```

O `finally` roda antes de o método realmente devolver `"try"`, e só depois o `println` do main imprime o valor retornado.
</details>

**P2.**

```java
try
{
    System.out.println("1");
    Integer.parseInt("dez");
    System.out.println("2");
}
catch (NumberFormatException e)
{
    System.out.println("3");
}
catch (IllegalArgumentException e)
{
    System.out.println("4");
}
System.out.println("5");
```

<details><summary>Resposta</summary>

```
1
3
5
```

`parseInt("dez")` lança `NumberFormatException`, então o `2` é pulado. Entra só no **primeiro** catch compatível (o `3`); o `4` não roda, mesmo `NumberFormatException` sendo filha de `IllegalArgumentException`. Depois o programa segue (`5`). Compila porque a ordem é da filha para a mãe.
</details>

**P3.**

```java
try
{
    String s = null;
    System.out.println(s.length());
}
catch (IllegalArgumentException e)
{
    System.out.println("argumento");
}
finally
{
    System.out.println("finally");
}
System.out.println("fim");
```

<details><summary>Resposta</summary>

```
finally
Exception in thread "main" java.lang.NullPointerException: ...
```

O `NullPointerException` não é compatível com o `catch (IllegalArgumentException e)`. O `finally` roda, a exceção continua subindo, o programa termina e `fim` **não** é impresso.
</details>

**P4.**

```java
ArrayList<Integer> nums = new ArrayList<>();
nums.add(10);
nums.add(20);
nums.add(30);
nums.add(1);
nums.remove(1);
System.out.println(nums);
nums.remove(Integer.valueOf(1));
System.out.println(nums);
```

<details><summary>Resposta</summary>

```
[10, 30, 1]
[10, 30]
```

`remove(1)` com `int` remove a **posição** 1. `remove(Integer.valueOf(1))` remove o **valor** 1.
</details>

**P5.**

```java
for (int i = 0; i < 5; i++)
{
    if (i == 1)
    {
        continue;
    }
    if (i == 4)
    {
        break;
    }
    System.out.print(i + " ");
}
```

<details><summary>Resposta</summary>

`0 2 3`: o `continue` pula o 1 e o `break` encerra o laço no 4, antes de imprimir.
</details>

**P6.**

```java
Thread t = new Thread(() -> System.out.println("rodando em: " + Thread.currentThread().getName()));
t.run();
t.start();
```

<details><summary>Resposta</summary>

```
rodando em: main
rodando em: Thread-0
```

`run()` direto executa na própria `main`. Só o `start()` cria a thread nova (nome padrão `Thread-0` para a primeira thread criada sem nome).
</details>

**P7.**

```java
double media = 8.5;
if (media >= 5)
{
    System.out.println("Final");
}
else if (media >= 7)
{
    System.out.println("Aprovado");
}
else
{
    System.out.println("Reprovado");
}
```

<details><summary>Resposta</summary>

`Final`. O primeiro `if` já é verdadeiro, então o `else if (media >= 7)` nunca é testado. Ordem certa: do mais restrito (`>= 7`) para o mais amplo.
</details>

**P8.**

```java
class Pessoa
{
    private String nome;

    public void setNome(String nome)
    {
        nome = nome;
    }

    public String getNome()
    {
        return nome;
    }
}

// main
Pessoa p = new Pessoa();
p.setNome("Ana");
System.out.println(p.getNome());
```

<details><summary>Resposta</summary>

`null`. Sem `this`, o `nome = nome` atribui o parâmetro a ele mesmo; o atributo nunca é preenchido.
</details>

**P9.**

```java
Par<String, Integer> p = new Par<>("idade", 20);
int x = p.getValor() + 1;
System.out.println(p.getChave() + " = " + x);
```

<details><summary>Resposta</summary>

`idade = 21`. `getValor()` devolve `Integer`, que é convertido para `int` sozinho (unboxing) na soma.
</details>

**P10.**

```java
System.out.println("Soma: " + 2 + 3);
System.out.println(2 + 3 + " soma");
```

<details><summary>Resposta</summary>

```
Soma: 23
5 soma
```

A expressão é avaliada da esquerda para a direita. Na primeira, `"Soma: " + 2` já vira String, e o `3` é concatenado. Na segunda, `2 + 3` é soma de inteiros (5) antes de encontrar a String.
</details>

**P11.** Com os construtores `Ponto(int, int)`, `Ponto(double, double)` e `Ponto(String)`:

```java
new Ponto('a', 'b');
```

<details><summary>Resposta</summary>

Chama `Ponto(int, int)`. Não existe `Ponto(char, char)`, e `char` é promovido para `int` antes de `double` (o alargamento mais próximo vence).
</details>

**P12.**

```java
System.out.println(10.0 / 0);
System.out.println(10 / 0);
```

<details><summary>Resposta</summary>

A primeira linha imprime `Infinity` (divisão de `double` por zero não lança exceção). A segunda lança `ArithmeticException: / by zero` (divisão de inteiros).
</details>

### Compila?

```java
// C1
ArrayList<int> numeros = new ArrayList<>();

// C2 (com import java.util.ArrayList e java.util.List)
List<String> nomes = new ArrayList<>();

// C3
try { Integer.parseInt("x"); }
catch (Exception e) { }
catch (IllegalArgumentException e) { }

// C4
try { Integer.parseInt("x"); }
catch (NumberFormatException | IllegalArgumentException e) { }

// C5
class A implements Runnable
{
    public void run() { Thread.sleep(100); }
}

// C6
class A<T> { static T valor; }

// C7
class A
{
    A(int a) { }
    A(int b) { }
}

// C8
ArrayList<Object> l = new ArrayList<String>();

// C9 (sem import nenhum no arquivo)
throw new IllegalArgumentException("x");

// C10 (PilhaCheiaException extends Exception)
public void acrescenta(Object o)
{
    throw new PilhaCheiaException();
}

// C11 (dentro da classe Produto)
public void Produto() { }
```

<details><summary>Respostas</summary>

| | Compila? | Motivo |
|---|---|---|
| C1 | ❌ | `unexpected type`: primitivo em generics; use `Integer` |
| C2 | ✅ | variável do tipo da interface, objeto da implementação |
| C3 | ❌ | `exception IllegalArgumentException has already been caught` |
| C4 | ❌ | `Alternatives in a multi-catch statement cannot be related by subclassing` |
| C5 | ❌ | `unreported exception InterruptedException; must be caught or declared to be thrown` |
| C6 | ❌ | `non-static type variable T cannot be referenced from a static context` |
| C7 | ❌ | `constructor A(int) is already defined in class A` |
| C8 | ❌ | `incompatible types`: `ArrayList<String>` não é `ArrayList<Object>` |
| C9 | ✅ | `IllegalArgumentException` é de `java.lang` |
| C10 | ❌ | exceção checked sem `throws PilhaCheiaException` na assinatura |
| C11 | ✅ | compila, mas é um **método** chamado `Produto`, não um construtor |

</details>

---

<h2 align="left" id="13-simulado">📝 13. Simulado no estilo da AV2</h2>

> Mesmo formato do [Exercicio10](../Exercicio10.java): (a) escrever o código, (b) dizer o que imprime, (c) explicar em poucas linhas. Resolva no papel antes de abrir.

### Questão 1 · Fila genérica com limite

Considere a interface:

```java
public interface Fila<T>
{
    void entrar(T item);
    T sair();
    int tamanho();
}
```

**a) (6,0 pts)** Escreva a classe `FilaLimitada<T>`, que implementa `Fila<T>`:

- O construtor recebe `int capacidade`. Se `capacidade <= 0`, lance `IllegalArgumentException` com a mensagem `"Capacidade inválida"`.
- Guarde os itens num `ArrayList<T>`.
- `entrar(T item)`: se `item` for `null`, lance `IllegalArgumentException("Item nulo")`; se a fila estiver cheia, lance `IllegalStateException("Fila cheia")`; senão, adicione.
- `sair()` remove e retorna o **primeiro** item que entrou. Se a fila estiver vazia, lance `IllegalStateException("Fila vazia")`.
- `tamanho()` retorna a quantidade de itens.

**b) (2,5 pts)** O que este código imprime?

```java
public static void main(String[] args)
{
    Fila<Integer> f = new FilaLimitada<>(3);
    try
    {
        f.entrar(10);
        f.entrar(20);
        System.out.println(f.sair());
        f.entrar(30);
        f.entrar(40);
        System.out.println("tamanho: " + f.tamanho());
        f.entrar(50);
        System.out.println("não chega aqui");
    }
    catch (IllegalStateException e)
    {
        System.out.println("Erro: " + e.getMessage());
    }
    finally
    {
        System.out.println("finally");
    }
    System.out.println(f.sair() + f.sair());
}
```

**c) (1,5 pt)** Por que o `sair()` usa `itens.remove(0)`, enquanto o `retirar()` da `CaixaLimitada` do Exercicio10 usa `itens.remove(itens.size() - 1)`?

<details><summary>Resolução</summary>

**a)**

```java
import java.util.ArrayList;

class FilaLimitada<T> implements Fila<T>
{
    private ArrayList<T> itens;
    private int capacidade;

    public FilaLimitada(int capacidade)
    {
        if (capacidade <= 0)
        {
            throw new IllegalArgumentException("Capacidade inválida");
        }
        this.capacidade = capacidade;
        this.itens = new ArrayList<>();
    }

    @Override
    public void entrar(T item)
    {
        if (item == null)
        {
            throw new IllegalArgumentException("Item nulo");
        }
        if (itens.size() == capacidade)
        {
            throw new IllegalStateException("Fila cheia");
        }
        itens.add(item);
    }

    @Override
    public T sair()
    {
        if (itens.isEmpty())
        {
            throw new IllegalStateException("Fila vazia");
        }
        return itens.remove(0);
    }

    @Override
    public int tamanho()
    {
        return itens.size();
    }
}
```

**b)**

```
10
tamanho: 3
Erro: Fila cheia
finally
50
```

Passo a passo:

- `entrar(10)`, `entrar(20)` → `[10, 20]`
- `sair()` → imprime `10`; fila `[20]`
- `entrar(30)`, `entrar(40)` → `[20, 30, 40]` (cheia); imprime `tamanho: 3`
- `entrar(50)` → `IllegalStateException`; `"não chega aqui"` é pulado; o catch imprime `Erro: Fila cheia`
- o `finally` imprime `finally`
- `f.sair() + f.sair()` → `20 + 30`. São dois `Integer`, então é **soma**, não concatenação: imprime `50` (e não `2030`).

**c)** A fila é FIFO: o primeiro que entra é o primeiro que sai, e ele está na posição 0. A caixa do Exercicio10 é LIFO (pilha): sai o último que entrou, que está no fim da lista.
</details>

### Questão 2 · Threads e exceções

```java
class Contagem implements Runnable
{
    private String nome;
    private int limite;

    public Contagem(String nome, int limite)
    {
        if (limite <= 0)
        {
            throw new IllegalArgumentException("Limite inválido: " + limite);
        }
        this.nome = nome;
        this.limite = limite;
    }

    @Override
    public void run()
    {
        for (int i = 1; i <= limite; i++)
        {
            System.out.println(nome + ": " + i + " (" + Thread.currentThread().getName() + ")");
        }
    }
}

public class Questao2
{
    public static void main(String[] args) throws InterruptedException
    {
        Thread t1 = new Thread(new Contagem("A", 2));
        t1.run();
        System.out.println("---");
        Thread t2 = new Thread(new Contagem("B", 2));
        t2.start();
        t2.join();
        System.out.println("fim");
        try
        {
            new Thread(new Contagem("C", 0)).start();
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
```

**a)** O que é impresso?
**b)** Em qual thread rodaram as linhas do `A`? E as do `B`? Por quê?
**c)** Por que o `main` precisa de `throws InterruptedException`?
**d)** O `catch` do final pega a exceção do `Contagem("C", 0)`? Ele pegaria uma exceção lançada **dentro do `run()`** de uma thread iniciada com `start()`?

<details><summary>Resolução</summary>

**a)**

```
A: 1 (main)
A: 2 (main)
---
B: 1 (Thread-1)
B: 2 (Thread-1)
fim
Erro: Limite inválido: 0
```

**b)** `A` rodou na `main`, porque `t1.run()` é uma chamada comum de método e não cria thread. `B` rodou numa thread nova, criada pelo `start()`. Ela se chama `Thread-1` (e não `Thread-0`) porque o número é dado no `new Thread(...)`: o `t1` pegou o `Thread-0`, mesmo nunca tendo sido iniciado.

**c)** Por causa do `t2.join()`, que lança `InterruptedException` (checked). O `main` escolheu repassar em vez de usar `try/catch`.

**d)** Pega, porque a exceção acontece no **construtor** `new Contagem("C", 0)`, ainda na thread `main`, antes de existir qualquer thread nova. Uma exceção lançada **dentro do `run()`** de outra thread não seria pega por esse `catch`: ela acontece em outra thread, com a sua própria pilha de chamadas.
</details>

### Questão 3 · Aluno (1ª unidade + ArrayList + exceções)

**a)** Escreva a classe `Aluno`:

- Atributos privados: `matricula` (`String`), `nome` (`String`) e `notas` (`ArrayList<Double>`).
- Construtor `Aluno(String matricula, String nome)` e construtor `Aluno(String matricula, String nome, double notaInicial)`, que deve reaproveitar o primeiro.
- `setMatricula`: lance `IllegalArgumentException("Matrícula inválida: " + matricula)` se for `null` ou não tiver exatamente 7 caracteres.
- `setNome`: lance `IllegalArgumentException("Nome inválido")` se for `null` ou só espaços.
- `adicionarNota(double nota)`: lance `IllegalArgumentException("Nota inválida: " + nota)` se estiver fora de 0 a 10.
- `media()`: se não houver notas, lance `IllegalStateException("Aluno sem notas")`.
- `situacao()`: `"Aprovado"` se média ≥ 7, `"Final"` se ≥ 5, senão `"Reprovado"`.
- `getNotas()` não pode permitir que alterem a lista interna.

**b)** O que imprime?

```java
Aluno a = new Aluno("2025001", "Lucas", 8.0);
a.adicionarNota(6.0);
System.out.println(a.media() + " " + a.situacao());
try
{
    a.adicionarNota(11);
}
catch (IllegalArgumentException e)
{
    System.out.println("Erro: " + e.getMessage());
}
Aluno b = new Aluno("2025002", "Maria");
try
{
    System.out.println(b.situacao());
}
catch (IllegalStateException e)
{
    System.out.println("Erro: " + e.getMessage());
}
a.getNotas().add(0.0);
System.out.println(a.getNotas().size());
try
{
    new Aluno("123", "Zé");
}
catch (IllegalArgumentException e)
{
    System.out.println("Erro: " + e.getMessage());
}
```

<details><summary>Resolução</summary>

**a)**

```java
import java.util.ArrayList;

class Aluno
{
    private String matricula;
    private String nome;
    private ArrayList<Double> notas;

    public Aluno(String matricula, String nome)
    {
        setMatricula(matricula);
        setNome(nome);
        this.notas = new ArrayList<>();
    }

    public Aluno(String matricula, String nome, double notaInicial)
    {
        this(matricula, nome);
        adicionarNota(notaInicial);
    }

    public String getMatricula()
    {
        return matricula;
    }

    public void setMatricula(String matricula)
    {
        if (matricula == null || matricula.length() != 7)
        {
            throw new IllegalArgumentException("Matrícula inválida: " + matricula);
        }
        this.matricula = matricula;
    }

    public String getNome()
    {
        return nome;
    }

    public void setNome(String nome)
    {
        if (nome == null || nome.isBlank())
        {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome;
    }

    public ArrayList<Double> getNotas()
    {
        return new ArrayList<>(notas);   // cópia
    }

    public void adicionarNota(double nota)
    {
        if (nota < 0 || nota > 10)
        {
            throw new IllegalArgumentException("Nota inválida: " + nota);
        }
        notas.add(nota);
    }

    public double media()
    {
        if (notas.isEmpty())
        {
            throw new IllegalStateException("Aluno sem notas");
        }
        double soma = 0;
        for (double n : notas)
        {
            soma += n;
        }
        return soma / notas.size();
    }

    public String situacao()
    {
        double m = media();
        if (m >= 7)
        {
            return "Aprovado";
        }
        else if (m >= 5)
        {
            return "Final";
        }
        else
        {
            return "Reprovado";
        }
    }
}
```

**b)**

```
7.0 Aprovado
Erro: Nota inválida: 11.0
Erro: Aluno sem notas
2
Erro: Matrícula inválida: 123
```

- `(8.0 + 6.0) / 2 = 7.0` → `Aprovado` (`>= 7`).
- `adicionarNota(11)`: o `int` 11 é promovido para `double`, por isso a mensagem mostra `11.0`.
- `b` não tem notas: `situacao()` chama `media()`, que lança `IllegalStateException` (é o **estado** do aluno, não um argumento).
- `getNotas()` devolve uma cópia; o `add(0.0)` mexeu na cópia, e a lista real continua com 2 notas.
- `"123"` não tem 7 caracteres: o construtor chama `setMatricula`, que barra.
</details>

---

<h2 align="left" id="14-checklist">✅ 14. Checklist da véspera</h2>

### Ao escrever uma classe na prova

- [ ] Atributos `private`, com getters e setters (só os que fazem sentido)
- [ ] Construtor chamando os setters (validação num lugar só)
- [ ] Sobrecarga de construtor com `this(...)` na **primeira linha**
- [ ] Teste de `null` **antes** de chamar método no objeto
- [ ] Mensagens das exceções **exatamente** como no enunciado
- [ ] `ArrayList` criada no construtor (`new ArrayList<>()`), senão `NullPointerException`
- [ ] Argumento ruim → `IllegalArgumentException`; estado ruim → `IllegalStateException`
- [ ] Exceção checked → `throws` na assinatura de quem lança
- [ ] `@Override` nos métodos da interface implementada
- [ ] `import java.util.ArrayList;` no topo (as exceções de `java.lang` não precisam)
- [ ] Só uma `public class` por arquivo

### Ao responder "o que imprime?"

- [ ] Exceção no `try` → o resto do `try` é pulado
- [ ] Só o **primeiro** `catch` compatível executa
- [ ] O `finally` roda sempre (até com `return`)
- [ ] Depois do `try/catch`, o programa continua
- [ ] Exceção não tratada → `finally` roda e o programa para
- [ ] `run()` direto roda na `main`; só o `start()` cria thread
- [ ] Sem `join()`, a ordem entre threads pode variar
- [ ] `Integer + Integer` soma; `String + número` concatena
- [ ] `remove(int)` é posição; `remove(Integer)` é valor

### Mapa das pegadinhas

| Pegadinha | Seção |
|---|---|
| Duas `public class` num arquivo | [1](#1-import) |
| `IllegalArgumentException` não precisa de import | [1](#1-import) |
| Setter sem `this` | [2](#2-getset) |
| Construtor vazio pulando validação | [2](#2-getset) |
| Construtor padrão some ao criar outro | [3](#3-sobrecarga) |
| `char` escolhe o construtor de `int` | [3](#3-sobrecarga) |
| Ordem do `if / else if` | [4](#4-if) |
| `null` primeiro no `\|\|` | [4](#4-if) |
| `if` sem chaves | [4](#4-if) |
| `<=` no for | [5](#5-for) |
| `length` × `length()` × `size()` | [5](#5-for) |
| `ArrayList<int>` | [6](#6-generics) |
| `ArrayList<String>` não é `ArrayList<Object>` | [6](#6-generics) |
| `remove(1)` numa lista de `Integer` | [7](#7-arraylist) |
| Remover dentro do for-each | [7](#7-arraylist) |
| Ordem dos `catch` | [8](#8-excecoes) |
| `finally` com `return` | [8](#8-excecoes) |
| `10.0 / 0` dá `Infinity` | [8](#8-excecoes) |
| `start()` × `run()` | [9](#9-threads) |
| `sleep()` no `run()` precisa de `try/catch` | [9](#9-threads) |
| Condição de corrida | [9](#9-threads) |
| Controller fora do pacote da classe principal | [10](#10-spring) |
| Whitelabel Error Page = 404 | [10](#10-spring) |
