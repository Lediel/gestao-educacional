package faseFinal.model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    String codigo;
    Professor professor;
    Curso curso;
    List<Aluno> listaAlunos;

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        listaAlunos.add(aluno);
    }

    public void removerAluno(Aluno aluno) {
        listaAlunos.remove(aluno);
    }

    @Override
    public String toString() {
        return "Turma: " + codigo +
                " | Professor: " + professor.nome +
                " | Curso: " + curso.nome +
                " | Alunos Matriculados: " + listaAlunos.size();
    }
}
