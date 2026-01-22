package Boletines;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class ejercicio22 {
    public static void main(String[] args) {
    // Pedir 5 calificaciones de alumnos y decir al final si hay 
    // algun suspenso

    Scanner sc = new Scanner(System.in);
        int sus = 0;
        int[] notas = new int[5];

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Introduce la nota: "+i);
            notas[i] = sc.nextInt();
            if (notas[i]<5)
            sus++;
    }

    System.out.println(Arrays.toString(notas));
    System.out.println("El numero de suspenso es: "+sus);
}
}