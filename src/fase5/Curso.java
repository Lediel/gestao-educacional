package fase5;

public class Curso {
    String nome;
    String codigo;
    int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String detalharCurso() {
        return "Curso: " + nome + " | Código: " + codigo + " | Carga Horária: " + cargaHoraria;
    }

}
