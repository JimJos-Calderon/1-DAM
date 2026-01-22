package Boletines;

import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        int secreto = (int) (1 + Math.random() * 100);
        int numero;
        int contador = 0;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Ingresa un numero entre 1 y 100: ");
            numero = sc.nextInt();
            if (numero > secreto)
                System.out.println("Es menos");
            else if (numero < secreto)
                System.out.println("Es mayor");
            else 
                System.out.println("Adivinaste");
            contador++;
            System.out.println("has utilizado "+contador+ " intentos");
            System.out.println("te quedan "+(8-contador)+ " intentos");
        } while (numero != secreto && contador<8);
        System.out.println("FIN");
    }
}
