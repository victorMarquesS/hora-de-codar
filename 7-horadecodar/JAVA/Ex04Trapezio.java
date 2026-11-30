import java.util.Scanner;

public class Ex04Trapezio {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe a base maior do trapézio:");
        double baseMaior = entrada.nextDouble();

        System.out.println("Informe a base menor do trapézio:");
        double baseMenor = entrada.nextDouble();

        System.out.println("Informe a altura do trapézio:");
        double altura = entrada.nextDouble();

        double area = ((baseMaior + baseMenor) * altura) / 2;

        System.out.println("A área do trapézio é " + area);

        entrada.close();
    }
}
