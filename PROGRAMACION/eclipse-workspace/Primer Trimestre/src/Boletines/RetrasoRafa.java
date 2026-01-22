package Boletines;

import java.util.Scanner;

public class RetrasoRafa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int contPos = 0;
        int contNeg = 0;
        int sumaPos = 0;
        int sumaNeg = 0;

        do {
            System.out.println("Introduce número positivo para chekiarle: ");
            n = sc.nextInt();
            if (n > 0) {

                System.out.println("El número " + n + " es positivo");
                contPos++;
                sumaPos += n;
            }
            if (n < 0) {

                System.out.println("El número " + n + " es negativo");
                contNeg++;
                sumaNeg += n;
            }

        } while (n != 0);

        System.out.println("Deicalogue.");

        System.out.println("Aparecieron " + contPos + " números positivos");
        System.out.println("Aparecieron " + contNeg + " números negativos");
        System.out.println("La suma de positivos es: " + sumaPos);
        System.out.println("La suma de negativos es: " + sumaNeg);
        System.out.println("La media de los positivos es: " + (double) sumaPos / contPos);
        System.out.println("La media de los negativos es: " + (double) sumaNeg / contNeg);

    }// fin main
}// fin
