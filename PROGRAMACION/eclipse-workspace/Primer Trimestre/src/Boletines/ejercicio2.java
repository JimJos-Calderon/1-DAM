package Boletines;

import java.util.Scanner;

public class ejercicio2 {
    // Leer un numero e indicar si es positivo o negativo. El proceso se repetira
    // hasta que se introduzca un 0

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int positivos = 0;
        int negativos = 0;
        int sumapos = 0;
        int sumaneg = 0;

        do {
            System.out.println("Introduce un entero  (0 finaliza el bucle): ");
            n = sc.nextInt();
            if (n > 0) {
                System.out.println("el numero: " + n + " es positivo");
                positivos++;
                sumapos += n;

            }
            if (n < 0) {
                System.out.println("el numero: " + n + " es negativo");
                negativos++;
                sumaneg += n;

            }
        } while (n != 0);
        System.out.println("Los numeros positivos son: " + positivos);
        System.out.println("la suma de positivos es: " + sumapos);

        System.out.println("La media aritmetica de positivos es: " + (double) sumapos / positivos);
        System.out.println("Los numeros negativos son: " + negativos);
        System.out.println("La suma de negativos es: " + sumaneg);
        System.out.println("La media aritmetica de negativos es: " + (double) sumaneg / negativos);
        System.out.println("Fin.");
    }
}
