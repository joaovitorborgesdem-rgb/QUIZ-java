/**
 * Classe responsável por exibir o cabeçalho do Quiz na execução do programa.
 */
public class Cabecalho {
    private final String faculdade;
    private final String aluno;
    private final String professor;
    private final String tema;

    public Cabecalho(String faculdade, String aluno, String professor, String tema) {
        this.faculdade = faculdade;
        this.aluno = aluno;
        this.professor = professor;
        this.tema = tema;
    }

    // Escreve o cabeçalho na tela
    public void exibir() {
        System.out.println("===================================================");
        System.out.println("Faculdade: " + faculdade);
        System.out.println("Aluno(a): " + aluno);
        System.out.println("Professor(a): " + professor);
        System.out.println("Tema das perguntas: " + tema);
        System.out.println("===================================================");
    }
}
