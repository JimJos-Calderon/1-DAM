package Entrenamiento.B;
import java.util.Arrays;
import java.util.Random;

public class ejercicio1B {
    static Random rand = new Random();

    public static void main(String[] args) {
        int positivos = 0, negativos = 0, pares = 0, impares = 0;

        Double arreglo[] = new Double[60];

        for (int i = 0; i < 60; i++) {
            Double num = -200 + rand.nextDouble() * 400; // [-200, 200]
            arreglo[i] = num;
        }

        System.out.println(Arrays.toString(arreglo));

        // Aplicar quicksort
        quickSort(arreglo, 0, arreglo.length - 1);

        System.out.println("Arreglo ordenado:");
        System.out.println(Arrays.toString(arreglo));

        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] < 0) {
                negativos++;
            } else {
                positivos++;
            }
        }

        Double[] positiva = new Double[positivos], negativa = new Double[negativos];

        int aux1 = 0, aux2 = 0;

        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] < 0) {
                negativa[aux1] = arreglo[i];
                aux1++;
            } else {
                positiva[aux2] = arreglo[i];
                aux2++;
            }
        }
        System.out.println(Arrays.toString(negativa));
        System.out.println(Arrays.toString(positiva));

        for (int i = 0; i < negativa.length; i++) {
            if ((int) Math.round(negativa[i]) % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        int[] par = new int[pares], impar = new int[impares];

        aux1 = 0;
        aux2 = 0;

        for (int i = 0; i < negativa.length; i++) {
            if ((int) Math.round(negativa[i]) % 2 == 0) {
                par[aux1] = (int) Math.round(negativa[i]);
                aux1++;
            } else {
                impar[aux2] = (int) Math.round(negativa[i]);
                aux2++;
            }
        }
        System.out.println(Arrays.toString(par));
        System.out.println(Arrays.toString(impar));

    }

    // Método quicksort para arreglos de Double
    public static void quickSort(Double[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Método de partición para quicksort
    public static int partition(Double[] arr, int low, int high) {
        Double pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                // Intercambio
                Double temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Intercambio final
        Double temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
