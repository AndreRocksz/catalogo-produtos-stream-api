import java.util.Locale;

public class Produto {

    private final String nome;
    private final Double preco;

    public  Produto(String nome, Double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public Double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return String.format(Locale.forLanguageTag("pt-BR"),
                "Nome: %s | Preço: R$ %.2f", nome, preco);
    }
}
