package practicas;
import java.util.Arrays;
import java.util.Random;

public class Ejercicio1A {
    static float[] datos;

    public static void generaArray() {
        datos = new float[50];
        Random random = new Random();
        for (int i = 0; i < datos.length; i++) {
            datos[i] = -100 + random.nextFloat() * 200; // Genera números flotantes entre -100 y 100
        }
    }

    // Método de ordenamiento Merge Sort
    public static float[] mergeSort(float array[]) {
        if (array.length > 1) {
            int elementsInA1 = array.length / 2;
            int elementsInA2 = array.length - elementsInA1;
            float arr1[] = new float[elementsInA1];
            float arr2[] = new float[elementsInA2];

            for (int i = 0; i < elementsInA1; i++)
                arr1[i] = array[i];
            for (int i = elementsInA1; i < elementsInA1 + elementsInA2; i++)
                arr2[i - elementsInA1] = array[i];

            arr1 = mergeSort(arr1);
            arr2 = mergeSort(arr2);

            int i = 0, j = 0, k = 0;
            while (arr1.length != j && arr2.length != k) {
                if (arr1[j] < arr2[k]) {
                    array[i] = arr1[j];
                    i++;
                    j++;
                } else {
                    array[i] = arr2[k];
                    i++;
                    k++;
                }
            }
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
        return array;
    }

    public static void main(String[] args) {
        generaArray();
        System.out.println("Array original: " + Arrays.toString(datos));

        // Ordenar el array usando Merge Sort
        datos = mergeSort(datos);
        System.out.println("Array ordenado: " + Arrays.toString(datos));

        // Contar positivos y negativos
        int posCount = 0, negCount = 0;
        for (float num : datos) {
            if (num >= 0) posCount++;
            else negCount++;
        }

        // Crear arrays de positivos y negativos con el tamaño correcto
        int[] positivos = new int[posCount];
        int[] negativos = new int[negCount];
        int posIndex = 0, negIndex = 0;

        for (float num : datos) {
            if (num >= 0) {
                positivos[posIndex++] = (int) num; // Almacenar positivos (con casting a int)
            } else {
                negativos[negIndex++] = (int) num; // Almacenar negativos (con casting a int)
            }
        }

        System.out.println("Positivos: " + Arrays.toString(positivos));
        System.out.println("Negativos: " + Arrays.toString(negativos));

        // Contar pares e impares
        int parCount = 0, imparCount = 0;
        for (int num : positivos) {
            if (num % 2 == 0) parCount++;
            else imparCount++;
        }

        // Crear arrays de pares e impares con el tamaño correcto
        int[] pares = new int[parCount];
        int[] impares = new int[imparCount];
        int parIndex = 0, imparIndex = 0;

        for (int num : positivos) {
            if (num % 2 == 0) {
                pares[parIndex++] = num; // Almacenar pares
            } else {
                impares[imparIndex++] = num; // Almacenar impares
            }
        }

        System.out.println("Pares: " + Arrays.toString(pares));
        System.out.println("Impares: " + Arrays.toString(impares));
    }
}