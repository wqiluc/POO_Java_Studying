package AV2;
/* ================================================================
 *  POO - Generics, IllegalArgumentException e validação
 *  (exercício extra de revisão para a AV2)
 * ================================================================
 *
 * ----------------------------------------------------------------
 *  Exercício 9 - Estante genérica com validação
 * ----------------------------------------------------------------
 *  Parte 1 - Livro (validação)
 *  Crie a classe Livro com os atributos titulo (String), ano (int)
 *  e preco (double). Use encapsulamento: o construtor deve chamar
 *  os setters, e cada setter valida o valor e lança uma
 *  IllegalArgumentException com uma mensagem clara quando:
 *    - titulo for null, vazio ou só com espaços;
 *    - ano for menor que 1450 ou maior que o ano atual;
 *    - preco for menor ou igual a zero.
 *  Livro deve implementar Comparable<Livro> (comparando pelo
 *  preço) e ter um toString().
 *
 *  Parte 2 - Classe genérica Estante<T>
 *  Crie a classe Estante<T>, que guarda até N objetos de qualquer
 *  tipo:
 *    - atributos privados: ArrayList<T> itens e int capacidade;
 *    - Estante(int capacidade): lança IllegalArgumentException se
 *      a capacidade for <= 0;
 *    - void adicionar(T item): lança IllegalArgumentException se o
 *      item for null e IllegalStateException se a estante estiver
 *      cheia;
 *    - T obter(int posicao) e T remover(int posicao): lançam
 *      IllegalArgumentException se a posição não existir;
 *    - int tamanho(), boolean estaCheia() e void listar().
 *
 *  Parte 3 - Método genérico com tipo limitado
 *  Na Estante, crie o método:
 *      public static <T extends Comparable<T>> T maior(Estante<T> estante)
 *  que devolve o maior elemento da estante. Ele lança
 *  IllegalArgumentException se a estante for null ou estiver vazia.
 *
 *  Parte 4 - main
 *    - Crie uma Estante<Livro> com capacidade 3 e adicione 3 livros.
 *    - Tente adicionar um 4º livro (a estante está cheia).
 *    - Remova um livro e adicione o 4º de novo (agora cabe).
 *    - Tente criar livros inválidos (título vazio, ano 3000, preço
 *      negativo) e imprima a mensagem de cada erro.
 *    - Tente obter a posição 10 e adicionar null.
 *    - Mostre o livro mais caro com maior().
 *    - Crie uma Estante<Integer> e use o mesmo maior() nela.
 *    - Tente criar uma Estante com capacidade 0 e chamar maior()
 *      numa estante vazia.
 *
 *  Perguntas (respostas no fim do arquivo):
 *  1) Qual a diferença entre IllegalArgumentException e
 *     IllegalStateException? Por que a estante cheia usa a segunda?
 *  2) Essas exceções são checked ou unchecked? O que isso muda em
 *     relação à PilhaCheiaException do exercício 2?
 *  3) Por que o construtor de Livro chama os setters em vez de
 *     atribuir direto nos atributos?
 *  4) Por que o maior() precisa de <T extends Comparable<T>>?
 *     Dá para chamar maior() numa Estante<Object>?
 *  5) Por que usar catch (IllegalArgumentException e) e não
 *     catch (Exception e) { } vazio?
 *
 *  Para rodar, a partir da raiz do repositório:
 *      java AV2/Exercicio9.java
 * ================================================================
 */

import java.time.Year;
import java.util.ArrayList;


// ======================= RESOLUÇÃO =======================

// ---------- Parte 1 ----------

class Livro implements Comparable<Livro>
{
    private String titulo;
    private int ano;
    private double preco;

    public Livro(String titulo, int ano, double preco)
    {
        setTitulo(titulo);
        setAno(ano);
        setPreco(preco);
    }

    public void setTitulo(String titulo)
    {
        if ((titulo == null) || (titulo.trim().isEmpty()))
            throw new IllegalArgumentException("Título inválido: \"" + titulo + "\"");
        this.titulo = titulo;
    }

    public void setAno(int ano)
    {
        int anoAtual = Year.now().getValue();
        if ((ano < 1450) || (ano > anoAtual))
            throw new IllegalArgumentException("Ano inválido: " + ano + " (deve ficar entre 1450 e " + anoAtual + ")");
        this.ano = ano;
    }

    public void setPreco(double preco)
    {
        if (preco <= 0)
            throw new IllegalArgumentException("Preço inválido: " + preco + " (deve ser maior que zero)");
        this.preco = preco;
    }

