import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o primeiro valor:");
        double primeiro = entrada.nextDouble();

        System.out.println("Informe o segundo valor:");
        double segundo = entrada.nextDouble();

        while (segundo <= 0) {
            System.out.println("Valor inválido. Informe um valor maior que zero:");
            segundo = entrada.nextDouble();
        }

        double resultado = primeiro / segundo;

        System.out.println("O resultado da divisão é " + resultado);

        entrada.close();
    }
}
