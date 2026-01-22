package objetos;

import java.util.Arrays;

public class Propuesto9MayorMenorRepetido {
    // Realiza un programa que cree un vector de 100 posiciones
    // con numeros aleatorios entre 10 y 80
    // Una vez creado el vector, el programa debera mostrar
    // el mayo, el menor, el valor que mas se repite y la media
    public static int[] generaArray(int tamano) {
        int[] array = new int[tamano];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (10 + Math.random() * 71);
        }
        return array;
    }

    public static final int POSICIONES = 100;

    public static void main(String[] args) {
        // crea el array
        int[] datos = generaArray(POSICIONES);
        // mostramos
        System.out.println(Arrays.toString(datos));
        int max = datos[0];
        int min = datos[0];
        int suma = 0;

        for (int k = 0; k < POSICIONES; k++) {
            if (datos[k] > max)
                max = datos[k];
            if (datos[k] < min)
                min = datos[k];
            suma += datos[k];

        }
        float media = (float) suma / POSICIONES;
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Media: " + media);

        // y el que mas sale
        int[] veces = new int[81];
        for (int k = 0; k < POSICIONES; k++) {
            int valor = datos[k];
            // System.out.println(valor + " ");
            veces[valor]++;
        }
        // System.out.println(Arrays.toString(veces));
        int gran = 0;
        for (int j = 0; j < veces.length; j++)
            if (veces[j] > gran)
                gran = veces[j];
        // System.out.println("numero mas alto de veces: " + gran);
        int indice = 0;
        for (int j = 0; j < veces.length; j++)
            if (veces[j] == gran)
                indice = j;
        System.out.println("Valor mas repetido: " + indice);
        System.out.println("numero mas alto de veces " + gran);
    }

}
