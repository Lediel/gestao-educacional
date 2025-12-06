package faseFinal.ui;

import faseFinal.model.Usuario;
import faseFinal.service.EducacionalService;

import java.util.Scanner;

public class Main {

    private static EducacionalService servicoEducacional = new EducacionalService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        servicoEducacional.cadastrarCursoEAD("Java Orientado a Objetos", "C01", 100, "Plataforma Moodle");
        servicoEducacional.cadastrarProfessor("Dr. Silva", "admin", "123", "Ciência da Computação", "P01");
        servicoEducacional.cadastrarAluno("Carlos Almeida", "aluno", "123", "2024A", "Sistemas de Informação");

        int opcaoSelecionada = 0;

        while (opcaoSelecionada != 9) {
            System.out.println("\n--- SISTEMA EDUCONNECT (Versão Final) ---");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Cadastrar Professor");
            System.out.println("3. Cadastrar Curso");
            System.out.println("4. Criar Turma");
            System.out.println("5. Atribuir Notas");
            System.out.println("6. Gerar Relatórios Gerais");
            System.out.println("7. Autenticação (Login)");
            System.out.println("8. Listar Turmas");
            System.out.println("9. Sair");
            System.out.print("Selecione uma opção: ");

            try {
                String entrada = scanner.nextLine();
                opcaoSelecionada = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite apenas números.");
                continue;
            }

            switch (opcaoSelecionada) {
                case 1: menuCadastrarAluno(); break;
                case 2: menuCadastrarProfessor(); break;
                case 3: menuCadastrarCurso(); break;
                case 4: menuCriarTurma(); break;
                case 5: menuAtribuirNota(); break;
                case 6: servicoEducacional.gerarRelatoriosGerais(); break;
                case 7: menuAutenticar(); break;
                case 8:
                    servicoEducacional.listarTurmas().forEach(System.out::println);
                    break;
                case 9: System.out.println("Encerrando sistema..."); break;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    private static void menuCadastrarAluno() {
        System.out.print("Nome do Aluno: ");
        String nome = scanner.nextLine();
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Curso de Interesse: ");
        String curso = scanner.nextLine();

        try {
            servicoEducacional.cadastrarAluno(nome, login, senha, matricula, curso);
            System.out.println("Aluno cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    private static void menuCadastrarProfessor() {
        System.out.print("Nome do Professor: ");
        String nome = scanner.nextLine();
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = scanner.nextLine();
        System.out.print("Registro Acadêmico: ");
        String registro = scanner.nextLine();

        servicoEducacional.cadastrarProfessor(nome, login, senha, especialidade, registro);
        System.out.println("Professor cadastrado com sucesso!");
    }

    private static void menuCadastrarCurso() {
        System.out.println("Selecione o tipo: 1-Presencial | 2-EAD");
        String tipoCurso = scanner.nextLine();

        System.out.print("Nome do Curso: ");
        String nome = scanner.nextLine();
        System.out.print("Código do Curso: ");
        String codigo = scanner.nextLine();
        System.out.print("Carga Horária: ");
        int cargaHoraria = Integer.parseInt(scanner.nextLine());

        if (tipoCurso.equals("1")) {
            System.out.print("Sala de Aula: ");
            String sala = scanner.nextLine();
            servicoEducacional.cadastrarCursoPresencial(nome, codigo, cargaHoraria, sala);
        } else {
            System.out.print("Plataforma Virtual: ");
            String plataforma = scanner.nextLine();
            servicoEducacional.cadastrarCursoEAD(nome, codigo, cargaHoraria, plataforma);
        }
        System.out.println("Curso cadastrado com sucesso!");
    }

    private static void menuCriarTurma() {
        System.out.println("--- Selecione o Curso (Digite o índice) ---");
        var listaCursos = servicoEducacional.listarCursos();
        for(int i = 0; i < listaCursos.size(); i++) {
            System.out.println(i + ". " + listaCursos.get(i));
        }
        int indiceCurso = Integer.parseInt(scanner.nextLine());

        System.out.println("--- Selecione o Professor (Digite o índice) ---");
        var listaProfessores = servicoEducacional.listarProfessores();
        for(int i = 0; i < listaProfessores.size(); i++) {
            System.out.println(i + ". " + listaProfessores.get(i));
        }
        int indiceProfessor = Integer.parseInt(scanner.nextLine());

        System.out.print("Código da Turma: ");
        String codigoTurma = scanner.nextLine();

        try {
            servicoEducacional.criarTurma(codigoTurma, indiceCurso, indiceProfessor);
            System.out.println("Turma criada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao criar turma: " + e.getMessage());
        }
    }

    private static void menuAtribuirNota() {
        System.out.println("--- Selecione o Aluno ---");
        var listaAlunos = servicoEducacional.listarAlunos();
        for(int i = 0; i < listaAlunos.size(); i++) {
            System.out.println(i + ". " + listaAlunos.get(i));
        }
        int indiceAluno = Integer.parseInt(scanner.nextLine());

        System.out.print("Descrição da Avaliação: ");
        String descricao = scanner.nextLine();
        System.out.print("Nota (0 a 10): ");
        double nota = Double.parseDouble(scanner.nextLine());

        servicoEducacional.atribuirNota(indiceAluno, descricao, nota);
    }

    private static void menuAutenticar() {
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Usuario usuarioLogado = servicoEducacional.autenticarUsuario(login, senha);

        if (usuarioLogado != null) {
            System.out.println("Login realizado com sucesso! Bem-vindo " + usuarioLogado.getNome());
        } else {
            System.out.println("Credenciais inválidas. Tente novamente.");
        }
    }
}