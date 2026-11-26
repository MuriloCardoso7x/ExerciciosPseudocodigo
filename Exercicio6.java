import java.util.Scanner;

/*
 * EXERCÍCIO 6 - Empréstimos de livros
 *
 * O algoritmo lê o nome do livro, a quantidade de exemplares e quantos
 * empréstimos serão registrados. Para cada empréstimo, lê a quantidade
 * solicitada: se for positiva e houver exemplares suficientes, subtrai do
 * total e mostra o restante; senão, informa que o empréstimo não pode ser
 * feito. Ao final, exibe o total de exemplares restantes.
 */
public class Exercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nomeLivro;
        int quantExemplares, quantEmprestimos, quantSolicitada, varCn;

        System.out.print("Digite o nome do livro: ");
        nomeLivro = entrada.nextLine();
        System.out.print("Digite a quantidade de exemplares a registrar: ");
        quantExemplares = Integer.parseInt(entrada.nextLine().trim());
        System.out.print("Quantos empréstimos quer registrar?: ");
        quantEmprestimos = Integer.parseInt(entrada.nextLine().trim());

        for (varCn = 1; varCn <= quantEmprestimos; varCn++) {
            System.out.println("\n========= Empréstimo " + varCn + " ==========");
            System.out.print("Quantos exemplares você quer?: ");
            quantSolicitada = Integer.parseInt(entrada.nextLine().trim());

            if (quantSolicitada > 0 && quantExemplares >= quantSolicitada) {
                quantExemplares = quantExemplares - quantSolicitada;
                System.out.println("Livro emprestado: " + nomeLivro);
                System.out.println("Quantidade de exemplares restantes: " + quantExemplares);
            } else {
                System.out.println("Não é possível realizar o empréstimo!");
                System.out.println("Falta de exemplares!");
                System.out.println("Exemplares disponível: " + quantExemplares);
            }
        }

        System.out.println("Registro de empréstimos finalizado com sucesso!");
        System.out.println("Total de exemplares restantes: " + quantExemplares);
        entrada.close();
    }
}
