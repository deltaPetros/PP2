import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EstoqueProdutos estoque = new EstoqueProdutos();
        estoque.adicionaProduto(new ProdutoEstoque("monitor", 500, 100));
        estoque.adicionaProduto(new ProdutoEstoque("telefone", 150, 300));
        estoque.adicionaProduto(new ProdutoEstoque("teclado", 70, 50));
        estoque.adicionaProduto(new ProdutoEstoque("mouse", 50, 50));

        CarrinhoCompra carrinho = new CarrinhoCompra(estoque);

        while (true) {
            System.out.println("\nEscolha uma opção: ");
            System.out.println("1 - Listar produtos do estoque");
            System.out.println("2 - Adicionar item ao carrinho");
            System.out.println("3 - Finalizar compra");
            System.out.println("4 - Mostrar total do carrinho");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha: ");

            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    estoque.listarProdutos(carrinho);
                    break;

                case 2:
                    System.out.print("Insira o nome do produto: ");
                    String nome = sc.nextLine();

                    System.out.print("Insira a quantidade: ");
                    int qtd = sc.nextInt();

                    carrinho.adicionaItem(new Item(nome, qtd));
                    break;

                case 3:
                    carrinho.finalizaCompra();
                    break;

                case 4:
                    carrinho.exibeCarrinho();
                    break;

                case 0:
                    System.out.println("Encerrando o programa.");
                    return;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        }
    }
}