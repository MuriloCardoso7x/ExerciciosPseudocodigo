import java.util.Scanner;

/*
 * EXERCÍCIO 5 - Registro de várias vendas de um produto
 *
 * O algoritmo lê o nome do produto, o estoque inicial e quantas vendas
 * serão registradas. Para cada venda, lê a quantidade desejada: se for
 * positiva e houver estoque, subtrai do estoque e mostra o restante;
 * senão, informa que a venda não pode ser feita. Ao final, confirma o
 * encerramento do registro.
 *
 * Correção: a variável de controle foi padronizada como varControle
 * (o original declarava varControle e usava varCon).
 */
public class Exercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nomeProduto;
        int quantEstoque, quantVendas, quantVendida, varControle;

        System.out.print("Digite o nome do produto: ");
        nomeProduto = entrada.nextLine();
        System.out.print("Digite a quantidade em estoque: ");
        quantEstoque = Integer.parseInt(entrada.nextLine().trim());
        System.out.print("Quantas vendas quer registrar?: ");
        quantVendas = Integer.parseInt(entrada.nextLine().trim());

        for (varControle = 1; varControle <= quantVendas; varControle++) {
            System.out.println("\n========== VENDA " + varControle + " ==========");
            System.out.print("Digite a quantidade que deseja vender: ");
            quantVendida = Integer.parseInt(entrada.nextLine().trim());

            if (quantVendida > 0 && quantEstoque >= quantVendida) {
                quantEstoque = quantEstoque - quantVendida;
                System.out.println("Produto vendido: " + nomeProduto);
                System.out.println("Estoque restante: " + quantEstoque);
            } else {
                System.out.println("Não é possível realizar a venda!");
                System.out.println("Falta de estoque!");
                System.out.println("Estoque disponível: " + quantEstoque);
            }
        }

        System.out.println("Registro de vendas finalizado com sucesso!");
        entrada.close();
    }
}
