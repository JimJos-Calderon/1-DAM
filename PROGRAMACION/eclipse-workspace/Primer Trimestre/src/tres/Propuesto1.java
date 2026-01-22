package tres;

import java.util.Scanner;

public class Propuesto1 {
    // Realiza un programa con tres variables de tipo entero a, b y c.
    // El programa debera mostrar por pantalla el valor menor y mayor.
    public static void main(String[] args) {
        int a = 0, b = 0, c = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame a: ");
        a = sc.nextInt();
        System.out.println("Dame b: ");
        b = sc.nextInt();
        System.out.println("Dame c: ");
        c = sc.nextInt();

        // codigo para encontrar el mayor y menor
        if (a > b) {
            if (a > c) {
                if (b > c) {
                    // caso uno a > b > c
                    System.out.println("mayor: " + a);
                    System.out.println("menor: " + c);
                } else {
                    // caso dos a > c > b
                    System.out.println("mayor: " + a);
                    System.out.println("menor: " + b);
                }
            } else { // c>a
                if (b > c) {
                    // caso tres b > c > a
                    System.out.println("mayor: " + b);
                    System.out.println("menor: " + a);
                } else {// c>b
                        // caso cuatro c > a >b
                    System.out.println("mayor: " + c);
                    System.out.println("menor: " + b);
                }
            }
        } else { // b>a
            if (a > c) {
                if (b > c) {
                    // caso cinco b > a >c
                    System.out.println("mayor: " + b);
                    System.out.println("menor: " + c);
                } else { // c>b
                         // caso seis c> b > a
                    System.out.println("mayor: " + c);
                    System.out.println("menor: " + a);
                }
            } 

        }
        sc.close();
    }

}
