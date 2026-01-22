package Boletines;

import java.util.Scanner;

public class potencia {
    public static int potenciaFor(int base, int exponente) {
        int res = 1;
        // bucle for
        for (int i = 0; i < exponente; i++) {
            res *= base;
        }
        // System.out.println("FOR "+base + " elevado a " + exponente + " da: " + res);
        return res;
    }

    public static int potenciaWhile(int base, int exponente) {
        int res = 1;
        // bucle while
        while (exponente > 0) {

            res *= base;
            exponente--;

            // System.out.println("WHILE "+base + " elevado a " + exponente + " da: " +
            // res);
        }
        return res;
    }

    public static int potenciaRecursiva(int base, int exponente) {
        if (exponente == 0)

            return 1;
        else
            return base * potenciaRecursiva(base, exponente - 1);
    }

    public static void main(String[] args) {
        int base;
        int exponente;
        // int resultado = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una base: ");
        base = sc.nextInt();

        System.out.println("Dame una exponente: ");
        exponente = sc.nextInt();

        // int resultado= (int) Math.pow(base, exponente);
        // System.out.println(base+" elevado a "+ exponente+" da: "+resultado);

        // bucle for
        // for (int i = 0; i < exponente; i++) {
        // resultado *= base;
        // }
        System.out.println(base + " elevado a " + exponente + " da: " + potenciaFor(base, exponente));
        System.out.println(base + " elevado a " + exponente + " da: " + potenciaWhile(base, exponente));
        System.out.println(base + " elevado a " + exponente + " da: " + potenciaRecursiva(base, exponente));

    }

}
