import java.util.Scanner;

public class Ex16 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o número total de eleitores:");
        int eleitores = entrada.nextInt();

        System.out.println("Informe o percentual de votos brancos:");
        double percentualBrancos = entrada.nextDouble();

        System.out.println("Informe o percentual de votos válidos:");
        double percentualValidos = entrada.nextDouble();

        System.out.println("Informe o percentual de votos nulos:");
        double percentualNulos = entrada.nextDouble();

        double brancos = eleitores * percentualBrancos / 100;
        double validos = eleitores * percentualValidos / 100;
        double nulos = eleitores * percentualNulos / 100;

        System.out.printf("Votos brancos: %.0f%n", brancos);
        System.out.printf("Votos válidos: %.0f%n", validos);
        System.out.printf("Votos nulos: %.0f%n", nulos);

        entrada.close();
    }
}
