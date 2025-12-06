package faseFinal.model;

public class CursoEAD extends Curso {

    String plataforma;

    public CursoEAD(String nome, String codigo, int cargaHoraria, String plataforma) {
        super(nome, codigo, cargaHoraria);
        this.plataforma = plataforma;
    }

    @Override
    public String detalharCurso() {
        return "Curso EAD: " + nome + " | Código: " + codigo +
                " | Carga Horária: " + cargaHoraria + " | Plataforma: " + plataforma;
    }
}
