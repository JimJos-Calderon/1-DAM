package tres;

import java.util.Scanner;

public class ejemplo1 {
    public static void main(String[] args) {
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un entero: ");
        a = sc.nextInt();

        System.out.println("ejemplo de if:");
        if (a == 4) {
            System.out.println("La variable a es igual a 4");
        }
        System.out.println("ejemplo de if else:");
        if (a > 5) {
            System.out.println("La variable a es mayor a 5");
        } else {
            System.out.println("La variable  a es menor que 6, es 5 o menos");

            System.out.println("ejemplo de if elseif else:");

            if (a > 5) {
                System.out.println("La variable a es mayor a 5");
            } else if (a == 5) {
                System.out.println("La variable a es igual a 5");
            } else {
                System.out.println("La variable a es menor que 5");
            }

        } 
        sc.close();
    }// Fin main

}// fin class
