package AV2;
/* ================================================================
 *  POO - Exercícios de Exceções
 *  Fonte: pdf/POO - Exercícios exceções.pdf (Prof. Maurício Braga)
 * ================================================================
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
 *  Como o arquivo se chama Cliente.java, a classe pode ser
 *  "public" (o nome da classe public tem que ser igual ao do arquivo).
 *
 *  A solução do professor está no fim do arquivo, em comentário.
 * ================================================================
 */


// ======================= SUA RESOLUÇÃO =======================

public class Cliente
{
    private int codigo;
    private String nome;
    private String cpf;

    public Cliente()
    {}

    public Cliente(int codigo, String nome, String cpf)
    {
        setCodigo(codigo);
        setNome(nome);
        setCpf(cpf);
    }

    public void setCodigo(int codigo)
    {
        if (codigo <= 0)
            {
                throw new IllegalArgumentException("Código inválido: " + codigo);
            }
            this.codigo = codigo;
    }

    public void setNome(String nome)
    {
        if ((nome == null) || (nome.equals("")))
            {
                throw new IllegalArgumentException("Nome inválido: " + nome);
            }
            this.nome = nome;
    }

    public void setCpf(String cpf)
    {
        if ((cpf == null) || (cpf.length() != 11))
            {
                throw new IllegalArgumentException("CPF inválido: " + cpf);
            }
            this.cpf = cpf;
    }

    public int getCodigo()
    {
        return codigo;
    }

    public String getNome()
    {
        return nome;
    }

    public String getCpf()
    {
        return cpf;
    }

}

/* ================================================================
 *  SOLUÇÃO DO PROFESSOR (copiada do PDF)
 * ================================================================
 */

/*

public class Cliente 
{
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

*/