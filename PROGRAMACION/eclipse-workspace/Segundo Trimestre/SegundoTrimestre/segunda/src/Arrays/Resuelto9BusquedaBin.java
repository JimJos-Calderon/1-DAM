package Arrays;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Resuelto9BusquedaBin {
    // Crea una clase busquedabin la cual tenga un método que busque un valor en un
    // array ordenado utilizando la búsqueda binaria. Implementa el método de tal
    // manera que muestre las posiciones (min y max) desde las cuales va buscando y
    // los valores de dichas posiciones, así como la posición intermedia y el valor
    // de dicha posición.

    // public class busquedabin {
    // private static int[] lista;
    // final static int POS=50; // número de posiciones del array
    // final static int LIMITE=100; // Números entre 1..Límite
    // public static int getaleatorio(){
    // return (int)(Math.random()*LIMITE+1);
    // }
    // }

    final static int POS = 50;// numero de posiciones del Array
    final static int LIMITE = 100;// numeros enrre 1 ..... Limite

    //metodo de busqueda binaria recursivo
    // que devuelve 

    public static int busquedabin(int[] array, int valor, int min, int max) {
        if (min == max) {
            System.out.println("SALIDA PORQUE MIN=MAX");
            return -1;
        }
        int mitad = (min + max) / 2;
        System.out.println(
                "min=" + min + " " + array[min] + " max=" + max + " " + array[max]
                        + " mitad=" + mitad + " " + array[mitad]);
        if (valor == array[mitad])
            return mitad;
        if (valor == array[min])
            return min;
        if (valor == array[max])
            return max;
        if (valor > array[mitad])
            return busquedabin(array, valor, mitad + 1, max);
        else
            return busquedabin(array, valor, min, mitad - 1);
    }

    public static void main(String[] args) {

        int array[] = new int[POS];
        // inicializarlo
        for (int i = 0; i < POS; i++) {
            Random r = new Random();
            array[i] = r.nextInt(LIMITE);
        }
        // verlo desordenado
        System.out.println(Arrays.toString(array));

        Arrays.sort(array);
        System.out.println(Arrays.toString(array));

        Scanner sc=new Scanner(System.in);
        System.out.println("Por favor introduce un numero entre 0 y 99: ");
        int numero=sc.nextInt();
         int resultado= busquedabin(array, numero,0, POS-1);
         System.out.println("la busqueda de "+ numero+ " da como resultado: "+resultado);
sc.close();
    }
}
