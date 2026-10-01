import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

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

        double porcentagem = (acertos * 100.0) / questoes.size();

        System.out.println("\n==================== RESULTADO ====================");
        System.out.println("Acertos: " + acertos + " de " + questoes.size());
        System.out.printf("Aproveitamento: %.2f%%%n", porcentagem);
        System.out.println("Obrigado por participar do Quiz!");
        System.out.println("===================================================");

        sc.close();
    }

    // Lê a resposta e repete até ser um número válido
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
                // cai na mensagem abaixo
            }
            System.out.println("Opção inválida, tente novamente.");
        }
    }

    // Cria as 15 questões do quiz (5 alternativas cada)
    private static List<Questao> criarQuestoes() {
        List<Questao> l = new ArrayList<>();

        l.add(new Questao("Quantas Copas do Mundo a seleção brasileira já conquistou?",
                Arrays.asList("3", "4", "5", "6", "7"), 3));
        l.add(new Questao("Em que ano o Brasil conquistou o tetracampeonato mundial?",
                Arrays.asList("1982", "1990", "1994", "1998", "2002"), 3));
        l.add(new Questao("Qual jogador é conhecido como \"Fenômeno\"?",
                Arrays.asList("Ronaldo", "Romário", "Rivaldo", "Adriano", "Edmundo"), 1));
        l.add(new Questao("Qual foi o placar da semifinal Brasil x Alemanha na Copa de 2014?",
                Arrays.asList("1 x 7", "0 x 3", "2 x 2", "1 x 3", "0 x 1"), 1));
        l.add(new Questao("Qual clube é conhecido pelo apelido \"Mengão\"?",
                Arrays.asList("Flamengo", "Fluminense", "Vasco", "Botafogo", "Santos"), 1));
        l.add(new Questao("Qual seleção venceu o Brasil na final da Copa de 1950 (o \"Maracanazo\")?",
                Arrays.asList("Argentina", "Uruguai", "Itália", "Alemanha", "Paraguai"), 2));
        l.add(new Questao("Qual jogador brasileiro foi eleito o melhor do mundo pela FIFA em 2007?",
                Arrays.asList("Kaká", "Ronaldinho Gaúcho", "Robinho", "Neymar", "Ronaldo"), 1));
        l.add(new Questao("Quem é o único jogador a conquistar três Copas do Mundo?",
                Arrays.asList("Garrincha", "Pelé", "Zico", "Romário", "Cafu"), 2));
        l.add(new Questao("Qual clube brasileiro foi campeão mundial de clubes em 2012?",
                Arrays.asList("Corinthians", "São Paulo", "Internacional", "Santos", "Palmeiras"), 1));
        l.add(new Questao("O clássico \"Fla-Flu\" é disputado entre quais times?",
                Arrays.asList("Flamengo e Fluminense", "Flamengo e Vasco", "Fluminense e Botafogo",
                        "Botafogo e Vasco", "Corinthians e Palmeiras"), 1));
        l.add(new Questao("Em qual cidade fica o estádio do Maracanã?",
                Arrays.asList("São Paulo", "Rio de Janeiro", "Belo Horizonte", "Brasília", "Salvador"), 2));
        l.add(new Questao("Qual seleção o Brasil venceu na final da Copa de 2002?",
                Arrays.asList("Alemanha", "Itália", "França", "Argentina", "Inglaterra"), 1));
        l.add(new Questao("Quantas vezes Marta foi eleita a melhor jogadora do mundo pela FIFA?",
                Arrays.asList("3", "4", "5", "6", "7"), 4));
        l.add(new Questao("Qual país sediou a Copa do Mundo de 2014?",
                Arrays.asList("Argentina", "Brasil", "Alemanha", "África do Sul", "Estados Unidos"), 2));
        l.add(new Questao("Qual jogador ficou conhecido como \"Alegria do Povo\"?",
                Arrays.asList("Garrincha", "Zico", "Sócrates", "Jairzinho", "Pelé"), 1));

        return l;
    }
}
