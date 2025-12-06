package fase6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("João", "joao.user", "123", "M01", "TI");
        Avaliacao avaliacao = new Avaliacao("Prova Java");
        avaliacao.atribuirNota(9.5);
        aluno.adicionarAvaliacao(avaliacao);

        Professor professor = new Professor("Maria", "maria.prof", "456", "Java Expert", "P01");

        Curso curso1 = new CursoEAD("Java Fullstack", "C01", 100, "Udemy");
        Curso curso2 = new CursoPresencial("Redes", "C02", 60, "Lab 2");

        List<IRelatorio> relatorios = new ArrayList<>();
        relatorios.add(aluno);
        relatorios.add(professor);
        relatorios.add(curso1);
        relatorios.add(curso2);

        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Gerar Relatórios em Sequência");
        System.out.println("2. Sair");
        int op = scanner.nextInt();

        if(op == 1) {
            for (IRelatorio item : relatorios) {
                item.gerarRelatorio();
            }
        }
    }
}