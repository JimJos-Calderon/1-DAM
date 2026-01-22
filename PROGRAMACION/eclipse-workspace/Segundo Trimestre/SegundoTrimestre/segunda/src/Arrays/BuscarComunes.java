package Arrays;
import java.util.Arrays;

public class BuscarComunes {
    // Desarrollar un programa que busque elementos comunes en dos arrays de enteros
    // Plus array con las repeticiones
    public static void main(String[] args) {
        int[] array_1 = { 1, 2, 3, 3, 4, 4, 5, 2 };
        int[] array_2 = { 0, 3, 7, 7, 9, 4, 2, 8 };
        int kont = 0;
        System.out.println("Procedemos a contar....");
        for (int i = 0; i < array_1.length; i++) {
            // System.out.println("De uno: " + array_1[i]);
            for (int j = 0; j < array_2.length; j++) {
                // System.out.println("\t De dos: " + array_2[j]);
                if (array_1[i] == array_2[j]) {
                    // System.out.println("Esta repetido");
                    kont++;
                }
            } // fin bucle array_2
        } // fin bucle array_1
        System.out.println("Hay "+kont+" repetidos" );
        int[] repes = new int[kont];
        int k=0;
        for (int i = 0; i < array_1.length; i++) {
            System.out.println("De uno: " + array_1[i]);
            for (int j = 0; j < array_2.length; j++) {
                System.out.println("\t De dos: " + array_2[j]);
                if (array_1[i] == array_2[j]) {
                    System.out.println("Esta repetido");
                    repes[k] = array_1[i];
                    k++;
                }
            } // fin bucle array_2
        } // fin bucle array_1
        System.out.println(Arrays.toString(repes));
    }// main

}// fin