    public String getTitulo()
    {
        return titulo;
    }

    public int getAno()
    {
        return ano;
    }

    public double getPreco()
    {
        return preco;
    }

    // Comparable<Livro>: diz como comparar dois livros (aqui, pelo preço).
    // Retorna negativo se este for menor, 0 se igual, positivo se maior.
    @Override
    public int compareTo(Livro outro)
    {
        return Double.compare(this.preco, outro.preco);
    }

    @Override
    public String toString()
    {
        return titulo + " (" + ano + ") - R$" + preco;
    }
}

// ---------- Partes 2 e 3 ----------

class Estante<T>
{
    private ArrayList<T> itens;
    private int capacidade;

    public Estante(int capacidade)
    {
        if (capacidade <= 0)
            throw new IllegalArgumentException("Capacidade inválida: " + capacidade);
        this.capacidade = capacidade;
        this.itens = new ArrayList<>(); 
    }

    public void adicionar(T item)
    {
        // O argumento está errado -> IllegalArgumentException
        if (item == null)
            throw new IllegalArgumentException("Não é possível adicionar null na estante.");
        // O argumento está certo, mas a estante não aceita agora -> IllegalStateException
        if (estaCheia())
            throw new IllegalStateException("Estante cheia (capacidade " + capacidade + ").");
        itens.add(item);
    }

    public T obter(int posicao)
    {
        validarPosicao(posicao);
        return itens.get(posicao);
    }

    public T remover(int posicao)
    {
        validarPosicao(posicao);
        return itens.remove(posicao);
    }

    // A validação fica num método só, e obter() e remover() reaproveitam.
    private void validarPosicao(int posicao)
    {
        if ((posicao < 0) || (posicao >= itens.size()))
            throw new IllegalArgumentException("Posição inválida: " + posicao
                    + " (a estante tem " + itens.size() + " itens)");
    }

    public int tamanho()
    {
        return itens.size();
    }

    public boolean estaCheia()
    {
        return itens.size() == capacidade;
    }

    public void listar()
    {
        for (int i = 0; i < itens.size(); i++)
            System.out.println("  [" + i + "] " + itens.get(i));
    }

    // Parte 3. O <T> deste método é um T novo, só do método: um método
    // static não enxerga o T da classe (ele não depende de um objeto).
    public static <T extends Comparable<T>> T maior(Estante<T> estante)
    {
        if ((estante == null) || (estante.tamanho() == 0))
            throw new IllegalArgumentException("Não dá para achar o maior de uma estante nula ou vazia.");

        T maior = estante.obter(0);
        for (int i = 1; i < estante.tamanho(); i++)
        {
            T atual = estante.obter(i);
            if (atual.compareTo(maior) > 0)
                maior = atual;
        }
        return maior;
    }
}

// ---------- Parte 4 ----------

