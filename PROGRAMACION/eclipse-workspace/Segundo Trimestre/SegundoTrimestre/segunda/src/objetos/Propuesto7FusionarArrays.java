package objetos;

import java.util.Arrays;

public class Propuesto7FusionarArrays {
    // Realiza un metedo que tome como parametros de entrada dos arrays de enteros y
    // devuelva como salida un unico array con los elementos de los anteriores
    // arrays ordenados de forma ascendente.

    // metodo que genera un array de enteros de tamaño pasado por parametro
    static int[] uno;
    static int[] dos;
    static int[] fusion;

    public static int[] generaArray(int tamano) {
        int[] array = new int[tamano];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (1 + Math.random() * 99);
        }
        return array;
    }

    public static void fundemeArrays() {
        for (int i = 0; i < uno.length; i++) {
            fusion[i] = uno[i];

        }
        // for (int j = uno.length; j < fusion.length; j++) {
        // fusion[j] = dos[j-uno.length]; //fusion empieza en cien y dos empieza en cero
        // }

        for (int i = uno.length, j = 0; i < fusion.length; i++, j++)
            fusion[i] = dos[j];

    }

    public static void main(String[] args) {

        uno = generaArray(10);
        dos = generaArray(10);
        fusion = new int[20];

        fundemeArrays();
        System.out.println(Arrays.toString(fusion));

    }

}
