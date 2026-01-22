package Arrays;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio6NivelExamen {
    // // Ejercicio 6
    // Escribe un programa que lea 15 números por teclado y que los almacene en un
    // array.
    // Rota los elementos de ese array, es decir, el elemento de la posición 0
    // debe pasar a la posición 1, el de la 1 a la 2, etc. El número que se
    // encuentra en la última posición debe pasar a la posición 0. Finalmente,
    // muestra el contenido del array.
    static int[] datos;

    // convertir en metodo
    public static void rotaDerecha() {
        int ultimo = datos[datos.length - 1];
        for (int i = datos.length - 1; i > 0; i--)
            datos[i] = datos[i - 1];
        datos[0] = ultimo;

    }

    public static void generaArray(int pos) {
        datos = new int[pos];
        Random random = new Random();
        for (int i = 0; i < datos.length; i++) {
            datos[i] = 0 + random.nextInt(10);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Dime cuantas posiciones: ");
        int tamaño = sc.nextInt();
        generaArray(tamaño);
        System.out.println(Arrays.toString(datos));

        System.out.println("Dime cuantas muevo a la derecha: ");
        int roto = sc.nextInt();
        for (int i = 0; i < roto; i++)
            rotaDerecha();
        System.out.println(Arrays.toString(datos));

        sc.close();
    }

}
