import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Estoque estoque = new Estoque();

        int opcao;

        do {
            System.out.println("\n=== GEREMCIADOR DE ESTOQUE ===");
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Atualizar quantidade");
            System.out.println("5 - Remover produto");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                     System.out.println("Nome do produto:");
                     String nome = sc.nextLine();

                     System.out.println("Quantidade");
                     int quantidade = sc.nextInt();

                     System.out.println("Preço");
                     double preco = sc.nextDouble();

                     Produto produto = new Produto(nome, quantidade, preco);

                     estoque.adicionarProduto(produto);

                     break;

                case 2:

                    estoque.listarProdutos();

                    break;

                case 3:

                    System.out.println("Digite o nome do produto: ");
                    String busca = sc.nextLine();

                    Produto encontrado = estoque.buscarProduto(busca);

                    if (encontrado != null){
                        encontrado.exibirProduto();
                    }else {
                        System.out.println("Produto não encontrado");
                    }

                    break;

                case 4:

                    System.out.println("Nome do produto:");
                    sc.nextLine();
                    String nomeAtualizar = sc.nextLine();

                    System.out.println("Nova quantidade:");
                    int novaQuantidade = sc.nextInt();

                    estoque.atualizarQuantidade(nomeAtualizar, novaQuantidade);

                    break;

                case 5:

                    System.out.println("Nome do produto: ");
                    String nomeRemover = sc.nextLine();

                    estoque.removerProduto(nomeRemover);

                    break;

                case 0:
                    System.out.println("encerrando sistema...");
                    break;

                default:

                    System.out.println("Opção inválida");
            }
        } while (opcao != 0);

        sc.close();
    }
}