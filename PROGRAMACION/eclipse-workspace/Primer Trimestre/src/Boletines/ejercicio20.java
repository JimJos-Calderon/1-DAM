package Boletines;

import java.util.Scanner;

public class ejercicio20 {

    // pedir un numero N, introducir N sueldos,
    // y mostrar el sueldo maximo

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int cuantos = 0;
        double maximo=0d;
        double minimo;
        // pedir
        System.out.println("Dime numero de datos: ");
        cuantos = sc.nextInt();
        double[] sueldos = new double[cuantos];

        for (int i = 0; i < sueldos.length; i++) {
            System.out.println("Dame sueldo " + i);
            sueldos[i] = sc.nextDouble();
        }
        minimo=sueldos[0];
        for (int i = 0; i < sueldos.length; i++) {
            System.out.println("el sueldo " + i + " es:" + sueldos[i]);
            if (sueldos[i]>maximo) {
                maximo=sueldos[i];
            }
            if (sueldos[i]<minimo) {
                minimo=sueldos[i];
            }
        }
        System.out.println("el sueldo maximo es: "+maximo);
        System.out.println("el sueldo minimo es: "+minimo);
        


    }
}
