import java.util.Scanner;

public class Ex06_1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o primeiro valor:");
        double a = entrada.nextDouble();

        System.out.println("Informe o segundo valor:");
        double b = entrada.nextDouble();

        System.out.println("Informe o terceiro valor:");
        double c = entrada.nextDouble();

        System.out.println("Informe o quarto valor:");
        double d = entrada.nextDouble();

        double maior = a;

        if (b > maior) {
            maior = b;
        }
        if (c > maior) {
            maior = c;
        }
        if (d > maior) {
            maior = d;
        }

        System.out.println("O maior valor é " + maior);

        entrada.close();
    }
}
