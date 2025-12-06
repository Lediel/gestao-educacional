package fase5;

public class Professor extends Usuario implements Autenticacao {
    String especialidade;
    String registro;

    public Professor(String nome, String login, String senha, String especialidade, String registro) {
        super(nome, login, senha);
        this.especialidade = especialidade;
        this.registro = registro;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    @Override
    public String toString() {
        return "Professor: " + nome + " | Especialidade: " + especialidade + " | Registro: " + registro;
    }
}
