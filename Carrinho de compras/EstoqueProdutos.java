import java.util.HashMap;

public class EstoqueProdutos {

    private HashMap<String, ProdutoEstoque> produtos;

    public EstoqueProdutos() {
        produtos = new HashMap<>();
    }

    public void adicionaProduto(ProdutoEstoque produto) {
        produtos.put(produto.getNome(), produto);
    }

    public ProdutoEstoque getProduto(String nome) {
        return produtos.get(nome);
    }

    public void listarProdutos(CarrinhoCompra carrinho) {
    System.out.println("\n-- ESTOQUE --");
    for (ProdutoEstoque p : produtos.values()) {
        int qtdCarrinho = carrinho.getQuantidadeNoCarrinho(p.getNome());
        int disponivel = p.getQuantidade() - qtdCarrinho;       

        System.out.println(p.getNome() + 
            " / Total: " + p.getQuantidade() + 
            " / No carrinho: " + qtdCarrinho + 
            " / Disponível: " + disponivel);
    }
}
}