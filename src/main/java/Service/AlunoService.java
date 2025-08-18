package Service;

import Model.Aluno;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import java.io.FileReader;
import java.util.stream.Collectors;
import java.util.ArrayList;

public class AlunoService {

    public List<Aluno> converterAlunos() {
        try (FileReader leitor = new FileReader("src/main/resources/alunos.json")) {
            Gson gson = new Gson();
            Type tipoListaAlunos = new TypeToken<List<Aluno>>() {}.getType();
            return gson.fromJson(leitor, tipoListaAlunos);
        } catch (IOException e) {
            System.err.println("Erro ao carregar o arquivo JSON: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Aluno> filtraNome(List<Aluno> listaDeAlunos, String primeiroNome, String ultimoNome) {
        String nome1 = (primeiroNome != null) ? primeiroNome.trim() : "";
        String nome2 = (ultimoNome != null) ? ultimoNome.trim() : "";

        return listaDeAlunos.stream()
                .filter(aluno -> {
                    boolean correspondePrimeiro = nome1.isEmpty() || aluno.getPrimeiro_nome().equalsIgnoreCase(nome1);
                    boolean correspondeUltimo = nome2.isEmpty() || aluno.getUltimo_nome().equalsIgnoreCase(nome2);
                    return correspondePrimeiro && correspondeUltimo;
                })
                .collect(Collectors.toList());
    }

    private double calcularMedia(Aluno aluno) {
        double n1 = (aluno.getNota_1() != null) ? aluno.getNota_1() : 0.0;
        double n2 = (aluno.getNota_2() != null) ? aluno.getNota_2() : 0.0;
        double n3 = (aluno.getNota_3() != null) ? aluno.getNota_3() : 0.0;
        double n4 = (aluno.getNota_4() != null) ? aluno.getNota_4() : 0.0;
        return (n1 + n2 + n3 + n4) / 4.0;
    }

    public List<Aluno> filtrarMedia(List<Aluno> listaDeAlunos, double media, String operador) {
        // CORRIGIDO: Validação para todos os operadores agora
        if (!">".equalsIgnoreCase(operador) && !"<".equalsIgnoreCase(operador) && !"=".equalsIgnoreCase(operador) && !">=".equalsIgnoreCase(operador) && !"<=".equalsIgnoreCase(operador)) {
            throw new IllegalArgumentException("Operador inválido. Use '>', '<', '=', '>=', ou '<='.");
        }

        return listaDeAlunos.stream()
                .filter(aluno -> {
                    double mediaAluno = calcularMedia(aluno);
                    if (">".equalsIgnoreCase(operador)) return mediaAluno > media;
                    else if ("<".equalsIgnoreCase(operador)) return mediaAluno < media;
                    else if ("=".equalsIgnoreCase(operador)) return mediaAluno == media;
                    else if (">=".equalsIgnoreCase(operador)) return mediaAluno >= media;
                    else return mediaAluno <= media;
                })
                .collect(Collectors.toList());
    }

    public List<Aluno> filtrarFaltas(List<Aluno> listaDeAlunos, int faltas, String operador) {
        if (!">".equalsIgnoreCase(operador) && !"<".equalsIgnoreCase(operador) && !"=".equalsIgnoreCase(operador) && !">=".equalsIgnoreCase(operador) && !"<=".equalsIgnoreCase(operador)) {
            throw new IllegalArgumentException("Operador inválido. Use '>', '<', '=', '>=', ou '<='.");
        }
        return listaDeAlunos.stream()
                .filter(aluno -> {
                    if (">".equalsIgnoreCase(operador)) return aluno.getFaltas() > faltas;
                    else if ("<".equalsIgnoreCase(operador)) return aluno.getFaltas() < faltas;
                    else if ("=".equalsIgnoreCase(operador)) return aluno.getFaltas() == faltas;
                    else if (">=".equalsIgnoreCase(operador)) return aluno.getFaltas() >= faltas;
                    else return aluno.getFaltas() <= faltas;
                })
                .collect(Collectors.toList());
    }

    public List<Aluno> getAlunosAprovados(List<Aluno> alunos) {
        return alunos.stream()
                .filter(aluno -> calcularMedia(aluno) >= 7.0 && aluno.getFaltas() < 7)
                .collect(Collectors.toList());
    }

    public List<Aluno> getAlunosReprovados(List<Aluno> alunos) {
        return alunos.stream()
                .filter(aluno -> calcularMedia(aluno) < 7.0 || aluno.getFaltas() >= 7)
                .collect(Collectors.toList());
    }

    public void motivoReprovacao(List<Aluno> alunosReprovados) {
        for (Aluno aluno : alunosReprovados) {
            double media = calcularMedia(aluno);
            boolean reprovadoPorMedia = media < 7.0;
            boolean reprovadoPorFaltas = aluno.getFaltas() >= 7;

            if (reprovadoPorMedia && reprovadoPorFaltas) {
                System.out.println("O aluno " + aluno.getPrimeiro_nome() + " " + aluno.getUltimo_nome() + " foi reprovado por: Média insuficiente e Excesso de faltas.");
            } else if (reprovadoPorFaltas) {
                System.out.println("O aluno " + aluno.getPrimeiro_nome() + " " + aluno.getUltimo_nome() + " foi reprovado por: Excesso de faltas.");
            } else if (reprovadoPorMedia) {
                System.out.println("O aluno " + aluno.getPrimeiro_nome() + " " + aluno.getUltimo_nome() + " foi reprovado por: Média insuficiente.");
            }
        }
    }
}
