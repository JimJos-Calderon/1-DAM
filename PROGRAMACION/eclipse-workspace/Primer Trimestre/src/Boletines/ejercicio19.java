package Boletines;

import java.util.Scanner;

public class ejercicio19 {
    // 19 Dadas 10 notas, escribir la cantidad de alumnos aprobados, condicionados
    // (=4) y suspensos.
    public static void main(String[] args) {

        int apr = 0, sus = 0, con = 0;

        Scanner sc = new Scanner(System.in);
        int[] notas = new int[10];

        // pedir notas
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Dame la nota: " + i);
            notas[i] = sc.nextInt();
        }
        // ver
        for (int i = 0; i < notas.length; i++) {
            System.out.println("La nota: " + i + " es: " + notas[i]);
            if (notas[i] >= 5)
                apr++;

            else if (notas[i] >= 4)
                con++;

            else
                sus++;
        }//for
        System.out.println("Aprobados "+apr);
        System.out.println("condicionados "+con);
        System.out.println("suspenso "+sus);
    }
}
