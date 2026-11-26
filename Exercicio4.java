import java.util.Scanner;

/*
 * EXERCÍCIO 4 - Cadastro de alunos e médias
 *
 * Em um laço que se repete até o usuário responder "N", o algoritmo lê o
 * nome do aluno, a disciplina e quatro notas, calcula a média e mostra um
 * resumo. O aluno é aprovado se a média for MAIOR que 6; com média igual
 * ou menor que 6, é reprovado.
 *
 * Observação: no exercício 1 a regra é média >= 6. Aqui foi mantido "> 6",
 * como no enunciado. A resposta é lida na variável, sem aspas.
 */
public class Exercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nomeAluno, respostaUsuario, disciplina;
        double nota1, nota2, nota3, nota4, media;

        do {
            System.out.print("Informe o nome do aluno: ");
            nomeAluno = entrada.nextLine();
            System.out.print("Informe a disciplina: ");
            disciplina = entrada.nextLine();

            System.out.println("Informe as 4 notas do aluno (uma por linha): ");
            nota1 = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));
            nota2 = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));
            nota3 = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));
            nota4 = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));

            media = (nota1 + nota2 + nota3 + nota4) / 4;

            System.out.println("\n=========== RESUMO DAS OPERAÇÕES ============");
            System.out.println("Aluno: " + nomeAluno);
            System.out.println("Disciplina: " + disciplina);
            System.out.println("Media: " + media);

            if (media > 6) {
                System.out.println("Aluno aprovado");
            } else {
                System.out.println("\nAluno reprovado!");
            }

            System.out.print("Deseja cadastrar outro aluno? (S/N): ");
            respostaUsuario = entrada.nextLine().trim();
        } while (!respostaUsuario.equalsIgnoreCase("N"));

        System.out.println("Programa encerrado com sucesso!");
        entrada.close();
    }
}
