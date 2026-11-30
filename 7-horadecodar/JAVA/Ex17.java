import java.util.Scanner;

public class Ex17 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o custo de fábrica do carro:");
        double custoFabrica = entrada.nextDouble();

        double distribuidor = custoFabrica * 0.28;
        double impostos = custoFabrica * 0.45;
        double custoFinal = custoFabrica + distribuidor + impostos;

        System.out.printf("O custo final ao consumidor é R$ %.2f%n", custoFinal);

        entrada.close();
    }
}
