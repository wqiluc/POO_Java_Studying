package AV2;
/* ================================================================
 *  POO - Exercícios de Exceções
 *  Fonte: pdf/POO - Exercícios exceções.pdf (Prof. Maurício Braga)
 * ================================================================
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
 *
 *  Para rodar este arquivo, ele precisa ter também as exceções do
 *  exercício 2 e a Pilha completa do exercício 7. Copie as duas
 *  para cá, sem "public". A classe do main pode ser public, mas
 *  então precisa se chamar Exercicio8 (o nome do arquivo).
 *
 *  Para rodar, a partir da raiz do repositório:
 *      java AV2/Exercicio8.java
 *
 *  A solução do professor está no fim do arquivo, em comentário.
 * ================================================================
 */


// ======================= SUA RESOLUÇÃO =======================




















/* ================================================================
 *  SOLUÇÃO DO PROFESSOR (copiada do PDF)
 *
 *  O PDF mostra só o método main. A classe Exercicio8 em volta
 *  dele foi adicionada aqui. As exceções e a Pilha completa
 *  (exercícios 2 a 7) também estão aqui, para a solução rodar
 *  sozinha. Em retira(), está "indice = 0;" sem o acento do PDF.
 *
 *  Para testar a solução, apague a linha logo abaixo deste
 *  cabeçalho e a última linha do arquivo (as que abrem e fecham o
 *  comentário). Apague também a sua resolução, para as classes
 *  não ficarem duplicadas.
 * ================================================================
 */

/*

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

public class Exercicio8 {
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
