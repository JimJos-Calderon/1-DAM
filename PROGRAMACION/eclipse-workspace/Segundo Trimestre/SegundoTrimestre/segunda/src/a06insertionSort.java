package Cadenas;

import java.util.Arrays;

public class a06insertionSort {
	
	public static void insertionSort(int[] numeros) {
        for (int i = 1; i < numeros.length; i++) {
            int num = numeros[i];
            int j = i;
            while (j > 0 && num < numeros[j - 1]) {
                numeros[j] = numeros[j - 1];
                j--;
            }
            numeros[j] = num;
        }
    }

    public static void main(String[] args) {
        int[] array = new int[25];

        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 99);
        }

        int[] original = {1,2,3,4,5};
        int[] copia = original.clone();

        System.out.println(Arrays.toString(original));
        System.out.println(Arrays.toString(copia));

        System.out.println(original);
        System.out.println(copia);

        System.out.println(original.equals(copia));

        int [] desordenado = array.clone();
        System.out.println(Arrays.toString(desordenado));


        insertionSort(array);
        System.out.println(Arrays.toString(array));
}
}
