import java.util.ArrayList;
import java.util.List;

public class ListaDeComprasApp {
    public static void main(String[] args) {
        List<String> produtos = new ArrayList<>();

        produtos.add("Manteiga");
        produtos.add("Feijão");
        produtos.add("Arroz");
        produtos.add("Leite");
        produtos.add("Carne");

        System.out.println("Itens da lista de compras:");
        for (String produto : produtos) {
            System.out.println("- " + produto);
        }

        System.out.println("\nTotal de itens: " + produtos.size());
    }
}
