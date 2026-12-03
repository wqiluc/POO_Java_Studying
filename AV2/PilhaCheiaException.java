package AV2;
/* ================================================================
 *  POO - Exercícios de Exceções
 *  Fonte: pdf/POO - Exercícios exceções.pdf (Prof. Maurício Braga)
 * ================================================================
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
 *  As duas classes podem ficar sem "public" (uma classe public
 *  precisaria se chamar Exercicio2, o nome do arquivo).
 *
 *  A solução do professor está no fim do arquivo, em comentário.
 * ================================================================
 */


// ======================= SUA RESOLUÇÃO =======================



public class PilhaCheiaException extends Exception 
{
    public PilhaCheiaException() 
    {
        super("Pilha cheia.");
    }

    public PilhaCheiaException(String mensagem) 
    {
        super(mensagem);
    }
}


public class PilhaVaziaException extends Exception 
{
    public PilhaVaziaException() 
    {
        super("Pilha vazia.");
    }

    public PilhaVaziaException(String mensagem) 
    {
        super(mensagem);
    }
}












/* ================================================================
 *  SOLUÇÃO DO PROFESSOR (copiada do PDF)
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

*/
