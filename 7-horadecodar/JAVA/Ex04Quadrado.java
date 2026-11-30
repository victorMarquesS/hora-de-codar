import java.util.Scanner;

public class Ex04Quadrado {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o lado do quadrado:");
        double lado = entrada.nextDouble();

        double area = lado * lado;

        System.out.println("A área do quadrado é " + area);

        entrada.close();
    }
}
