import java.util.Scanner;

public class Ex04Circulo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o raio do círculo:");
        double raio = entrada.nextDouble();

        double area = Math.PI * raio * raio;

        System.out.println("A área do círculo é " + area);

        entrada.close();
    }
}
