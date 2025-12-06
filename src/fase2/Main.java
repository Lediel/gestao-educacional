package fase2;

public class Main {
    public static void main(String[] args) {

        Professor professor = new Professor("Carlos", "Banco de Dados", "REG777");
        Curso curso = new Curso("BD Avançado", "BD200", 80);

        Turma turma = new Turma("TURMA01", professor, curso);

        Aluno aluno1 = new Aluno("João", "2025A", "Sistemas");
        Aluno aluno2 = new Aluno("Ana", "2025B", "Ciência da Computação");

        turma.adicionarAluno(aluno1);
        turma.adicionarAluno(aluno2);

        System.out.println(turma);
    }
}
