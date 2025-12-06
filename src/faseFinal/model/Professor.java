package faseFinal.model;

public class Professor extends Usuario implements Autenticacao, IRelatorio {
    private String especialidade;
    private String registro;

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
    public void gerarRelatorio() {
        System.out.println(">>> Relatório de Professor <<<");
        System.out.println("Nome: " + nome + " | Registro: " + registro);
        System.out.println("Especialidade: " + especialidade);
        System.out.println("-----------------------------");
    }

    @Override
    public String toString() {
        return "Professor: " + nome + " | Especialidade: " + especialidade + " | Registro: " + registro;
    }

}