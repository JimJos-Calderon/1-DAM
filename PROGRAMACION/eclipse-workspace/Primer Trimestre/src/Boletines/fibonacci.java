package Boletines;

import java.util.Scanner;

public class fibonacci {
    public static int fiborecur(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;

        return fiborecur(n - 1) + fiborecur(n - 2);

    }

    public static void main(String[] args) {

        int cero = 0, uno = 1;

        int cuantos = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Cuantos terminos quieres: ");
        cuantos = sc.nextInt();
        System.out.println("El termino Fibonacci (0) es:" + cero);
        System.out.println("El termino Fibonacci (1) es:" + uno);
        System.out.println("Que sumados son:");
        for (int i = 0; i < cuantos - 1; i++) {
            int siguiente = cero + uno;
            System.out.println(" El termino es Fibonacci: (" + (i + 2) + ") es: " + siguiente);
            cero = uno;
            uno = siguiente;

        }
        System.out.println("El termino  " + cuantos + " es " + fiborecur(cuantos));
    }
}
