package tres;

import java.util.Scanner;

public class DecimalABinario {
    public static int filtraNumero() {

        int n = 0;

        Scanner sc = new Scanner(System.in);

        do {

            System.out.println("Introduce un numero decimal: ");
            System.out.println("Por encima de 0 y por debajo de 256");
            n = sc.nextInt();

        } while (n >= 256 || n <= 0);

        return n;

    }

    public static void resultado() {
        System.out.println("convertido a binario es: " + decimalABinario(filtraNumero()));

    }

    public static String decimalABinario(int n) {
        String con = "";
        while (n > 0) {
            if (n % 2 == 0) {
                con += "0";
            } else {
                con += "1";
            }
            System.out.println(con);
            n /= 2;
        }
        return ponZeros(daleLaVuelta(con));
    }

    public static String ponZeros(String cad) {
        String zeros = cad;
        int pos = zeros.length();
        for (int j=0; j<8-pos;j++)
        zeros="0"+zeros;
        return zeros;
    }

    public static String daleLaVuelta(String cad) {
        String original = cad;
        String inversa = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            inversa += original.charAt(i);
        }
        return inversa;
    }

    public static void main(String[] args) {
        resultado();

    }
}
