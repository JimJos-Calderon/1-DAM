package listas;

import java.util.ArrayList;

public class sample8 {
    public static void main(String[] args) {
        ArrayList<Integer> enteros = new ArrayList<Integer>();
        enteros.add(20);
        enteros.add(7);
        enteros.add(14);
        enteros.add(32);
        enteros.add(3);

        System.out.println("Contenido de la lista: ");
        System.out.println(enteros);

        enteros.removeIf(num -> num < 10);

        System.out.println("Contenido de la lista después de borrar los menores de 10: ");
        System.out.println(enteros);
    }

}
