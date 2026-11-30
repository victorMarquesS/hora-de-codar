import java.util.Scanner;

public class Ex25 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] valores = new String[12];

        for (int i = 0; i < 12; i++) {
            System.out.println("Informe o " + (i + 1) + "º valor:");
            valores[i] = entrada.next();
        }

        for (int i = 0; i < 6; i++) {
            String auxiliar = valores[i];
            valores[i] = valores[11 - i];
            valores[11 - i] = auxiliar;
        }

        System.out.println("Saída 1:");
        System.out.println(String.join(", ", valores));

        String numeros = "";
        String letras = "";

        for (int i = 0; i < 12; i++) {
            if (Character.isDigit(valores[i].charAt(0))) {
                if (!numeros.equals("")) {
                    numeros = numeros + ", ";
                }
                numeros = numeros + valores[i];
            } else {
                if (!letras.equals("")) {
                    letras = letras + ", ";
                }
                letras = letras + valores[i];
            }
        }

        System.out.println("Saída 2:");
        System.out.println(numeros + " - " + letras);

        entrada.close();
    }
}
