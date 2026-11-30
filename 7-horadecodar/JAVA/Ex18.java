import java.util.Scanner;

public class Ex18 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double salarioFixo = 5000.00;

        System.out.println("Informe o número de carros vendidos:");
        int carros = entrada.nextInt();

        System.out.println("Informe a comissão fixa por carro vendido:");
        double comissao = entrada.nextDouble();

        double totalVendas = 0;

        for (int i = 1; i <= carros; i++) {
            System.out.println("Informe o valor da " + i + "ª venda:");
            double venda = entrada.nextDouble();
            totalVendas = totalVendas + venda;

            System.out.printf("Venda %d: R$ %.2f | Comissão: R$ %.2f | 5%% da venda: R$ %.2f%n", i, venda, comissao, venda * 0.05);
        }

        double totalComissao = carros * comissao;
        double percentual = totalVendas * 0.05;
        double salarioFinal = salarioFixo + totalComissao + percentual;

        System.out.printf("Total das vendas: R$ %.2f%n", totalVendas);
        System.out.printf("Salário fixo: R$ %.2f%n", salarioFixo);
        System.out.printf("Total de comissão: R$ %.2f%n", totalComissao);
        System.out.printf("5%% das vendas: R$ %.2f%n", percentual);
        System.out.printf("Salário final: R$ %.2f%n", salarioFinal);

        entrada.close();
    }
}
