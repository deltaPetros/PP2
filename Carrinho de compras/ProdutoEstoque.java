public class ProdutoEstoque {
    private String nome;
    private double valor;
    private int quantidade;

    public ProdutoEstoque(String nome, double valor, int quantidade) {
        this.nome = nome;
        this.valor = valor;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void debitaQuantidade(int qtdsc) {
        if (qtdsc <= quantidade) {
            quantidade -= qtdsc;
        } else {
            System.out.println("Quantidade solicitada maior que o estoque.");
        }
    }
}