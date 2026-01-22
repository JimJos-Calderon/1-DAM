package practicas;
// Ejercicio 3

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

// Escribe un programa que lea 10 números por teclado y que luego los muestre
// en orden inverso, es decir, el primero que se introduce es el último en mostrarse
// y viceversa.

public class Practica3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] num = new int[10];

        Random random = new Random();

        for (int i = 0; i < num.length; i++) {
            num[i] = 1 + random.nextInt(50);

        }

        System.out.println("Estado del array antes de darle la vuelta: \n"
                + Arrays.toString(num));

        StringBuilder builder = new StringBuilder(String.valueOf(num));
        String reverse = builder.reverse().toString();
        int reverso = Integer.parseInt(reverse);
        System.out.println(reverso);

    }
}
