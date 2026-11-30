import java.util.Scanner;

public class Ex04Losango {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe a diagonal maior do losango:");
        double diagonalMaior = entrada.nextDouble();

        System.out.println("Informe a diagonal menor do losango:");
        double diagonalMenor = entrada.nextDouble();

        double area = (diagonalMaior * diagonalMenor) / 2;

        System.out.println("A área do losango é " + area);

        entrada.close();
    }
}
