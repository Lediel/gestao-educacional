package faseFinal.model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Usuario implements Autenticacao, IRelatorio {
    private String matricula;
    private String curso;
    private List<Avaliacao> notas;

    public Aluno(String nome, String login, String senha, String matricula, String curso) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.curso = curso;
        this.notas = new ArrayList<>();
    }

    public void adicionarAvaliacao(Avaliacao av) {
        this.notas.add(av);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    @Override
    public void gerarRelatorio() {
        System.out.println(">>> Relatório de Aluno <<<");
        System.out.println("Nome: " + nome + " | Matrícula: " + matricula);
        System.out.println("Curso: " + curso);
        System.out.println("Avaliações: " + notas);
        System.out.println("-----------------------------");
    }

    @Override
    public String toString() {
        return "Aluno: " + nome + " | Matrícula: " + matricula + " | Curso: " + curso;
    }

}