public class Exercicio9
{
    public static void main(String[] args)
    {
        System.out.println("=== Estante de livros ===");
        Estante<Livro> livros = new Estante<>(3);
        livros.adicionar(new Livro("Dom Casmurro", 1899, 39.90));
        livros.adicionar(new Livro("O Cortiço", 1890, 29.50));
        livros.adicionar(new Livro("Clean Code", 2008, 120.00));
        livros.listar();

        System.out.println("\n=== Estante cheia ===");
        Livro novo = new Livro("Java: Como Programar", 2016, 250.00);
        try
        {
            livros.adicionar(novo);
        }
        catch (IllegalStateException e)
        {
            System.out.println("Erro: " + e.getMessage());
        }

        Livro removido = livros.remover(1); // devolve Livro, sem cast
        System.out.println("Removido: " + removido.getTitulo());
        livros.adicionar(novo); // agora cabe
        livros.listar();

        System.out.println("\n=== Livros inválidos ===");
        tentarCriarLivro("", 2000, 50.0);
        tentarCriarLivro("Livro do Futuro", 3000, 50.0);
        tentarCriarLivro("Grátis", 2020, -10.0);
        tentarCriarLivro("Memórias Póstumas de Brás Cubas", 1881, 35.0); // válido

        System.out.println("\n=== Posição inválida e null ===");
        try
        {
            livros.obter(10);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro: " + e.getMessage());
        }
        try
        {
            livros.adicionar(null);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n=== Método genérico maior() ===");
        Livro maisCaro = Estante.maior(livros);
        System.out.println("Livro mais caro: " + maisCaro);

        Estante<Integer> numeros = new Estante<>(5);
        numeros.adicionar(7);   // autoboxing: int -> Integer
        numeros.adicionar(10);
        numeros.adicionar(4);
        System.out.println("Maior número: " + Estante.maior(numeros));

        System.out.println("\n=== Outras validações ===");
        try
        {
            new Estante<String>(0);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro: " + e.getMessage());
        }
        try
        {
            Estante.maior(new Estante<String>(2));
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // Cada tentativa tem o seu try/catch: um erro não impede as outras.
    private static void tentarCriarLivro(String titulo, int ano, double preco)
    {
        try
        {
            Livro livro = new Livro(titulo, ano, preco);
            System.out.println("Criado: " + livro);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

/* ================================================================
 *  SAÍDA ESPERADA (rodando em 2026)
 * ================================================================
 *
 *  === Estante de livros ===
 *    [0] Dom Casmurro (1899) - R$39.9
 *    [1] O Cortiço (1890) - R$29.5
 *    [2] Clean Code (2008) - R$120.0
 *
 *  === Estante cheia ===
 *  Erro: Estante cheia (capacidade 3).
 *  Removido: O Cortiço
 *    [0] Dom Casmurro (1899) - R$39.9
 *    [1] Clean Code (2008) - R$120.0
 *    [2] Java: Como Programar (2016) - R$250.0
 *
 *  === Livros inválidos ===
 *  Erro: Título inválido: ""
 *  Erro: Ano inválido: 3000 (deve ficar entre 1450 e 2026)
 *  Erro: Preço inválido: -10.0 (deve ser maior que zero)
 *  Criado: Memórias Póstumas de Brás Cubas (1881) - R$35.0
 *
 *  === Posição inválida e null ===
 *  Erro: Posição inválida: 10 (a estante tem 3 itens)
 *  Erro: Não é possível adicionar null na estante.
 *
 *  === Método genérico maior() ===
 *  Livro mais caro: Java: Como Programar (2016) - R$250.0
 *  Maior número: 10
 *
 *  === Outras validações ===
 *  Erro: Capacidade inválida: 0
 *  Erro: Não dá para achar o maior de uma estante nula ou vazia.
 */

/* ================================================================
 *  RESPOSTAS DAS PERGUNTAS
 * ================================================================
 *
 *  1) IllegalArgumentException: o valor passado para o método está
 *     errado (título vazio, preço negativo, posição que não existe).
 *     IllegalStateException: o valor está certo, mas o objeto não
 *     pode fazer aquilo agora, por causa do estado em que está. Na
 *     estante cheia, o livro passado é válido; o problema é a
 *     estante, que não tem espaço. Tanto que, depois de remover um
 *     livro, o mesmo livro entra sem erro.
 *
 *  2) As duas são unchecked: herdam de RuntimeException. O
 *     compilador não obriga a escrever "throws" no método nem a
 *     usar try/catch ao chamar. Por isso livros.adicionar(...)
 *     compila sem try/catch. Já a PilhaCheiaException do exercício
 *     2 herda de Exception, então é checked: o método precisa
 *     declarar "throws PilhaCheiaException" e quem chama é obrigado
 *     a tratar (try/catch) ou repassar (throws).
 *
 *  3) Para a validação ficar num lugar só. Se o construtor
 *     atribuísse direto (this.preco = preco), daria para criar um
 *     Livro com preço negativo, e a regra teria de ser escrita duas
 *     vezes (no construtor e no setter). Chamando os setters, é
 *     impossível existir um Livro inválido, seja na criação ou numa
 *     alteração depois.
 *
 *  4) O maior() chama atual.compareTo(maior). Com só <T>, o
 *     compilador sabe apenas que T é um Object, e Object não tem
 *     compareTo: erro de compilação ("cannot find symbol"). O
 *     "extends Comparable<T>" garante que todo T tem compareTo.
 *     Livro, Integer e String implementam Comparable, então
 *     funcionam. Uma Estante<Object> pode ser criada (a classe
 *     Estante<T> não tem limite), mas Estante.maior() nela não
 *     compila, porque Object não implementa Comparable.
 *
 *  5) Um catch específico trata só o erro esperado. Se aparecer
 *     outro erro (um bug, como NullPointerException), ele não é
 *     escondido e o programa mostra onde foi. Um catch (Exception e)
 *     vazio engole qualquer erro em silêncio: o programa segue
 *     errado e ninguém fica sabendo o motivo. No mínimo, imprima
 *     e.getMessage().
 * ================================================================
 */
