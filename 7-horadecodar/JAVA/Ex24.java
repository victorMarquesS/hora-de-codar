import java.util.Scanner;

public class Ex24 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe o número de horas trabalhadas no mês:");
        double horas = entrada.nextDouble();

        System.out.println("Informe o salário por hora:");
        double salarioHora = entrada.nextDouble();

        double horasNormais = 40 * 4;
        double salarioTotal;

        if (horas > horasNormais) {
            double horasExtras = horas - horasNormais;
            salarioTotal = horasNormais * salarioHora + horasExtras * salarioHora * 1.5;
        } else {
            salarioTotal = horas * salarioHora;
        }

        System.out.printf("O salário total é R$ %.2f%n", salarioTotal);

        entrada.close();
    }
}
