package AV2;
/* ================================================================
 *  POO - Exercícios de Exceções
 *  Fonte: pdf/POO - Exercícios exceções.pdf (Prof. Maurício Braga)
 * ================================================================
 *
 *  Todas as classes ficam neste arquivo. Cliente, Pilha e as
 *  exceções podem ficar sem "public". A classe do main, se for
 *  public, precisa se chamar Excecoes (o nome do arquivo).
 *
 *  Para rodar, a partir da raiz do repositório:
 *      java POO/Excecoes.java
 *
 *  A solução do professor está no fim do arquivo, em comentário.
 *
 * ----------------------------------------------------------------
 *  Exercício 1 - Cliente
 * ----------------------------------------------------------------
 *  Desenvolver uma classe Cliente, que possua os seguintes
 *  atributos: código, nome e cpf. A classe deverá usar
 *  encapsulamento, possuir um construtor e deverá lançar
 *  exceções do tipo IllegalArgumentException se os parâmetros
 *  não forem passados corretamente.
 *
 * ----------------------------------------------------------------
 *  Exercício 2 - PilhaCheiaException e PilhaVaziaException
 * ----------------------------------------------------------------
 *  No próximo exercício vamos implementar uma estrutura de
 *  dados para representar uma pilha.
 *
 *  Para dar suporte a essa nova estrutura de dados, crie as
 *  classes de exceção PilhaCheiaException e PilhaVaziaException.
 *
 * ----------------------------------------------------------------
 *  Exercício 3 - Pilha (cabeçalho e construtor)
 * ----------------------------------------------------------------
 *  Crie uma classe que represente uma pilha de objetos. A classe
 *  usará um vetor de objetos e deverá conter um construtor que
 *  receba o número de elementos que a pilha irá armazenar.
 *
 *  Defina agora:
 *    - O cabeçalho da classe pilha com suas variáveis;
 *    - O construtor da classe.
 *
 * ----------------------------------------------------------------
 *  Exercício 4 - acrescenta
 * ----------------------------------------------------------------
 *  Adicione a classe pilha criada no exemplo anterior o método:
 *
 *    public void acrescenta( Object o ) throws PilhaCheiaException.
 *
 * ----------------------------------------------------------------
 *  Exercício 5 - retira
 * ----------------------------------------------------------------
 *  Adicione a classe pilha criada no exemplo anterior o método:
 *
 *    public Object retira() throws PilhaVaziaException
 *
 * ----------------------------------------------------------------
 *  Exercício 6 - estaVazia
 * ----------------------------------------------------------------
 *  Adicione a classe pilha criada no exemplo anterior o método:
 *
 *    public boolean estaVazia()
 *
 * ----------------------------------------------------------------
 *  Exercício 7 - elementos
 * ----------------------------------------------------------------
 *  Adicione a classe pilha criada no exemplo anterior o método
 *  elementos, que irá retornar uma string com a lista de objetos
 *  presentes na pilha:
 *
 *    public String elementos();
 *
 * ----------------------------------------------------------------
 *  Exercício 8 - main
 * ----------------------------------------------------------------
 *  Monte uma classe com o método main e crie uma pilha com
 *  capacidade para 10 elementos. Em seguida:
 *    - Verifique se a pilha está vazia.
 *    - Insira 3 objetos na pilha.
 *    - Verifique se a pilha está vazia novamente.
 *    - Imprima o seu conteúdo.
 *    - Remova dois objetos e depois imprima novamente o conteúdo.
 * ================================================================
 */


// ======================= SUA RESOLUÇÃO =======================

































































/* ================================================================
 *  SOLUÇÃO DO PROFESSOR (copiada do PDF)
 *
 *  Duas diferenças em relação ao PDF:
 *    - Em retira(), o PDF escreve "índice = 0;" (com acento), que
 *      não compila. Aqui está "indice = 0;".
 *    - O PDF mostra só o método main. A classe Excecoes em volta
 *      dele foi adicionada aqui.
 *
 *  Para testar a solução, apague a linha logo abaixo deste
 *  cabeçalho e a última linha do arquivo (as que abrem e fecham o
 *  comentário). Apague também a sua resolução, para as classes
 *  não ficarem duplicadas.
 * ================================================================
 */

/*

// ---------- Exercício 1 ----------

class Cliente {
    private int codigo;
    private String nome;
    private String cpf;

    public Cliente(int codigo, String nome, String cpf) {
        setCodigo(codigo);
        setNome(nome);
        setCpf(cpf);
    }

    public void setCodigo(int codigo) {
        if (codigo <= 0)
            throw new IllegalArgumentException("Código inválido: " + codigo);
        this.codigo = codigo;
    }

    public void setNome(String nome) {
        if ((nome == null) || (nome.equals("")))
            throw new IllegalArgumentException("nome inválido: " + nome);
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        if ((cpf == null) || (cpf.equals("")))
            throw new IllegalArgumentException("CPF inválido: " + cpf);
        this.cpf = cpf;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }
}

// ---------- Exercício 2 ----------

class PilhaCheiaException extends Exception {
    public PilhaCheiaException() {
        super("Pilha cheia.");
    }

    public PilhaCheiaException(String mensagem) {
        super(mensagem);
    }
}

class PilhaVaziaException extends Exception {
    public PilhaVaziaException() {
        super("Pilha vazia.");
    }

    public PilhaVaziaException(String mensagem) {
        super(mensagem);
    }
}

// ---------- Exercícios 3 a 7 ----------

class Pilha {
    // Exercício 3
    private Object[] conteudo;
    private int indice;

    public Pilha(int tamanho) {
        if (tamanho <= 0)
            throw new IllegalArgumentException("Tamanho da pilha inválido: " + tamanho);
        conteudo = new Object[tamanho];
        indice = 0;
    }

    // Exercício 4
    public void acrescenta(Object o) throws PilhaCheiaException {
        if (indice < conteudo.length) {
            conteudo[indice] = o;
            indice++;
        }
        else {
            throw new PilhaCheiaException();
        }
    }

    // Exercício 5
    public Object retira() throws PilhaVaziaException {
        indice--;
        Object objeto = null;
        if (indice >= 0) {
            objeto = conteudo[indice];
            return objeto;
        }
        else {
            indice = 0;
            throw new PilhaVaziaException();
        }
    }

    // Exercício 6
    public boolean estaVazia() {
        if (indice == 0)
            return true;
        return false;
    }

    // Exercício 7
    public String elementos() {
        String s = "";
        for (int i = 0; i < indice; i++) {
            s = s + conteudo[i];
            if (i < (indice - 1))
                s = s + ", ";
        }
        return s;
    }
}

// ---------- Exercício 8 ----------

public class Excecoes {
    public static void main(String[] args) {
        Pilha p = new Pilha(10);
        System.out.println("Pilha está vazia? " + p.estaVazia());
        try {
            System.out.println("Inserindo os elementos: primeiro, segundo e terceiro");
            p.acrescenta("primeiro");
            p.acrescenta("segundo");
            p.acrescenta("terceiro");
            System.out.println("Conteúdo da pilha: ");
            System.out.println(p.elementos());
            System.out.println("Pilha está vazia? " + p.estaVazia());
            System.out.println("Elemento retirado: " + p.retira());
            System.out.println("Elemento retirado: " + p.retira());
            System.out.println("Conteúdo da pilha: ");
            System.out.println(p.elementos());
        }
        catch (Exception e) { }
    }
}

*/
