import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o primeiro valor:");
        double a = entrada.nextDouble();

        System.out.println("Informe o segundo valor:");
        double b = entrada.nextDouble();

        System.out.println("Informe o terceiro valor:");
        double c = entrada.nextDouble();

        double soma;

        if (a < b && a < c) {
            soma = b + c;
        } else if (b < c) {
            soma = a + c;
        } else {
            soma = a + b;
        }

        System.out.println("A soma dos 2 maiores é " + soma);

        entrada.close();
    }
}
