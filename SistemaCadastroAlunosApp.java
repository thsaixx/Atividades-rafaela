import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SistemaCadastroAlunosApp {
    private static final int CADASTRAR = 1;
    private static final int BUSCAR = 2;
    private static final int REMOVER = 3;
    private static final int LISTAR = 4;
    private static final int SAIR = 0;

    public static void main(String[] args) {
        Map<Integer, String> alunos = new HashMap<>();

        try (Scanner entrada = new Scanner(System.in)) {
            int opcao;

            do {
                exibirMenu();
                opcao = entrada.nextInt();

                switch (opcao) {
                    case CADASTRAR:
                        cadastrarAluno(alunos, entrada);
                        break;
                    case BUSCAR:
                        buscarAluno(alunos, entrada);
                        break;
                    case REMOVER:
                        removerAluno(alunos, entrada);
                        break;
                    case LISTAR:
                        listarAlunos(alunos);
                        break;
                    case SAIR:
                        System.out.println("Encerrando o sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } while (opcao != SAIR);
        }
    }

    private static void exibirMenu() {
        System.out.println("\n===== Cadastro de Alunos =====");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Buscar aluno");
        System.out.println("3 - Remover aluno");
        System.out.println("4 - Listar alunos");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarAluno(Map<Integer, String> alunos, Scanner entrada) {
        System.out.print("Matrícula: ");
        int matricula = entrada.nextInt();
        entrada.nextLine();

        System.out.print("Nome: ");
        String nome = entrada.nextLine();

        alunos.put(matricula, nome);
        System.out.println("Aluno cadastrado com sucesso.");
    }

    private static void buscarAluno(Map<Integer, String> alunos, Scanner entrada) {
        System.out.print("Informe a matrícula para busca: ");
        int matricula = entrada.nextInt();

        String aluno = alunos.get(matricula);
        if (aluno == null) {
            System.out.println("Nenhum aluno encontrado para essa matrícula.");
            return;
        }

        System.out.println("Aluno encontrado: " + aluno);
    }

    private static void removerAluno(Map<Integer, String> alunos, Scanner entrada) {
        System.out.print("Informe a matrícula para remoção: ");
        int matricula = entrada.nextInt();

        String removido = alunos.remove(matricula);
        if (removido == null) {
            System.out.println("Matrícula não encontrada.");
            return;
        }

        System.out.println("Aluno removido: " + removido);
    }

    private static void listarAlunos(Map<Integer, String> alunos) {
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        System.out.println("\nAlunos cadastrados:");
        for (Map.Entry<Integer, String> aluno : alunos.entrySet()) {
            System.out.println("Matrícula: " + aluno.getKey() + " | Nome: " + aluno.getValue());
        }
    }
}
