import java.util.List;

/**
 * Representa uma questão do Quiz.
 * Se o professor já forneceu a sua Questao.java, use a dele no lugar desta
 * (e ajuste os nomes dos métodos no Main, se forem diferentes).
 */
public class Questao {
    private final String enunciado;
    private final List<String> alternativas;
    private final int respostaCorreta; // 1 a 4

    public Questao(String enunciado, List<String> alternativas, int respostaCorreta) {
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respostaCorreta = respostaCorreta;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public List<String> getAlternativas() {
        return alternativas;
    }

    public int getRespostaCorreta() {
        return respostaCorreta;
    }
}
