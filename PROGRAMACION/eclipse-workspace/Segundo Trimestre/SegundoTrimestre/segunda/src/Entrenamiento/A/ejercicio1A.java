package Entrenamiento.A;

import java.util.Arrays;
import java.util.Random;

/* Genera un array de 50 posiciones FLOTANTES que tomarán valores entre
-100 y 100. Separe en dos matrices los valores positivos y
negativos. Ordene ambos arrays por el método Merge Sort.
Considere el cero positivo. A continuación, separe el array de
positivos en dos arrays, uno de pares y otro de impares (use
casteo); muestre ambos. */
public class ejercicio1A {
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
        float[] flotantes = new float[50];
        Random random = new Random();
        for (int i = 0; i < flotantes.length; i++) {
            flotantes[i] = -100 + random.nextFloat() * 200;
        }
        System.out.println("Original Desordenado: \n"+Arrays.toString(flotantes));

        mergeSort(flotantes);

        System.out.println("Original Ordenados: \n"+Arrays.toString(flotantes));
        int poss = 0, negg = 0;

        for (int i = 0; i < flotantes.length; i++) {

            if (flotantes[i] < 0) {
                negg++;
            } else
                poss++;
        }

        float[] positivos = new float[poss];
        float[] negativos = new float[negg];

        int aux = 0;
        int aux2 = 0;

        for (int i = 0; i < flotantes.length; i++) {
            if (flotantes[i] < 0) {
                negativos[aux] = (int)flotantes[i];
                aux++;
            } else {
                positivos[aux2] =(int)flotantes[i];
                aux2++;
            }

        }
        System.out.println("Divididos");
        System.out.println("Positivos: \n" + Arrays.toString(positivos));
        System.out.println("Negativos: \n" + Arrays.toString(negativos));

        int auxpar = 0, auximpar = 0;
        for (int i = 0; i < positivos.length; i++) {
            if ((int)positivos[i] % 2 == 0) {
                auxpar++;
            } else
                auximpar++;

        }
        float[] pares = new float[auxpar];
        float[] impar = new float[auximpar];

        int auxpar2=0;
        int auximpar2=0;
        for (int i = 0; i < positivos.length; i++) {
            if (((int) positivos[i]) % 2 == 0) {
                pares[auxpar2] = (int)positivos[i];
                auxpar2++;
            } else {
                impar[auximpar2] =(int) positivos[i];
                auximpar2++;
            }
        }

        System.out.println("Pares e Impares");
        System.out.println("Pares: \n"+Arrays.toString(pares));
        System.out.println("Impares: \n"+Arrays.toString(impar));
    }

}
