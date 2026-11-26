import java.util.Scanner;

/*
 * EXERCÍCIO 3 - Controle de vendas e estoque
 *
 * Em um laço que se repete até o usuário responder "N", o algoritmo lê o
 * nome do produto, a quantidade em estoque e a quantidade vendida.
 * Se a quantidade vendida for positiva e não ultrapassar o estoque,
 * mostra o produto e o estoque restante; caso contrário, avisa que o
 * estoque é insuficiente ou a quantidade é inválida.
 *
 * Correções: nomeProduto foi declarado como texto (o original declarava
 * nomeAluno como real) e a resposta é lida na variável, sem aspas.
 */
public class Exercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nomeProduto, respostaUsuario;
        int quantEstoque, quantVendidos, quantRestante;

        do {
            System.out.print("Informe o nome do produto: ");
            nomeProduto = entrada.nextLine();
            System.out.print("Informe a quantidade em estoque: ");
            quantEstoque = Integer.parseInt(entrada.nextLine().trim());
            System.out.print("Informe a quantidade de produtos vendidos: ");
            quantVendidos = Integer.parseInt(entrada.nextLine().trim());

            if (quantEstoque >= quantVendidos && quantVendidos > 0) {
                quantRestante = quantEstoque - quantVendidos;
                System.out.println("\n=========== RESUMO DAS OPERAÇÕES ============");
                System.out.println("Produto: " + nomeProduto);
                System.out.println("Quantidade restante em estoque: " + quantRestante);
            } else {
                System.out.println("\nEstoque insuficiente ou quantidade inválida!");
            }

            System.out.print("Deseja registrar outra venda? (S/N): ");
            respostaUsuario = entrada.nextLine().trim();
        } while (!respostaUsuario.equalsIgnoreCase("N"));

        System.out.println("Programa encerrado com sucesso!");
        entrada.close();
    }
}
