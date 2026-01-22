package Arrays;

import java.util.Scanner;

public class Ejercicio3 {
    // Escribre un programa que lea 10 numeros por teclado y que luego los muestre
    // en orden inverso, es decir, el primero que se introdice es el ultimo en
    // mostrarse y viceversa
    public static void main(String[] args) {
        int[] array = new int[10];

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce los numeros");
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }
        System.out.println("invertido:");
        for (int i = 9; i >= 0; i--) {
            System.out.println(array[i]);
        }
        sc.close();
    }
}
