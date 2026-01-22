package Arrays;
// Ejercicio 19

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

// Realiza un programa que sea capaz de insertar un número en una posición
// concreta de un array. En primer lugar, el programa generará un array de 12
// números enteros aleatorios entre 0 y 200 ambos incluidos. A continuación se
// debe mostrar el contenido de ese array junto al índice (0 – 11). Seguidamente
// el programa preguntará por el número que se quiere insertar y por la posición
// donde será insertado. Los números del array se desplazan a la derecha para
// dejar sitio al nuevo. El último número (el que se encuentra en la posición 11)
// siempre se perderá. (o no)

public class Ejercicio19MostrarConIndices {
    public static final int POSICIONES = 12;
    public static final int[] INDICES = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 };

    public static int[] insertaMueveDerecha(int[] datos,int numero,int indice) {
        for (int i = datos.length - 1; i > indice; i--)
            datos[i] = datos[i - 1];//indice +1 coloca el indice
        datos[indice] = numero;
        return datos;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] datos = new int[POSICIONES];
        Random random = new Random();
        // llenar el vector con numeros aleatorios entre 1 y 200
        for (int i = 0; i < datos.length; i++) {
            datos[i] = 1 + random.nextInt(200);
        }

        System.out.println(Arrays.toString(INDICES));
        System.out.println(Arrays.toString(datos));

        System.out.println("numero a insertar: ");
        int numero=Integer.parseInt(sc.nextLine());
        System.out.println("indice donde insertar: ");
        int indice=Integer.parseInt(sc.nextLine());


        //que hago
        int[] flop= insertaMueveDerecha(datos,numero,indice);
        System.out.println(Arrays.toString(flop));

        sc.close();


    }

}
