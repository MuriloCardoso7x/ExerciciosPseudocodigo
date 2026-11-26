import java.util.Scanner;

/*
 * EXERCÍCIO 1 - Média de alunos
 *
 * O algoritmo pergunta quantos alunos serão cadastrados. Para cada um,
 * lê o nome, a disciplina e quatro notas, calcula a média aritmética,
 * mostra os dados e informa se o aluno foi aprovado (média >= 6)
 * ou reprovado.
 *
 * Correção em relação ao pseudocódigo: o contador agora começa em 0 e é
 * incrementado dentro do laço. No original, o laço nunca terminaria.
 */
public class Exercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double nota1, nota2, nota3, nota4, media;
        int contador = 0, quantAlunos;
        String nomeAluno, disciplina;

        System.out.print("Informe a quantidade de alunos: ");
        quantAlunos = Integer.parseInt(entrada.nextLine().trim());

        while (contador < quantAlunos) {
            System.out.print("Digite o nome do aluno: ");
            nomeAluno = entrada.nextLine();
            System.out.print("Informe uma disciplina: ");
            disciplina = entrada.nextLine();

            System.out.println("Digite as notas do aluno (uma por linha): ");
            nota1 = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));
            nota2 = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));
            nota3 = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));
            nota4 = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));

            media = (nota1 + nota2 + nota3 + nota4) / 4;

            System.out.println("Nome do aluno: " + nomeAluno);
            System.out.println("Disciplina: " + disciplina);
            System.out.println("Média: " + media);

            if (media >= 6) {
                System.out.println("Aluno aprovado");
            } else {
                System.out.println("Aluno reprovado");
            }

            contador++;
        }

        entrada.close();
    }
}
