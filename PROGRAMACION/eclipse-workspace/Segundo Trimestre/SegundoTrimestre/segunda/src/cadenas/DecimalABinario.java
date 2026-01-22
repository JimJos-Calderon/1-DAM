package cadenas;

import java.util.Scanner;

public class DecimalABinario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un numero decimal: ");
        int decimal = sc.nextInt();

        // Usamos StringBuilder para construir el numero binario
        StringBuilder binario = new StringBuilder();

        // Caso especial: si el numero es 0
        if (decimal == 0) {
            binario.append("0");
        } else {
            // Convertimos el numero decimal a binario
            while (decimal > 0) {
                // Añadimos el residuo (0 o 1) al principio de la cadena
                binario.insert(0, decimal % 2);
                // Dividimos el numeroentre 2
                decimal = decimal / 2;
            }
        }
        System.out.println("El numero binario equivalente es: "+binario);
        sc.close();
    }//main

}
