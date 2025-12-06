package fase4;

public class Main {
    public static void main(String[] args) {

        Curso cursoPresencial = new CursoPresencial("Programação", "C101", 60, "Sala 12");
        Curso cursoEAD = new CursoEAD("Algoritmos", "A202", 80, "Moodle");

        System.out.println(cursoPresencial.detalharCurso());
        System.out.println(cursoEAD.detalharCurso());
    }
}
