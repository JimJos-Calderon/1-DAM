package Boletines;

import java.util.Scanner;

public class boletin1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        do {
            System.out.println("Introduce un entero positivo (negativo finaliza el bucle): ");
            n = sc.nextInt();
            if (n>0){
                System.out.println("El cuadrado de " + n + " es " + n * n);
            }
        } while (n >= 0);
        System.out.println("Fin");
    }

}// fin
