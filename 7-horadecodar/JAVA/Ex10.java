import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double soma = 0;

        for (int i = 1; i <= 4; i++) {
            System.out.println("Informe a " + i + "ª nota:");
            double nota = entrada.nextDouble();
            soma = soma + nota;
        }

        double media = soma / 4;

        System.out.println("A média do semestre é " + media);

        if (media >= 6.0) {
            System.out.println("PARABÉNS! Você foi aprovado!");
        }

        entrada.close();
    }
}
