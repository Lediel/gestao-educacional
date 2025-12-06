package fase5;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João", "joao", "123", "2025A");
        Professor professor = new Professor("Maria", "maria", "abc", "Engenharia", "PROF123");
        Administrador administrador = new Administrador("Carlos", "carlos", "admin");

        System.out.println("Autenticação aluno (joao/123): " + aluno.autenticar("joao", "123"));
        System.out.println("Autenticação professor (maria/abc): " + professor.autenticar("maria", "errado"));
        System.out.println("Autenticação administrador (carlos/admin): " + administrador.autenticar("carlos", "admin"));
    }
}
