# QUIZ - Futebol Brasileiro

Projeto da disciplina **Algoritmos e Linguagem de Programação II** (UNIFAN).
Quiz de perguntas e respostas em **Java**, executado no console.

**Aluno:** João Vitor Borges de Medeiros
**Professor:** Brenno

## Como funciona

- Exibe um cabeçalho com faculdade, aluno, professor e tema.
- Apresenta 15 questões de múltipla escolha (5 alternativas cada).
- Valida a entrada: só aceita números dentro das alternativas.
- No final mostra os acertos, a porcentagem (2 casas decimais) e uma mensagem de agradecimento.

## Arquivos

| Arquivo | Função |
|---|---|
| `Main.java` | Execução do programa e interação com o usuário |
| `Questao.java` | Classe com enunciado, alternativas e resposta correta |
| `Cabecalho.java` | Exibe o cabeçalho do quiz |

## Como executar

Requer o JDK instalado.

```
javac -encoding UTF-8 *.java
java Main
```
