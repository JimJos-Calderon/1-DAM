package listas;

import java.util.ArrayList;

public class sample10 {
    public static void main(String[] args) {
        ArrayList<Integer> enteros = new ArrayList<Integer>();
        enteros.add(67);
        enteros.add(78);
        enteros.add(10);
        enteros.add(4);
        System.out.println("\nNúmeros en el orden original:");
        for (int numero : enteros) {
            System.out.println(numero);
        }

        // Ordeno los enteros por orden natural
        // no necesito compareTo ni compare
        enteros.sort(null);
        // Collections.sort(enteros);
        System.out.println("\nNúmeros ordenados:");
        for (int numero : enteros) {
            System.out.println(numero);
        }
    }

}
