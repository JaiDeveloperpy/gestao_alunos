package Model;

// Criação padrão de uma classe Aluno que representa um aluno com atributos como nome, sobrenome, notas e faltas.
public class Aluno {
    private int id;
    private String primeiro_nome;
    private String ultimo_nome;
    private Double nota_1;
    private Double nota_2;
    private Double nota_3;
    private Double nota_4;
    private int faltas;

    //Construtores (sem métodos e com métodos), e os get e set para cada atributo.
    public Aluno() {
    }

    public Aluno(int id, String primeiro_nome, String ultimo_nome, Double nota_1, Double nota_2, Double nota_3, Double nota_4, int faltas) {
        this.id = id;
        this.primeiro_nome = primeiro_nome;
        this.ultimo_nome = ultimo_nome;
        this.nota_1 = nota_1;
        this.nota_2 = nota_2;
        this.nota_3 = nota_3;
        this.nota_4 = nota_4;
        this.faltas = faltas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPrimeiro_nome() {
        return primeiro_nome;
    }

    public void setPrimeiro_nome(String primeiro_nome) {
        this.primeiro_nome = primeiro_nome;
    }

    public String getUltimo_nome() {
        return ultimo_nome;
    }

    public void setUltimo_nome(String ultimo_nome) {
        this.ultimo_nome = ultimo_nome;
    }

    public Double getNota_1() {
        return nota_1;
    }

    public void setNota_1(Double nota_1) {
        this.nota_1 = nota_1;
    }

    public Double getNota_2() {
        return nota_2;
    }

    public void setNota_2(Double nota_2) {
        this.nota_2 = nota_2;
    }

    public Double getNota_3() {
        return nota_3;
    }

    public void setNota_3(Double nota_3) {
        this.nota_3 = nota_3;
    }

    public Double getNota_4() {
        return nota_4;
    }

    public void setNota_4(Double nota_4) {
        this.nota_4 = nota_4;
    }

    public int getFaltas() {
        return faltas;
    }

    public void setFaltas(int faltas) {
        this.faltas = faltas;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "primeiro_nome='" + primeiro_nome + '\'' +
                ", ultimo_nome='" + ultimo_nome + '\'' +
                ", nota_1=" + nota_1 +
                ", nota_2=" + nota_2 +
                ", nota_3=" + nota_3 +
                ", nota_4=" + nota_4 +
                ", faltas=" + faltas +
                '}';
    }
}

