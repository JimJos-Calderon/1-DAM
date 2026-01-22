package Boletines;

import java.util.Scanner;

// pedir un numero y calcular su factorial
public class ejercicio12 {
    // factorial de un numero entero
    // factorial del numero 0 es 1
    public static int factorial(int numero) {

        int factorial = 1;
        for (int k = numero; k >= 1; k--) {
            // System.out.println("multiplico por: "+k);
            factorial *= k;
            // System.out.println("de momento: "+factorial);
        }
        return factorial;
    }

    public static int whileFac(int numero) {

        int factorial = 1;
        while (numero > 1) {
            factorial *= numero;
            numero--;

        }
        return factorial;
    }

    public static int factorial2(int numero) {
        if (numero == 1)
            return 1;
        else
            // devuelvo una llamada a si mismo pero mas sencilla
            return numero * factorial2(numero - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        System.out.println("Dame un entero:");
        numero = sc.nextInt();
        System.out.println("El factorial de " + numero + " es " + factorial(numero));
        System.out.println("2º El factorial de " + numero + " es " + whileFac(numero));
        System.out.println("3º El factorial de " + numero + " es " + factorial2(numero));

    }
}
