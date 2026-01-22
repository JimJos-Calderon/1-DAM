package Boletines;

import java.util.Scanner;

public class ejercicio11bis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double numero = 0;
        System.out.println("Dime cuantas casillas:");
        int cas = sc.nextInt();
        for (int k = 0; k < cas; k++) {
            System.out.println(Math.pow(2, k));
            numero +=  Math.pow(2, k);
        }
        System.out.println("total de granos: "+numero);
    }
}
