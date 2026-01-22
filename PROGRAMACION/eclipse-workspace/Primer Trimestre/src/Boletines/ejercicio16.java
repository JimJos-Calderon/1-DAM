package Boletines;

import java.util.Scanner;

public class ejercicio16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce un entero para la tabla: ");
        int n=sc.nextInt();
        System.out.println("Tabla de multiplicar del: "+n);
        for (int i=1; i<=10; i++){
            System.out.println(n+" por "+i+" es: "+n*i);
        }
    }

}
