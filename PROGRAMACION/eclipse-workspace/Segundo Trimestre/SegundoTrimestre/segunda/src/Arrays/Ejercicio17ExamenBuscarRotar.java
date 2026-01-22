package Arrays;
// Ejercicio 17

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

// Escribe un programa que muestre por pantalla un array de 10 números enteros
// generados al azar entre 0 y 100. A continuación, el programa debe pedir un
// número al usuario. Se debe comprobar que el número introducido por teclado
// se encuentra dentro del array, en caso contrario se mostrará un mensaje por
// pantalla y se volverá a pedir un número; así hasta que el usuario introduzca uno
// correctamente. A continuación, el programa rotará el array hacia la derecha
// las veces que haga falta hasta que el número introducido quede situado en la
// posición 0 del array. Por último, se mostrará el array rotado por pantalla.

public class Ejercicio17ExamenBuscarRotar {
    // convertir en metodo POR VALOR
    public static int[] rotaDerecha(int[] datos) {
        int ultimo = datos[datos.length - 1];
        for (int i = datos.length - 1; i > 0; i--)
            datos[i] = datos[i - 1];
        datos[0] = ultimo;
        return datos;
    }

    public static int[] numeroRotaciones(int[] datos, int rot) {

        for (int i = 0; i < rot; i++)
            rotaDerecha(datos);
        return datos;
    }

    // devuelve -1 si no lo encuentra
    // o el indice si lo encuentra
    // si hay varios devuelve el primer indice
    public static int buscaIndiceArray(int[] datos, int numero) {
        int devolver = -1;
        for (int i = 0; i < POSICIONES; i++) {
            if (datos[i] == numero) {
                devolver = i;
                break;
            }

        }
        return devolver;
    }

    public static final int POSICIONES = 10;

    public static void main(String[] args) {
        int[] datos = new int[POSICIONES];
        Random random = new Random();
        // llenar el vector con numeros aleatorios entre 1 y 10
        for (int i = 0; i < datos.length; i++) {
            datos[i] = 1 + random.nextInt(100);
        }

        System.out.println(Arrays.toString(datos));

        Scanner sc = new Scanner(System.in);
        
        // numeroRotaciones(datos, numero);
        // System.out.println(Arrays.toString(datos));
        
        int indice = 0;
        do {
            System.out.println("Introduce un entero: ");
            int numero = Integer.parseInt(sc.nextLine());
            indice = buscaIndiceArray(datos, numero);
        } while (indice == -1);

        numeroRotaciones(datos,POSICIONES- indice);
        System.out.println(Arrays.toString(datos));

        sc.close();
    }//main

}
