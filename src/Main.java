import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class Main {

    public static void main(String[] args) {

        List<Produto> produtos = List.of(
                new Produto("Monitor", 799.90),
                new Produto("Mouse", 89.90),
                new Produto("Teclado", 150.00),
                new Produto("Cabo HDMI", 100.00),
                new Produto("Headset", 199.90),
                new Produto("Adaptador USB", 49.90)
        );

        // Filtragem por preço

        List<Produto> produtosFiltrados = produtos.stream()
                .filter(produto -> produto.getPreco() > 100)
                .collect(Collectors.toList());

        System.out.println("Produtos com preço acima de R$ 100,00:");
        produtosFiltrados.forEach(System.out::println);

        // Ordenação por nome

        List<Produto> produtosOrdenados = produtos.stream()
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());

        produtosOrdenados.forEach(System.out::println);

        // Busca por produto existente

        System.out.println("\nBusca por monitor:");

        Optional<Produto> monitor = buscarProduto(produtos, "monitor");

        exibirResultadoBusca(monitor);

        // Busca por produto inexistente

        System.out.println("\nBusca por impressora:");

        Optional<Produto > impressora = buscarProduto(produtos, "Impressora");

        exibirResultadoBusca(impressora);
    }

    public static Optional<Produto> buscarProduto(List<Produto> produtos, String nomeBuscado){

        return produtos.stream()
                .filter(produto -> produto.getNome().equalsIgnoreCase(nomeBuscado))
                .findFirst();
    }

    public static void exibirResultadoBusca(Optional<Produto> resultado){

        resultado.ifPresentOrElse(System.out::println, () -> System.out.println("Produto não encontrado."));
    }
}
