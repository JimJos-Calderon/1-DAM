package Boletines;

import java.util.Scanner;

public class boletin1b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int contador= 0;
        do {
            System.out.println("Introduce un entero positivo (negativo finaliza el bucle): ");
            n = sc.nextInt();
            if (n>0){
                System.out.println("El cuadrado de " + n + " es " + n * n);
                contador++;
            }
        } while (n >= 0);
        System.out.println("Fin");
        System.out.println("Las veces que has hecho el cuadrado es de: "+contador);
    }

}// fin
