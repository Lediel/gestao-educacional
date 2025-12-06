package faseFinal.model;


public class CursoPresencial extends Curso {

    String sala;

    public CursoPresencial(String nome, String codigo, int cargaHoraria, String sala) {
        super(nome, codigo, cargaHoraria);
        this.sala = sala;
    }

    @Override
    public String detalharCurso() {
        return "Curso Presencial: " + nome + " | Código: " + codigo +
                " | Carga Horária: " + cargaHoraria + " | Sala: " + sala;
    }
}
