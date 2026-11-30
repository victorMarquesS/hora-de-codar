public class Ex22 {
    public static void main(String[] args) {
        int numero = 1;

        for (int i = 1; i <= 20; i++) {
            System.out.print("(" + i + ",");

            for (int j = 1; j <= 10; j++) {
                System.out.print(" " + numero);
                numero++;
            }

            System.out.println(")");
        }
    }
}
