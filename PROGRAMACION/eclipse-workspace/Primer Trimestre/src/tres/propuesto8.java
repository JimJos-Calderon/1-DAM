package tres;

import java.util.Scanner;

public class propuesto8 {

    public static String decimalToRomanos(int n) {
        String conv = "";
        // MIENTRAS HAYA MAS O IGUAL DE MIL
        // 1000 --> M
        while (n >= 1000) {
            n -= 1000;
            conv += "M";
        }
        // voy a estudiar la centena
        // CM-->900
        // D-->500
        // CD-->400
        // MIENTRAS ESTE POR ENCIMA DE 100
        while (n >= 100) {
            if (n >= 900) {
                n -= 900;
                conv += "CM";
            }

            if (n >= 500) {
                n -= 500;
                conv += "D";
            }
            if (n >= 400) {
                n -= 400;
                conv += "CD";
            }
            // Tengo dudas
            if (n >= 100) {
                n -= 100;
                conv += "C";
            }
        }
        // mientras este encima de 10
        while (n >= 10) {
            if (n >= 90) {
                n -= 90;
                conv += "XC";
            }

            if (n >= 50) {
                n -= 50;
                conv += "L";
            }
            if (n >= 40) {
                n -= 40;
                conv += "XL";
            }
            // Tengo dudas
            if (n >= 10) {
                n -= 10;
                conv += "X";
            }
        }
        // mientras este por debajo de 10
        while (n >= 1) {
            if (n >= 9) {
                n -= 9;
                conv += "IX";
            }

            if (n >= 5) {
                n -= 5;
                conv += "V";
            }
            if (n >= 4) {
                n -= 4;
                conv += "IV";
            }
            // Tengo dudas
            if (n >= 1) {
                n -= 1;
                conv += "I";
            }
        }
        return conv;
    }
 
    public static int filtroNumero(){
        Scanner sc = new Scanner(System.in);
        
        int n = 0;
        do {
            System.out.println("Introduce un entero para convertir: ");
            System.out.println("por debajo de 4000 y por encima de 0");
            n = sc.nextInt();
        } while (n >= 4000 || n <= 0);
        return n;
    }

    public static void resultado(){
        System.out.println("Convertido a romano es: " + decimalToRomanos(filtroNumero()));

    }
    public static void main(String[] args) {
        resultado();
    }// main
}// fin
