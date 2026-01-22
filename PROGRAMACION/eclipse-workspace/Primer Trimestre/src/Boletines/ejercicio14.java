package Boletines;

import java.util.Scanner;

// pedir 10 sueldos. 
// mostrar su suma y cuantos hay mayores de 1000€
public class ejercicio14 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double n;
        int masmil = 0;
        double suma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Dime tu sueldo: ");
            n = sc.nextDouble();
            if (n > 1000) {
                masmil++;
            }
            suma += n;
        }
        System.out.println("La suma total es: " + suma);
        System.out.println("Sueldos superiores a 1000€ es: "+masmil);
    }

}
