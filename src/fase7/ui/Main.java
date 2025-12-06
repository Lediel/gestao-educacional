package fase7.ui;

import fase7.service.EducacionalService;
import fase7.model.Aluno;
import fase7.model.Curso;

public class Main {
    public static void main(String[] args) {
        EducacionalService servicoEducacional = new EducacionalService();

        System.out.println("--- INÍCIO DA FASE 7: Integração de Camadas ---");

        System.out.println("\n[Passo 1] Cadastrando dados via Service...");

        try {
            servicoEducacional.cadastrarCursoPresencial("Engenharia de Software", "ENG-001", 4000, "Bloco A - Sala 10");
            servicoEducacional.cadastrarProfessor("Dr. Alan Turing", "turing", "ia1950", "Inteligência Artificial", "DOC-01");
            servicoEducacional.cadastrarAluno("Ada Lovelace", "ada", "code1840", "MAT-2024", "Engenharia de Software");

            System.out.println(" -> Dados enviados com sucesso para a camada de Serviço.");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }

        System.out.println("\n[Passo 2] Consultando dados persistidos...");

        System.out.println(" -> Lista de Cursos:");
        for (Curso curso : servicoEducacional.listarCursos()) {
            System.out.println("    " + curso.detalharCurso());
        }

        System.out.println(" -> Lista de Alunos:");
        for (Aluno aluno : servicoEducacional.listarAlunos()) {
            System.out.println("    " + aluno);
        }

        System.out.println("\n--- FIM DA FASE 7 ---");
    }
}