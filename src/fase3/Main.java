package fase3;

public class Main {
    public static void main(String[] args) {

        Professor professor = new Professor("Carlos", "Banco de Dados", "REG777");
        Curso curso = new Curso("BD Avançado", "BD200", 80);
        Turma turma = new Turma("TURMA01", professor, curso);
        Aluno aluno = new Aluno("João", "2025A");

        Avaliacao av1 = new Avaliacao("Prova 1");
        av1.atribuirNota(8.5);

        Avaliacao av2 = new Avaliacao("Trabalho");
        av2.atribuirNota(11);

        aluno.adicionarAvaliacao(av1);
        aluno.adicionarAvaliacao(av2);

        turma.adicionarAluno(aluno);

        System.out.println(aluno);
        System.out.println(av1);
        System.out.println(av2);
    }
}
