import java.util.Scanner;

public class Ex20 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o nome do produto:");
        String produto = entrada.nextLine();

        System.out.println("Informe a quantidade adquirida:");
        int quantidade = entrada.nextInt();

        System.out.println("Informe o preço unitário:");
        double preco = entrada.nextDouble();

        double valorVenda = quantidade * preco;
        int percentualDesconto;

        if (quantidade <= 5) {
            percentualDesconto = 2;
        } else if (quantidade <= 10) {
            percentualDesconto = 3;
        } else {
            percentualDesconto = 5;
        }

        double desconto = valorVenda * percentualDesconto / 100;
        double imposto = valorVenda * 0.20;
        double total = valorVenda - desconto;

        System.out.println("\n========== NOTA FISCAL ==========");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Preço unitário: R$ %.2f%n", preco);
        System.out.println("---------------------------------");
        System.out.printf("Valor da venda: R$ %.2f%n", valorVenda);
        System.out.printf("Desconto (%d%%): R$ %.2f%n", percentualDesconto, desconto);
        System.out.printf("Imposto (20%%): R$ %.2f%n", imposto);
        System.out.println("---------------------------------");
        System.out.printf("Total a pagar: R$ %.2f%n", total);
        System.out.println("=================================");

        entrada.close();
    }
}
