import java.util.Scanner;

public class Ex04Retangulo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe a base do retângulo:");
        double base = entrada.nextDouble();

        System.out.println("Informe a altura do retângulo:");
        double altura = entrada.nextDouble();

        double area = base * altura;

        System.out.println("A área do retângulo é " + area);

        entrada.close();
    }
}
