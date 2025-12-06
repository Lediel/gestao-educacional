package fase4;

import java.util.ArrayList;

public class Aluno {
    String nome;
    String matricula;
    ArrayList<Avaliacao> avaliacoes = new ArrayList<>();

    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public void adicionarAvaliacao(Avaliacao av) {
        avaliacoes.add(av);
    }

    @Override
    public String toString() {
        return "Aluno: " + nome + " | Matrícula: " + matricula + " | Avaliações: " + avaliacoes.size();
    }
}
