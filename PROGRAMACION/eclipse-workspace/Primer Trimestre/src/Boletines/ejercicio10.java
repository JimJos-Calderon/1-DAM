package Boletines;

import java.util.Scanner;

// pedir 15 numeros y ecribir la suma total
public class ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int n = 0;
        for (int i = 0; i < 15; i++) {
            System.out.println("Dame un numero: ");
            n = sc.nextInt();
            suma += n;
        }
        System.out.println("La suma de numeros introducida es: " + suma);
    }

}
