package Arrays;
import java.util.Arrays;

public class Duplicados {
    // Se desea desarrollar un programa que, dado un array de numeros enteros
    // determine cuales son sus elementos que se encuentran duplicados
    public static void main(String[] args) {
        // Definicion de un array de datos int

        int[] array = { 1, 2, 3, 3, 4, 4, 5, 2 };
        System.out.println(Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            // System.out.println("Indice i " + i + " tiene un valor " + array[i]);
            for (int j = i + 1; j < array.length; j++) {
                // System.out.println("\t indice j " + j + " tiene un valor " + array[j]);
                if (array[i] == array[j]) {
                    System.out.println(array[i] + " Se copia de " + array[j]);
                }
            }
        }
    }// main
}// class
