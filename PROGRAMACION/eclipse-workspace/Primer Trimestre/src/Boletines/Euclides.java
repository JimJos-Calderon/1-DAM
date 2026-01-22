package Boletines;

import java.util.Scanner;

public class Euclides {

    public static int MaxComDiv(int a, int b) {

        int resto = a % b;
        while (resto != 0) {
            a = b;
            b = resto;
            resto = a % b;
        }
        return b;
    }

    // public static int recurmCdiv(int a, int b){
    //     if (b==0) {
    //         return a;
    //     }else
    //     return recurmCdiv(b, a%b);
    // }

    public static int minComMult(int a, int b){
        int producto=a*b;
        return producto/mCdiv(a, b);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);// dividendo=156 divisor=120
        int a = 0, b = 0;
        System.out.println("Dame el mayor: ");
        a = sc.nextInt();
        System.out.println("Dame el menor: ");
        b = sc.nextInt();

        System.out.println("el producto de ambos es: "+a*b);
        System.out.println("El MaxCD es: " + mCdiv(a, b));
        // System.out.println("El MCD es: " + recurmCdiv(a, b));
        System.out.println("El MinCD es: " + minComMult(a, b));
    }
}
