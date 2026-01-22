package cadenas;

import java.util.Scanner;

public class esCapicua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        int numero = Integer.parseInt(sc.nextLine());

        StringBuilder builder = new StringBuilder(String.valueOf(numero));
        String rev = builder.reverse().toString();
        int rever = Integer.parseInt(rev);
        if (rever == numero) {
            System.out.println(numero + " es Capicua");

        } else
            System.out.println(numero + " NO es CAPICUA");


            sc.close();
    }

}
