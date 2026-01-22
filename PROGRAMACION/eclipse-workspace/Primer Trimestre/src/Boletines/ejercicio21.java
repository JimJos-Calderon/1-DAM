package Boletines;

import java.util.Scanner;

public class ejercicio21 {
    // pedir 10 numeros, y mostrar al final si se ha introducido alguno negativo
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Introduce el numero: "+i);
            numeros[i] = sc.nextInt();

            if (numeros[i] < 0)
                contador++;

        }
        System.out.println("El numero de negativos es: "+contador);
    }

}
