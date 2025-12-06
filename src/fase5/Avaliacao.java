package fase5;

public class Avaliacao {
    private double nota;
    private String descricao;

    public Avaliacao(String descricao) {
        this.descricao = descricao;
    }

    public void atribuirNota(double valor) {
        if (valor >= 0 && valor <= 10) {
            this.nota = valor;
        } else {
            System.out.println("Nota inválida! Deve ser entre 0 e 10.");
        }
    }

    @Override
    public String toString() {
        return "Avaliação: " + descricao + " | Nota: " + nota;
    }
}
