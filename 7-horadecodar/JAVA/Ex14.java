import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int aprovados = 0;
        String resposta;

        do {
            double soma = 0;

            for (int i = 1; i <= 6; i++) {
                System.out.println("Informe a " + i + "ª nota:");
                double nota = entrada.nextDouble();
                soma = soma + nota;
            }

            double media = soma / 6;

            System.out.println("A média final é " + media);

            if (media >= 6.5) {
                aprovados++;
            }

            System.out.println("Calcular a média de outro aluno Sim/Não? (S/N)");
            resposta = entrada.next();
        } while (resposta.equalsIgnoreCase("S"));

        System.out.println("Quantidade de alunos aprovados: " + aprovados);

        entrada.close();
    }
}
