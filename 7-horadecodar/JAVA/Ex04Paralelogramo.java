import java.util.Scanner;

public class Ex04Paralelogramo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe a base do paralelogramo:");
        double base = entrada.nextDouble();

        System.out.println("Informe a altura do paralelogramo:");
        double altura = entrada.nextDouble();

        double area = base * altura;

        System.out.println("A área do paralelogramo é " + area);

        entrada.close();
    }
}
