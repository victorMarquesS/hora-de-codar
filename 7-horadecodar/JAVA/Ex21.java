import java.time.Year;
import java.util.Scanner;

public class Ex21 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int anoAtual = Year.now().getValue();

        System.out.println("Informe o código do empregado:");
        int codigo = entrada.nextInt();

        System.out.println("Informe o ano de nascimento:");
        int anoNascimento = entrada.nextInt();

        System.out.println("Informe o ano de ingresso na empresa:");
        int anoIngresso = entrada.nextInt();

        int idade = anoAtual - anoNascimento;
        int tempoTrabalho = anoAtual - anoIngresso;

        System.out.println("Empregado: " + codigo);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Tempo de trabalho: " + tempoTrabalho + " anos");

        if (idade >= 65 || tempoTrabalho >= 30 || (idade >= 60 && tempoTrabalho >= 25)) {
            System.out.println("Requerer aposentadoria");
        } else {
            System.out.println("Não requerer");
        }

        entrada.close();
    }
}
