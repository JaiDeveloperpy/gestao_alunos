package View;

import Model.Aluno;
import java.util.List;
import java.util.Scanner;

public class AlunoView {

    public void exibirTabelaAlunos(List<Aluno> alunos) {
        if (alunos == null || alunos.isEmpty()) {
            System.out.println("Nenhum aluno encontrado.");
            return;
        }

        System.out.println("\n-------------------------------------------------------------------------------------------------");
        System.out.printf("| %-4s | %-15s | %-15s | %-5s | %-5s | %-5s | %-5s | %-6s |%n", "ID", "Primeiro Nome", "Último Nome", "N1", "N2", "N3", "N3", "Faltas");
        System.out.println("-------------------------------------------------------------------------------------------------");

        for (Aluno aluno : alunos) {
            System.out.printf("| %-4d | %-15s | %-15s | %-5.1f | %-5.1f | %-5.1f | %-5.1f | %-6d |%n",
                    aluno.getId(),
                    aluno.getPrimeiro_nome(),
                    aluno.getUltimo_nome(),
                    aluno.getNota_1(),
                    aluno.getNota_2(),
                    aluno.getNota_3(),
                    aluno.getNota_4(),
                    aluno.getFaltas());
        }
        System.out.println("-------------------------------------------------------------------------------------------------\n");
    }

    public void exibirPromptFiltro() {
        System.out.printf("Deseja procurar aluno por nome e/ou sobrenome (N), média (M) ou faltas(F) .%n");
    }
}