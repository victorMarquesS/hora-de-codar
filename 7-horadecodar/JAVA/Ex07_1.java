import java.util.Arrays;
import java.util.Scanner;

public class Ex07_1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double[] valores = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Informe o " + (i + 1) + "º valor:");
            valores[i] = entrada.nextDouble();
        }

        Arrays.sort(valores);

        double soma = valores[4] + valores[3];

        System.out.println("A soma dos 2 maiores é " + soma);

        entrada.close();
    }
}
