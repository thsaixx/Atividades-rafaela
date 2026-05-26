import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CalculadoraDeMediaApp {
    private static final int QUANTIDADE_DE_NOTAS = 4;
    private static final double MEDIA_MINIMA = 7.0;

    public static void main(String[] args) {
        List<Double> notas = new ArrayList<>();

        try (Scanner entrada = new Scanner(System.in)) {
            for (int contador = 1; contador <= QUANTIDADE_DE_NOTAS; contador++) {
                System.out.print("Digite a " + contador + "ª nota: ");
                notas.add(entrada.nextDouble());
            }
        }

        double media = calcularMedia(notas);
        System.out.printf("Média final: %.2f pontos%n", media);

        if (media >= MEDIA_MINIMA) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }
    }

    private static double calcularMedia(List<Double> notas) {
        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        return soma / notas.size();
    }
}
