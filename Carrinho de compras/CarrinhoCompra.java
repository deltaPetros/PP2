import java.util.ArrayList;

public class CarrinhoCompra {

    private EstoqueProdutos estoque;
    private ArrayList<Item> itens;

    public CarrinhoCompra(EstoqueProdutos estoque) {
        this.estoque = estoque;
        this.itens = new ArrayList<>();
    }

    public void adicionaItem(Item item) {
        ProdutoEstoque p = estoque.getProduto(item.getNome());

        if (p == null) {
            System.out.println("Produto não existe no estoque!");
            return;
        }

        // Soma a quantidade já existente no carrinho
        int quantidadeAtualNoCarrinho = 0;
        for (Item i : itens) {
            if (i.getNome().equalsIgnoreCase(item.getNome())) {
                quantidadeAtualNoCarrinho += i.getQuantidade();
            }
        }

        int quantidadeTotal = quantidadeAtualNoCarrinho + item.getQuantidade();

        if (quantidadeTotal > p.getQuantidade()) {
            System.out.println("Estoque insuficiente!");
            System.out.println("Estoque disponível: " + p.getQuantidade());
            System.out.println("No carrinho já há: " + quantidadeAtualNoCarrinho);
            return; // apenas NÃO adiciona
        }

        itens.add(item);
        System.out.println("Item adicionado ao carrinho!");
    }

    public void finalizaCompra() {
        if (itens.isEmpty()) {
            System.out.println("O carrinho está vazio.");
            return;
        }

        // Debita do estoque
        for (Item item : itens) {
            ProdutoEstoque p = estoque.getProduto(item.getNome());
            p.debitaQuantidade(item.getQuantidade());
        }

        // Calcula total
        double total = calculaTotal();
        System.out.println("Compra finalizada! Total: " + total);

        // Zera o carrinho
        itens.clear();
    }

    public double calculaTotal() {
        double total = 0;

        for (Item item : itens) {
            ProdutoEstoque p = estoque.getProduto(item.getNome());
            if (p != null) {
                total += p.getValor() * item.getQuantidade();
            }
        }

        return total;
    }
    
    public void exibeCarrinho() {
        if (itens.isEmpty()) {
            System.out.println("O carrinho está vazio.");
            return;
        }

        System.out.println("-- Itens no Carrinho --");

        double total = 0.0;

        for (Item item : itens) {
            ProdutoEstoque produto = estoque.getProduto(item.getNome());
        
            if (produto != null) {
                double subtotal = produto.getValor() * item.getQuantidade();
                System.out.println("- " + item.getNome() + 
                               " / Quantidade: " + item.getQuantidade() +
                               " / Valor unitário: R$ " + produto.getValor() +
                               " / Subtotal: R$ " + subtotal);

                total += subtotal;
            }
        }

        System.out.println("\nTotal do carrinho: R$ " + total);
    }

    public int getQuantidadeNoCarrinho(String nomeProduto) {
        int total = 0;

        for (Item item : itens) {
            if (item.getNome().equalsIgnoreCase(nomeProduto)) {
                total += item.getQuantidade();
            }
        }

        return total;
    }

}