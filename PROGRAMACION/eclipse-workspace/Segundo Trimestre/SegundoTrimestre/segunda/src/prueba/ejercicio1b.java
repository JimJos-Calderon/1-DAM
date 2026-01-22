import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class ejercicio1b {
    // Crea un programa que lea por teclado una tabla de 10 numeros enteros y la
    // desplace un numero N de posiciones perdidas al usuario. Los numeros que
    // salgan por el final del array deberan entrar de nuevo por el principio del
    // mismo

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
