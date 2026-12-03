package AV2;
/* ================================================================
 *  POO - Exercícios de Exceções
 *  Fonte: pdf/POO - Exercícios exceções.pdf (Prof. Maurício Braga)
 * ================================================================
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
 *  A classe Pilha pode ficar sem "public" (uma classe public
 *  precisaria se chamar Exercicio3, o nome do arquivo).
 *
 *  A solução do professor está no fim do arquivo, em comentário.
 * ================================================================
 */


// ======================= SUA RESOLUÇÃO =======================



public class Pilha
{
    private Object[] conteudo;
    private int indice;

    public Pilha(int tamanho)
    {
        if (tamanho <= 0)
            {
                throw new IllegalArgumentException("Tamanho da pilha inválido: " + tamanho);
            }
            conteudo = new Object[tamanho];
            indice = 0;
    }
}




/* ================================================================
 *  SOLUÇÃO DO PROFESSOR (copiada do PDF)
 * ================================================================
 */

/*

class Pilha {
    private Object[] conteudo;
    private int indice;

    public Pilha(int tamanho) {
        if (tamanho <= 0)
            throw new IllegalArgumentException("Tamanho da pilha inválido: " + tamanho);
        conteudo = new Object[tamanho];
        indice = 0;
    }
}

*/
