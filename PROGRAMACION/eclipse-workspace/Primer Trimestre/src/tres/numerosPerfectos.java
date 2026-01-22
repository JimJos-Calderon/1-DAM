package tres;

import java.util.Scanner;

public class numerosPerfectos {
    public static boolean esPerfecto(double n) {
        double suma = 0;

        for (double i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                suma += i;
            }
        }
        return suma == n;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce numero para listar perfectos: ");
        double numero = sc.nextDouble();

        // if (esPerfecto(numero))
        //     System.out.println(numero + " es PERFECTO");
        // else
        //     System.out.println(numero + "No es PERFECTO");

        for(double i=1;i<=numero;i++){
        if (esPerfecto(i))
        System.out.println(i);
        }
sc.close();
    }// main

}// fin
