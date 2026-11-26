import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Quiz de perguntas e respostas via console.
 * Tema: Futebol Brasileiro.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Questao> questoes = criarQuestoes();

        // Cabeçalho exibido no início da execução
        Cabecalho cabecalho = new Cabecalho(
                "Unifan",
                "João Vitor Borges de Medeiros",
                "Brenno",
                "Futebol Brasileiro");
        cabecalho.exibir();

        int acertos = 0;

        // Percorre as questões, mostra cada uma e lê a resposta
        for (int i = 0; i < questoes.size(); i++) {
            Questao q = questoes.get(i);

            System.out.println("\nQuestão " + (i + 1) + " de " + questoes.size());
            System.out.println(q.getEnunciado());

            List<String> alts = q.getAlternativas();
            for (int j = 0; j < alts.size(); j++) {
                System.out.println("  " + (j + 1) + ") " + alts.get(j));
            }

            int resposta = lerResposta(sc, alts.size());

            if (resposta == q.getRespostaCorreta()) {
                System.out.println("Correto!");
                acertos++;
            } else {
                System.out.println("Errado! Resposta certa: " + q.getRespostaCorreta());
            }
        }

        // Cálculo da porcentagem de acertos sobre o total de questões
        double porcentagem = (acertos * 100.0) / questoes.size();

        System.out.println("\n==================== RESULTADO ====================");
        System.out.println("Acertos: " + acertos + " de " + questoes.size());
        System.out.printf("Aproveitamento: %.2f%%%n", porcentagem);
        System.out.println("Obrigado por participar do Quiz!");
        System.out.println("===================================================");

        sc.close();
    }

    /**
     * Lê a resposta do usuário e repete até receber um número válido
     * entre 1 e o total de alternativas.
     */
    private static int lerResposta(Scanner sc, int max) {
        while (true) {
            System.out.print("Sua resposta (1-" + max + "): ");
            String entrada = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(entrada);
                if (n >= 1 && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas o número da alternativa.");
                continue;
            }
            System.out.println("Opção inválida, escolha entre 1 e " + max + ".");
        }
    }

    /**
     * Cria as 15 questões do quiz (5 alternativas cada).
     * A alternativa correta é o último parâmetro de cada questão.
     */
    private static List<Questao> criarQuestoes() {
        List<Questao> l = new ArrayList<>();

        l.add(new Questao("Quantas Copas do Mundo a seleção brasileira já conquistou?",
                Arrays.asList("3", "4", "5", "6", "7"), 3));
        l.add(new Questao("Em que ano o Brasil conquistou o tetracampeonato mundial?",
                Arrays.asList("1982", "1990", "1994", "1998", "2002"), 3));
        l.add(new Questao("Qual jogador é conhecido como \"Fenômeno\"?",
                Arrays.asList("Romário", "Rivaldo", "Adriano", "Edmundo", "Ronaldo"), 5));
        l.add(new Questao("Qual foi o placar da semifinal Brasil x Alemanha na Copa de 2014?",
                Arrays.asList("0 x 3", "1 x 7", "2 x 2", "1 x 3", "0 x 1"), 2));
        l.add(new Questao("Qual clube é conhecido pelo apelido \"Mengão\"?",
                Arrays.asList("Fluminense", "Vasco", "Botafogo", "Flamengo", "Santos"), 4));
        l.add(new Questao("Qual seleção venceu o Brasil na partida decisiva da Copa de 1950 (o \"Maracanazo\")?",
                Arrays.asList("Argentina", "Uruguai", "Itália", "Alemanha", "Paraguai"), 2));
        l.add(new Questao("Qual jogador brasileiro foi eleito o melhor do mundo pela FIFA em 2007?",
                Arrays.asList("Ronaldinho Gaúcho", "Robinho", "Kaká", "Neymar", "Ronaldo"), 3));
        l.add(new Questao("Quem é o único jogador a conquistar três Copas do Mundo?",
                Arrays.asList("Pelé", "Garrincha", "Zico", "Romário", "Cafu"), 1));
        l.add(new Questao("Qual clube brasileiro foi campeão mundial de clubes em 2012?",
                Arrays.asList("São Paulo", "Internacional", "Santos", "Palmeiras", "Corinthians"), 5));
        l.add(new Questao("O clássico \"Fla-Flu\" é disputado entre quais times?",
                Arrays.asList("Flamengo e Vasco", "Fluminense e Botafogo", "Flamengo e Fluminense",
                        "Botafogo e Vasco", "Corinthians e Palmeiras"), 3));
        l.add(new Questao("Em qual cidade fica o estádio do Maracanã?",
                Arrays.asList("São Paulo", "Belo Horizonte", "Brasília", "Rio de Janeiro", "Salvador"), 4));
        l.add(new Questao("Qual seleção o Brasil venceu na final da Copa de 2002?",
                Arrays.asList("Alemanha", "Itália", "França", "Argentina", "Inglaterra"), 1));
        l.add(new Questao("Quantas vezes Marta foi eleita a melhor jogadora do mundo pela FIFA?",
                Arrays.asList("3", "4", "5", "6", "7"), 4));
        l.add(new Questao("Qual país sediou a Copa do Mundo de 2014?",
                Arrays.asList("Brasil", "Argentina", "Alemanha", "África do Sul", "Estados Unidos"), 1));
        l.add(new Questao("Qual jogador ficou conhecido como \"Alegria do Povo\"?",
                Arrays.asList("Zico", "Garrincha", "Sócrates", "Jairzinho", "Pelé"), 2));

        return l;
    }
}
