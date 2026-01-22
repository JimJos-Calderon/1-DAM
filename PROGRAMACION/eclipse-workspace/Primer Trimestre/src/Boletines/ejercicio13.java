package Boletines;

import java.util.Scanner;

public class ejercicio13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;
        int conpos = 0, conneg = 0, zero = 0;
        int sumpos = 0, sumneg = 0;
        for (int i = 0; i < 10; i++) {
            System.out.println("Introduce un entero: ");
            n = sc.nextInt();
            if (n > 0) {
                System.out.println("Es positivo:");
                conpos++;
                sumpos += n;
            } else if (n == 0) {
                System.out.println("Es cero");
                zero++;
            } else {
                System.out.println("Es negativo");
                conneg++;
                sumneg += n;
            } // fin else
        } // fin for
        if (conpos > 0) {
            System.out.println("La media de los positivos es: " + (double) sumpos / conpos);
        }
        if (conneg > 0) {
            System.out.println("La media de los negativos es: " + (double) sumneg / conneg);
        }
        System.out.println("El numero de ceros es: " + zero);

    }
}
