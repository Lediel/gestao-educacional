package fase5;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Usuario implements Autenticacao {
    String matricula;
    List<Avaliacao> avaliacoes = new ArrayList<>();

    public Aluno(String nome, String login, String senha, String matricula) {
        super(nome, login, senha);
        this.matricula = matricula;
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        avaliacoes.add(avaliacao);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    @Override
    public String toString() {
        return "Aluno: " + nome + " | Matrícula: " + matricula + " | Avaliações: " + avaliacoes.size();
    }
}
