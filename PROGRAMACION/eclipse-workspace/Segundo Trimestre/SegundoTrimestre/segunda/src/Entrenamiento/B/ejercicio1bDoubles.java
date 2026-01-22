package Entrenamiento.B;

import java.util.Arrays;
import java.util.Random;

public class ejercicio1bDoubles {
    static Random random = new Random();

    public static void quickSort(double[] array, int inicio, int fin) {
        if (inicio >= fin) {
            return; // Caso base: si el subarray tiene uno o ningún elemento
        }

        // Elegir el pivote (en este caso, el primer elemento)
        double pivote = array[inicio];
        int izquierda = inicio + 1;
        int derecha = fin;

        // Reorganizar los elementos alrededor del pivote
        while (izquierda <= derecha) {
            while (izquierda <= fin && array[izquierda] < pivote) {
                izquierda++;
            }

            while (derecha > inicio && array[derecha] >= pivote) {
                derecha--;
            }

            if (izquierda < derecha) {
                intercambiar(array, izquierda, derecha);
            }
        }

        if (derecha > inicio) {
            intercambiar(array, inicio, derecha);
        }

        // Llamadas recursivas
        quickSort(array, inicio, derecha - 1);
        quickSort(array, derecha + 1, fin);
    }

    private static void intercambiar(double[] array, int i, int j) {
        double temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    

    public static void main(String[] args) {
        double[] array = new double[60];

        for (int i = 0; i < array.length; i++) {
            array[i] = -200 + random.nextDouble() * 400;
        }

        int positivos = 0, negativos = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                negativos++;
            } else {
                positivos++;
            }
        }
        System.out.println("Array desordenado: ");
        System.out.println(Arrays.toString(array));
        
        quickSort(array, 0, array.length - 1);
        
        System.out.println("Array ordenado: ");
        System.out.println(Arrays.toString(array));


        double[] positiva = new double[positivos];
        double[] negativa = new double[negativos];

        int auxpositiva = 0, auxnegativa = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                negativa[auxnegativa] = array[i];
                auxnegativa++;
            } else {
                positiva[auxpositiva] = array[i];
                auxpositiva++;
            }
        }

        System.out.println("Array positivos: ");
        System.out.println(Arrays.toString(positiva));
        System.out.println("Array negativos: ");
        System.out.println(Arrays.toString(negativa));

        int pares = 0, impares = 0;

        for (int i = 0; i < negativa.length; i++) {
            if ((int) Math.round(negativa[i]) % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        int[] par = new int[pares];
        int[] impar = new int[impares];

        int auxpar = 0, auximpar = 0;

        for (int i = 0; i < negativa.length; i++) {
            if ((int) Math.round(negativa[i]) % 2 == 0) {
                par[auxpar] = (int) Math.round(negativa[i]);
                auxpar++;
            } else {
                impar[auximpar] = (int) Math.round(negativa[i]);
                auximpar++;
            }

        }

        System.out.println("Pares: ");
        System.out.println(Arrays.toString(par));
        System.out.println("Impares: ");
        System.out.println(Arrays.toString(impar));

    }

}
