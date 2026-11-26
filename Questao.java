import java.util.List;

/**
 * Representa uma questão do Quiz: enunciado, alternativas e resposta correta.
 */
public class Questao {
    private final String enunciado;
    private final List<String> alternativas;
    private final int respostaCorreta; // número da alternativa correta (1 a 5)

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
