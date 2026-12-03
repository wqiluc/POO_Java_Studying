/* ================================================================
 *  POO - Generics, interface e exceções Illegal
 *  (questão de revisão para a AV2)
 * ================================================================
 *
 * ----------------------------------------------------------------
 *  Exercício 10 - Caixa genérica com limite
 * ----------------------------------------------------------------
 *  Considere a interface abaixo:
 *
 *    public interface Caixa<T> 
 *  {
 *        void guardar(T item);
 *        T retirar();
 *        boolean estaVazia();
 *    }
 *
 *  a) (6,0 pts) Escreva a classe CaixaLimitada<T>, que implementa
 *     Caixa<T>. Regras:
 *     - O construtor recebe um int capacidade. Se capacidade <= 0,
 *       lance IllegalArgumentException com a mensagem
 *       "Capacidade inválida".
 *     - Guarde os itens num ArrayList<T>.
 *     - guardar(T item):
 *         - se item for null, lance IllegalArgumentException com a
 *           mensagem "Item nulo";
 *         - se a caixa já estiver cheia, lance
 *           IllegalStateException com a mensagem "Caixa cheia";
 *         - nos outros casos, adicione o item.
 *     - retirar() remove e retorna o ÚLTIMO item guardado. Se a
 *       caixa estiver vazia, lance IllegalStateException com a
 *       mensagem "Caixa vazia".
 *     - estaVazia() retorna true se não houver itens.
 *
 *  b) (2,5 pts) Usando a sua classe, o que este código imprime?
 *
 *    public static void main(String[] args) {
 *        Caixa<String> c = new CaixaLimitada<>(2);
 *        try {
 *            c.guardar("A");
 *            c.guardar("B");
 *            System.out.println(c.retirar());
 *            c.guardar("C");
 *            c.guardar("D");
 *            System.out.println("fim do try");
 *        } catch (IllegalStateException e) {
 *            System.out.println("Erro: " + e.getMessage());
 *        }
 *        System.out.println(c.retirar());
 *    }
 *
 *  c) (1,5 pt) Em até duas linhas: por que guardar(null) lança
 *     IllegalArgumentException, mas guardar numa caixa cheia lança
 *     IllegalStateException?
 *
 *  Para rodar, a partir da raiz do repositório:
 *      java AV2/Exercicio10.java
 * ================================================================
 */

import java.util.ArrayList;

// ======================= RESOLUÇÃO =======================

interface Caixa<T>
{
    void guardar(T item);
    T retirar();
    boolean estaVazia();
}

// ---------- a) ----------

class CaixaLimitada<T> implements Caixa<T>
{
    private ArrayList<T> itens;
    private int capacidade;

    public CaixaLimitada(int capacidade)
    {
        if (capacidade <= 0)
            throw new IllegalArgumentException("Capacidade inválida");
        this.capacidade = capacidade;
        this.itens = new ArrayList<>();
    }

    @Override
    public void guardar(T item)
    {
        if (item == null) 
        {
            throw new IllegalArgumentException("Item nulo");
        }  
        if (itens.size() == capacidade)
            throw new IllegalStateException("Caixa cheia");
        itens.add(item);
    }

    @Override
    public T retirar()
    {
        if (estaVazia())
            throw new IllegalStateException("Caixa vazia");
        return itens.remove(itens.size() - 1);
    }

    @Override
    public boolean estaVazia()
    {
        return itens.isEmpty();
    }
}

// ---------- b) ----------

public class Exercicio10
{
    public static void main(String[] args)
    {
        Caixa<String> c = new CaixaLimitada<>(2);
        try 
        {
            c.guardar("A");
            c.guardar("B");
            System.out.println(c.retirar());
            c.guardar("C");
            c.guardar("D");
            System.out.println("fim do try");
        } 
        
        catch (IllegalStateException e) 
        {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println(c.retirar());
    }
}

/* ----------------------------------------------------------------
 *  b) Saída:
 *
 *      B
 *      Erro: Caixa cheia
 *      C
 *
 *  Passo a passo:
 *    guardar("A"), guardar("B")  -> caixa: [A, B]
 *    retirar()                   -> imprime B; caixa: [A]
 *    guardar("C")                -> caixa: [A, C] (cheia)
 *    guardar("D")                -> lança IllegalStateException
 *    "fim do try" NÃO é impresso: a exceção pula direto para o
 *    catch, que imprime "Erro: Caixa cheia".
 *    Depois do catch o programa continua: retirar() imprime C.
 *
 * ----------------------------------------------------------------
 *  c) IllegalArgumentException: o problema é o argumento recebido
 *     (null é inválido em qualquer situação).
 *     IllegalStateException: o argumento é válido, mas o estado
 *     atual do objeto (caixa cheia) não permite a operação; o
 *     mesmo item entraria se houvesse espaço.
 * ================================================================
 */
