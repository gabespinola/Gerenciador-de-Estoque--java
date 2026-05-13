import java.util.ArrayList;
import java.util.List;

public class Estoque {

    private List<Produto> produtos;

    public Estoque() {
        produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {

        produtos.add(produto);

        System.out.println("Produto adicionado com sucesso!");
    }

    public void listarProdutos() {

        if (produtos.isEmpty()) {

            System.out.println("Estoque vazio");
            return;
        }

        System.out.println("\n=== PRODUTOS NO ESTOQUE ===");

        for (Produto produto : produtos) {
            produto.exibirProduto();
        }
    }

    public Produto buscarProduto(String nome) {

        for (Produto produto : produtos) {

            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }

        return null;
    }

    public void removerProduto(String nome) {

        Produto produto = buscarProduto(nome);

        if (produto != null) {

            produtos.remove(produto);

            System.out.println("Produto removido");

        } else {

            System.out.println("Produto não encontrado");
        }
    }


    public void atualizarQuantidade(String nome, int novaQuantidade) {

        Produto produto = buscarProduto(nome);

        if (produto != null) {

            produto.setQuantidade(novaQuantidade);

            System.out.println("Quantidade atualizada");

        } else {

            System.out.println("Produto não encontrado");
        }
    }
}