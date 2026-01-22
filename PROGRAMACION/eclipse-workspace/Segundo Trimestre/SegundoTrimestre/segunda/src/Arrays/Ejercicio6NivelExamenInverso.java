package Arrays;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio6NivelExamenInverso {
    static int[] datos;

    // convertir en metodo
    public static void rotaIzquierda() {
        int primero = datos[0];
        for (int i = 0; i < datos.length - 1; i++)
            datos[i] = datos[i + 1];
        datos[datos.length - 1] = primero;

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

        System.out.println("Dime cuantas muevo a la izquierda: ");
        int roto = sc.nextInt();
        for (int i = 0; i < roto; i++)
            rotaIzquierda();
        System.out.println(Arrays.toString(datos));


        sc.close();
    }



}
