package practicas;

import java.util.Arrays;
import java.util.Random;

public class ExEj1A {

    // Genera un array de 50 posiciones FLOTANTES que tomarán valores entre
    // -100 y 100. Separe en dos matrices los valores positivos y
    // negativos. Ordene ambos arrays por el método Merge Sort.
    // Considere el cero positivo. A continuación, separe el array de
    // positivos en dos arrays, uno de pares y otro de impares (use
    // casteo); muestre ambos

    static float[] datos;

    // metodo de ordenamiento MERGE SORT
    public static float[] mergeSort(float array[])
    // pre: array is full, all elements are valid integers (not null)
    // post: array is sorted in ascending order (lowest to highest)
    {
        // if the array has more than 1 element, we need to split it and merge the
        // sorted halves
        if (array.length > 1) {
            // number of elements in sub-array 1
            // if odd, sub-array 1 has the smaller half of the elements
            // e.g. if 7 elements total, sub-array 1 will have 3, and sub-array 2 will have
            // 4
            int elementsInA1 = array.length / 2;
            // we initialize the length of sub-array 2 to
            // equal the total length minus the length of sub-array 1
            int elementsInA2 = array.length - elementsInA1;
            // declare and initialize the two arrays once we've determined their sizes
            float arr1[] = new float[elementsInA1];
            float arr2[] = new float[elementsInA2];
            // copy the first part of 'array' into 'arr1', causing arr1 to become full
            for (int i = 0; i < elementsInA1; i++)
                arr1[i] = array[i];
            // copy the remaining elements of 'array' into 'arr2', causing arr2 to become
            // full
            for (int i = elementsInA1; i < elementsInA1 + elementsInA2; i++)
                arr2[i - elementsInA1] = array[i];
            // recursively call mergeSort on each of the two sub-arrays that we've just
            // created
            // note: when mergeSort returns, arr1 and arr2 will both be sorted!
            // it's not magic, the merging is done below, that's how mergesort works :)
            arr1 = mergeSort(arr1);
            arr2 = mergeSort(arr2);

            // the three variables below are indexes that we'll need for merging
            // [i] stores the index of the main array. it will be used to let us
            // know where to place the smallest element from the two sub-arrays.
            // [j] stores the index of which element from arr1 is currently being compared
            // [k] stores the index of which element from arr2 is currently being compared
            int i = 0, j = 0, k = 0;
            // the below loop will run until one of the sub-arrays becomes empty
            // in my implementation, it means until the index equals the length of the
            // sub-array
            while (arr1.length != j && arr2.length != k) {
                // if the current element of arr1 is less than current element of arr2
                if (arr1[j] < arr2[k]) {
                    // copy the current element of arr1 into the final array
                    array[i] = arr1[j];
                    // increase the index of the final array to avoid replacing the element
                    // which we've just added
                    i++;
                    // increase the index of arr1 to avoid comparing the element
                    // which we've just added
                    j++;
                }
                // if the current element of arr2 is less than current element of arr1
                else {
                    // copy the current element of arr2 into the final array
                    array[i] = arr2[k];
                    // increase the index of the final array to avoid replacing the element
                    // which we've just added
                    i++;
                    // increase the index of arr2 to avoid comparing the element
                    // which we've just added
                    k++;
                }
            }
            // at this point, one of the sub-arrays has been exhausted and there are no more
            // elements in it to compare. this means that all the elements in the remaining
            // array are the highest (and sorted), so it's safe to copy them all into the
            // final array.
            while (arr1.length != j) {
                array[i] = arr1[j];
                i++;
                j++;
            }
            while (arr2.length != k) {
                array[i] = arr2[k];
                i++;
                k++;
            }
        }
        // return the sorted array to the caller of the function
        return array;
    }

    public static void generaArray() {
        datos = new float[50];
        Random random = new Random();
        for (int i = 0; i < datos.length; i++) {
            datos[i] = -100 + random.nextFloat(200);
        }
    }

    public static int[] reorganizarParesImapres(int[] array) {

        int[] pares = Arrays.stream(array)
                .filter(num -> num % 2 == 0)// Filtrar los apres
                .toArray();// convertir a array

        int[] impares = Arrays.stream(array)
                .filter(num -> num % 2 != 0)// Filtrar los impares
                .toArray();// convertir a array

        int[] resultado = new int[array.length];
        System.arraycopy(pares, 0, resultado, 0, pares.length);// copiar los pares al inicio
        System.arraycopy(impares, 0, resultado, pares.length, impares.length);// copiar los impares al inicio

        return resultado;

    }

    public static void main(String[] args) {

        int posAux = 0;
        int negAux = 0;
        generaArray();
        System.out.println(Arrays.toString(datos));
        datos = mergeSort(datos);
        System.out.println(Arrays.toString(datos));

        for (float separador : datos) {

        if (separador >= 0f) {

        posAux++;
        } else {

        negAux++;
        }

        }

        int[] positivos = new int[posAux];
        int[] negativos = new int[negAux];

        System.out.println(posAux);
        System.out.println(negAux);

        for (int i = 0; i < negativos.length; i++) {
            if (datos[i] < 0f) {
                negativos[i] = (int) datos[i];

            }

        }

        for (int i =0; i < positivos.length; i++) {
            if (datos[i] >= 0f) {
                positivos[i] = (int) datos[i];

            }

        }
        
        System.out.println(Arrays.toString(negativos));
        System.out.println(Arrays.toString(positivos));
        System.out.println("DESPUËS DE ORGANIZAR \n");
        reorganizarParesImapres(positivos);


        
    }

}
