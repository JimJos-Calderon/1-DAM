package objetos;

import java.util.Arrays;

public class InsertionSort {
    public static void insertionSort(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            int num = numeros[i];
            int j = i;
            while (j > 0 && num < numeros[j - 1]) {
                // vamos haciendo el hueco para insertar en el lugar apropiado
                numeros[j] = numeros[j - 1];
                j--;
            }
            // aqui esta realizando la insercion
            numeros[j] = num;
        }

    }

    public static void main(String[] args) {
        int[] array = new int[25];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (1 + Math.random() * 99);
        }
        // System.out.println(Arrays.toString(array));

        //voy a clonar este array (copia superficial)
        int[] original ={1,2,3,4,5};
        int[] copia= original.clone();
        System.out.println(Arrays.toString(original));
        System.out.println(Arrays.toString(copia));

        System.out.println(original);
        System.out.println(copia);

        System.out.println(original.equals(copia));

        //volvemos a lo nuestro
        int [] desordenado =array.clone();
        System.out.println(Arrays.toString(desordenado));
        insertionSort(array);
        System.out.println(Arrays.toString(array));


    }

}
