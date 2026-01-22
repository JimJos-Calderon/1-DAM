package ExamenSegundoTrimestreJimmyCalderon;

import java.util.Arrays;
import java.util.Random;

public class Ejercicio1A {
    /*
     * Ejercicio 1A 2p
     * Genera un array de 60 posiciones ENTERAS que tomarán valores entre
     * -150 y 150. Separa en dos matrices los valores pares e impares.
     * Ordena ambos arrays utilizando el método Quick Sort.
     * Considera el cero como par. A continuación, separa el array de
     * impares en dos arrays, uno de positivos y otro de negativos; muestra
     * ambos.
     */

    static Random random = new Random();

    public static void quickSort(int[] array, int inicio, int fin) {
        if (inicio >= fin) {
            return; // Caso base: si el subarray tiene uno o ningún elemento
        }

        // Elegir el pivote (en este caso, el primer elemento)
        int pivote = array[inicio];
        int izquierda = inicio + 1;
        int derecha = fin;

        // Reorganizar los elementos alrededor del pivote
        while (izquierda <= derecha) {
            // Encontrar un elemento mayor que el pivote desde la izquierda
            while (izquierda <= fin && array[izquierda] < pivote) {
                izquierda++;
            }

            // Encontrar un elemento menor que el pivote desde la derecha
            while (derecha > inicio && array[derecha] >= pivote) {
                derecha--;
            }

            // Intercambiar los elementos si no se han cruzado
            if (izquierda < derecha) {
                intercambiar(array, izquierda, derecha);
            }
        }

        // Colocar el pivote en su posición correcta
        if (derecha > inicio) {
            intercambiar(array, inicio, derecha);
        }

        // Llamadas recursivas para los subarrays izquierdo y derecho
        quickSort(array, inicio, derecha - 1); // Subarray izquierdo
        quickSort(array, derecha + 1, fin); // Subarray derecho
    }

    // Método para intercambiar dos elementos en el array
    private static void intercambiar(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {

        int[] array = new int[60];
        for (int i = 0; i < array.length; i++) {
            array[i] = -150 + random.nextInt(300);
        }
        System.out.println("Array desordenado:");
        System.out.println(Arrays.toString(array));

        quickSort(array, 0, array.length - 1);
        System.out.println("Array ordenado: ");
        System.out.println(Arrays.toString(array));

        int auxpares = 0;
        int auximpares = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                auxpares++;
            } else {
                auximpares++;
            }
        }

        int[] pares = new int[auxpares];
        int[] impares = new int[auximpares];

        int auxp2 = 0;
        int auxi2 = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                pares[auxp2] = array[i];
                auxp2++;
            } else {
                impares[auxi2] = array[i];
                auxi2++;
            }
        }

        System.out.println("Array de pares: ");
        System.out.println(Arrays.toString(pares));
        System.out.println("Array de impares: ");
        System.out.println(Arrays.toString(impares));

        int auxneg = 0;
        int auxpos = 0;

        for (int i = 0; i < impares.length; i++) {
            if (impares[i] < 0) {
                auxneg++;
            } else {
                auxpos++;
            }
        }

        int[] negativos = new int[auxneg];
        int[] positivos = new int[auxpos];

        int auxn = 0;
        int auxp = 0;

        for (int i = 0; i < impares.length; i++) {
            if (impares[i] < 0) {
                negativos[auxn] = impares[i];
                auxn++;
            } else {
                positivos[auxp] = impares[i];
                auxp++;
            }
        }
        System.out.println("Array de negativos: ");
        System.out.println(Arrays.toString(negativos));
        System.out.println("Array de positivos: ");
        System.out.println(Arrays.toString(positivos));

    }

}
