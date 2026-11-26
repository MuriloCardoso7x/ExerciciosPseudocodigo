import java.util.Scanner;

/*
 * EXERCÍCIO 2 - Consumo de água por setor
 *
 * O algoritmo pergunta quantos setores serão analisados. Para cada um,
 * lê o nome, a quantidade de pessoas e o consumo de água em litros,
 * calcula o consumo médio por pessoa e mostra um resumo.
 * Se a média for >= 50 litros, exibe "Consumo adequado"; senão,
 * "Atenção: consumo elevado".
 *
 * Observações:
 * - A condição foi mantida como no enunciado, mas parece invertida:
 *   o esperado seria considerar elevado o consumo MAIOR.
 * - O contador agora é incrementado dentro do laço (no original o laço
 *   nunca terminaria).
 * - A quantidade de pessoas virou int e deve ser maior que zero.
 */
public class Exercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double consumo, media;
        int contador = 0, quantSetores, quantPessoas;
        String nomeSetor;

        System.out.print("Informe o número de setores: ");
        quantSetores = Integer.parseInt(entrada.nextLine().trim());

        while (contador < quantSetores) {
            System.out.print("Digite o nome do setor: ");
            nomeSetor = entrada.nextLine();

            do {
                System.out.print("Informe a quantidade de pessoas: ");
                quantPessoas = Integer.parseInt(entrada.nextLine().trim());
            } while (quantPessoas <= 0);

            System.out.print("Informe o consumo de água em litros: ");
            consumo = Double.parseDouble(entrada.nextLine().trim().replace(",", "."));

            media = consumo / quantPessoas;

            System.out.println("Nome do setor: " + nomeSetor);
            System.out.println("Quantidade de pessoas: " + quantPessoas);
            System.out.println("Consumo: " + consumo + " Litros");
            System.out.println("Consumo médio por pessoa: " + media + " Litros");

            if (media >= 50) {
                System.out.println("Consumo adequado");
            } else {
                System.out.println("Atenção: consumo elevado");
            }

            contador++;
        }

        entrada.close();
    }
}
