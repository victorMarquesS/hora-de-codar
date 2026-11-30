import java.util.Scanner;

public class Ex19 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o lado A:");
        double a = entrada.nextDouble();

        System.out.println("Informe o lado B:");
        double b = entrada.nextDouble();

        System.out.println("Informe o lado C:");
        double c = entrada.nextDouble();

        if (a < b + c && b < a + c && c < a + b) {
            System.out.println("Os valores formam um triângulo");
        } else {
            System.out.println("Os valores não formam um triângulo");
        }

        entrada.close();
    }
}
