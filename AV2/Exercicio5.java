package AV2;
/* ================================================================
 *  POO - Exercícios de Exceções
 *  Fonte: pdf/POO - Exercícios exceções.pdf (Prof. Maurício Braga)
 * ================================================================
 *
 * ----------------------------------------------------------------
 *  Exercício 5 - retira
 * ----------------------------------------------------------------
 *  Adicione a classe pilha criada no exemplo anterior o método:
 *
 *    public Object retira() throws PilhaVaziaException
 *
 *  Copie para cá a sua Pilha do exercício 4 e acrescente o método.
 *  A PilhaVaziaException é a do exercício 2.
 *
 *  A solução do professor está no fim do arquivo, em comentário.
 * ================================================================
 */


// ======================= SUA RESOLUÇÃO =======================




















/* ================================================================
 *  SOLUÇÃO DO PROFESSOR (copiada do PDF)
 *
 *  Só o método novo. Ele fica dentro da classe Pilha.
 *
 *  Diferença em relação ao PDF: o PDF escreve "índice = 0;" (com
 *  acento), que não compila. Aqui está "indice = 0;".
 * ================================================================
 */

/*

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

*/
