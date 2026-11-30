import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o primeiro número inteiro:");
        int primeiro = entrada.nextInt();

        System.out.println("Informe o segundo número inteiro (maior que o primeiro):");
        int segundo = entrada.nextInt();

        double soma = 0;
        int quantidade = 0;

        for (int i = primeiro; i <= segundo; i++) {
            soma = soma + i;
            quantidade++;
        }

        double media = soma / quantidade;

        System.out.println("A média é " + media);

        entrada.close();
    }
}
