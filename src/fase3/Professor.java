package fase3;

public class Professor {
    String nome;
    String especialidade;
    String registro;

    public Professor(String nome, String especialidade, String registro) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.registro = registro;
    }

    @Override
    public String toString() {
        return "Professor: " + nome + " | Especialidade: " + especialidade + " | Registro: " + registro;
    }
}
