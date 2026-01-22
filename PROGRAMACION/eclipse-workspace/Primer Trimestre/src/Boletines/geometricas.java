package Boletines;

import java.util.Scanner;

public class geometricas {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int inicial;
        int razon;

        System.out.println("Termino inicial: ");
        inicial = sc.nextInt();

        System.out.println("Razon: ");
        razon = sc.nextInt();
        System.out.println("Cuantos terminos: ");
        int cuantos = sc.nextInt();
        int suma = 0;
        int termino = inicial;
        for (int i = 0; i < cuantos; i++) {
            System.out.println("termino " + i + " es: " + termino);
            suma+=termino;
            // System.out.println("suma parcial: "+suma);
            termino *= razon;
        }
        System.out.println("la suma de los terminos da: "+suma);
    }


}
