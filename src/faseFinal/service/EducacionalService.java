package faseFinal.service;

import faseFinal.model.*;
import faseFinal.repository.DadosRepository;

import java.util.ArrayList;
import java.util.List;

public class EducacionalService {

    public void cadastrarAluno(String nome, String login, String senha, String matricula, String cursoInteresse) {
        if(matricula == null || matricula.isEmpty()) {
            throw new IllegalArgumentException("A matrícula é obrigatória.");
        }
        Aluno novoAluno = new Aluno(nome, login, senha, matricula, cursoInteresse);
        DadosRepository.salvarAluno(novoAluno);
    }

    public void cadastrarProfessor(String nome, String login, String senha, String especialidade, String registroAcademico) {
        Professor novoProfessor = new Professor(nome, login, senha, especialidade, registroAcademico);
        DadosRepository.salvarProfessor(novoProfessor);
    }

    public void cadastrarCursoPresencial(String nome, String codigo, int cargaHoraria, String salaDeAula) {
        CursoPresencial novoCurso = new CursoPresencial(nome, codigo, cargaHoraria, salaDeAula);
        DadosRepository.salvarCurso(novoCurso);
    }

    public void cadastrarCursoEAD(String nome, String codigo, int cargaHoraria, String plataformaVirtual) {
        CursoEAD novoCurso = new CursoEAD(nome, codigo, cargaHoraria, plataformaVirtual);
        DadosRepository.salvarCurso(novoCurso);
    }

    public void criarTurma(String codigoTurma, int indiceCurso, int indiceProfessor) {
        List<Curso> cursosDisponiveis = DadosRepository.buscarTodosCursos();
        List<Professor> professoresDisponiveis = DadosRepository.buscarTodosProfessores();

        if (indiceCurso < 0 || indiceCurso >= cursosDisponiveis.size()) {
            throw new IllegalArgumentException("Índice do curso inválido.");
        }
        if (indiceProfessor < 0 || indiceProfessor >= professoresDisponiveis.size()) {
            throw new IllegalArgumentException("Índice do professor inválido.");
        }

        Turma novaTurma = new Turma(codigoTurma, professoresDisponiveis.get(indiceProfessor), cursosDisponiveis.get(indiceCurso));
        DadosRepository.salvarTurma(novaTurma);
    }

    public void atribuirNota(int indiceAluno, String descricaoAvaliacao, double nota) {
        List<Aluno> alunosDisponiveis = DadosRepository.buscarTodosAlunos();

        if (indiceAluno < 0 || indiceAluno >= alunosDisponiveis.size()) {
            System.out.println("Aluno não encontrado.");
            return;
        }

        Aluno alunoSelecionado = alunosDisponiveis.get(indiceAluno);
        Avaliacao novaAvaliacao = new Avaliacao(descricaoAvaliacao);

        boolean notaAtribuidaComSucesso = novaAvaliacao.atribuirNota(nota);

        if (notaAtribuidaComSucesso) {
            alunoSelecionado.adicionarAvaliacao(novaAvaliacao);
            System.out.println("Nota registrada com sucesso.");
        } else {
            System.out.println("Erro: A nota deve estar entre 0 e 10.");
        }
    }

    public Usuario autenticarUsuario(String login, String senha) {
        for (Aluno aluno : DadosRepository.buscarTodosAlunos()) {
            if (aluno.autenticar(login, senha)) return aluno;
        }
        for (Professor professor : DadosRepository.buscarTodosProfessores()) {
            if (professor.autenticar(login, senha)) return professor;
        }
        return null;
    }

    public void gerarRelatoriosGerais() {
        List<IRelatorio> listaDeRelatorios = new ArrayList<>();
        listaDeRelatorios.addAll(DadosRepository.buscarTodosAlunos());
        listaDeRelatorios.addAll(DadosRepository.buscarTodosProfessores());
        listaDeRelatorios.addAll(DadosRepository.buscarTodosCursos());

        if(listaDeRelatorios.isEmpty()) {
            System.out.println("Não há dados cadastrados para gerar relatórios.");
            return;
        }

        for (IRelatorio itemRelatorio : listaDeRelatorios) {
            itemRelatorio.gerarRelatorio();
        }
    }

    public List<Aluno> listarAlunos() { return DadosRepository.buscarTodosAlunos(); }
    public List<Professor> listarProfessores() { return DadosRepository.buscarTodosProfessores(); }
    public List<Curso> listarCursos() { return DadosRepository.buscarTodosCursos(); }
    public List<Turma> listarTurmas() { return DadosRepository.buscarTodasTurmas(); }
}