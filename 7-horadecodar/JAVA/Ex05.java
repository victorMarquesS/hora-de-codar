import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe um valor:");
        double valor = entrada.nextDouble();

        if (valor > 0) {
            System.out.println("O valor é positivo");
        } else if (valor < 0) {
            System.out.println("O valor é negativo");
        } else {
            System.out.println("O valor é neutro");
        }

        entrada.close();
    }
}
