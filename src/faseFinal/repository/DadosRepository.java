package faseFinal.repository;

import faseFinal.model.Aluno;
import faseFinal.model.Curso;
import faseFinal.model.Professor;
import faseFinal.model.Turma;

import java.util.ArrayList;
import java.util.List;

public class DadosRepository {
    private static List<Aluno> listaDeAlunos = new ArrayList<>();
    private static List<Professor> listaDeProfessores = new ArrayList<>();
    private static List<Curso> listaDeCursos = new ArrayList<>();
    private static List<Turma> listaDeTurmas = new ArrayList<>();

    public static void salvarAluno(Aluno aluno) {
        listaDeAlunos.add(aluno);
    }
    public static List<Aluno> buscarTodosAlunos() {
        return listaDeAlunos;
    }

    public static void salvarProfessor(Professor professor) {
        listaDeProfessores.add(professor);
    }
    public static List<Professor> buscarTodosProfessores() {
        return listaDeProfessores;
    }

    public static void salvarCurso(Curso curso) {
        listaDeCursos.add(curso);
    }
    public static List<Curso> buscarTodosCursos() {
        return listaDeCursos;
    }

    public static void salvarTurma(Turma turma) {
        listaDeTurmas.add(turma);
    }
    public static List<Turma> buscarTodasTurmas() {
        return listaDeTurmas;
    }
}