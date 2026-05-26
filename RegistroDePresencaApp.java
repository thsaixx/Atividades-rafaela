import java.util.HashSet;
import java.util.Set;

public class RegistroDePresencaApp {
    public static void main(String[] args) {
        Set<String> alunosPresentes = new HashSet<>();

        alunosPresentes.add("Mario");
        alunosPresentes.add("Mario");
        alunosPresentes.add("João");
        alunosPresentes.add("Pedro");
        alunosPresentes.add("Pedro");

        System.out.println("Alunos presentes, sem repetição:");
        for (String aluno : alunosPresentes) {
            System.out.println("- " + aluno);
        }

        System.out.println("\nTotal de alunos presentes: " + alunosPresentes.size());
    }
}
