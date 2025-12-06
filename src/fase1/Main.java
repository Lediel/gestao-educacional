package fase1;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João", "2025A", "Sistemas de Informação");
        Professor prof = new Professor("Maria", "Engenharia de Software", "PROF123");
        Curso curso = new Curso("Programação Orientada a Objetos", "POO101", 60);

        System.out.println(aluno);
        System.out.println(prof);
        System.out.println(curso);
    }
}