package faseFinal.model;

public class Curso implements IRelatorio {
    protected String nome;
    protected String codigo;
    protected int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String detalharCurso() {
        return "Curso: " + nome + " | Código: " + codigo + " | Carga Horária: " + cargaHoraria;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println(">>> Relatório de Curso <<<");
        System.out.println(detalharCurso());
        System.out.println("-----------------------------");
    }


    @Override
    public String toString() {
        return "Curso: " + nome + " | Código: " + codigo + " | Carga Horária: " + cargaHoraria;
    }

}