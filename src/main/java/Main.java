import Service.AlunoService;
import View.AlunoView;
import Model.Aluno;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Chamando o service e a view para gerenciar os alunos
        AlunoService alunoService = new AlunoService();
        AlunoView alunoView = new AlunoView();
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        List<Aluno> listaDeAlunos = alunoService.converterAlunos();

        // Lógica padrão para o menu de gerenciamento de alunos
        boolean continuar = true;
        while (continuar) {
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.println("Bem-vindo ao sistema de gerenciamento de alunos!");
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.println("O que deseja fazer?");
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.println("1 - Listar todos os alunos");
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.println("2 - Filtrar alunos");
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.println("3 - Listar alunos aprovados");
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.println("4 - Listar alunos reprovados");
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.println("0 - Sair");
            System.out.println("-----------------------------------------------------------------------------------------");

            // Try catch para capturar erros de entrada do usuário, evitando que o programa quebre com entradas inválidas
            try {
                int op = sc.nextInt();
                sc.nextLine(); // Consome a quebra de linha

                switch (op) {
                    case 1:
                        alunoView.exibirTabelaAlunos(listaDeAlunos);
                        aguardarEntradaUsuario(sc);
                        break;
                    case 2:
                        boolean filtroValido = false;
                        while (!filtroValido) {
                            alunoView.exibirPromptFiltro();
                            String filtro = sc.nextLine().trim();
                            // Verificações de entradas
                            if (filtro.equalsIgnoreCase("N")) {
                                System.out.println("Digite o primeiro nome do aluno:");
                                String primeiroNome = sc.nextLine().trim();
                                System.out.println("Digite o último nome do aluno:");
                                String ultimoNome = sc.nextLine().trim();
                                List<Aluno> alunosFiltrados = alunoService.filtraNome(listaDeAlunos, primeiroNome, ultimoNome);
                                alunoView.exibirTabelaAlunos(alunosFiltrados);
                                filtroValido = true;
                            } else if (filtro.equalsIgnoreCase("M")) {
                                // Outro try catch para evitar erros de inserção
                                try {
                                    System.out.printf("Informe a média para filtrar os alunos: ");
                                    Double media = sc.nextDouble();
                                    sc.nextLine();
                                    System.out.printf("Informe o operador (>, <, =, >=, <=): ");
                                    // Remove todos os espaços e garante que a string de validação seja correta
                                    String operador = sc.nextLine().trim().replaceAll("\\s", "");
                                    List<Aluno> alunosFiltrados = alunoService.filtrarMedia(listaDeAlunos, media, operador);
                                    alunoView.exibirTabelaAlunos(alunosFiltrados);
                                    filtroValido = true;
                                } catch (InputMismatchException | IllegalArgumentException e) {
                                    System.out.println("Entrada inválida. Por favor, digite um número para a média e um operador válido.");
                                    sc.nextLine(); // Limpa o buffer após o erro
                                }
                            } else if (filtro.equalsIgnoreCase("F")) {
                                try {
                                    System.out.printf("Informe o número de faltas: ");
                                    int faltas = sc.nextInt();
                                    sc.nextLine();
                                    System.out.printf("Informe o operador (>, <, =, >=, <=): ");
                                    // Remove todos os espaços e garante que a string de validação seja correta
                                    String operador = sc.nextLine().trim().replaceAll("\\s", "");
                                    List<Aluno> alunosFiltrados = alunoService.filtrarFaltas(listaDeAlunos, faltas, operador);
                                    alunoView.exibirTabelaAlunos(alunosFiltrados);
                                    filtroValido = true;
                                } catch (InputMismatchException | IllegalArgumentException e) {
                                    System.out.println("Entrada inválida. Por favor, digite um número para as faltas e um operador válido.");
                                    sc.nextLine(); // Limpa o buffer após o erro
                                }
                            } else {
                                System.out.println("Opção de filtro inválida. Por favor, tente novamente.");
                            }
                        }
                        aguardarEntradaUsuario(sc);
                        break;
                    case 3:
                        List<Aluno> alunosAprovados = alunoService.getAlunosAprovados(listaDeAlunos);
                        alunoView.exibirTabelaAlunos(alunosAprovados);
                        aguardarEntradaUsuario(sc);
                        break;
                    case 4:
                        List<Aluno> alunosReprovados = alunoService.getAlunosReprovados(listaDeAlunos);
                        alunoService.motivoReprovacao(alunosReprovados);
                        aguardarEntradaUsuario(sc);
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        continuar = false;
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        aguardarEntradaUsuario(sc);
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número para a opção.");
                sc.nextLine();
                aguardarEntradaUsuario(sc);
            }
        }
    }
    // Método para pausar a execução para que o usuário possa ler as informações antes de voltar ao menu
    private static void aguardarEntradaUsuario(Scanner sc) {
        System.out.println("\nPressione ENTER para voltar ao menu...");
        sc.nextLine();
    }
}