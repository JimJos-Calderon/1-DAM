package listas;

import java.util.ArrayList;

public class sample2 {
    public static void main(String[] args) {
        ArrayList<Integer> enteros = new ArrayList<Integer>();
        enteros.add(18);
        enteros.add(22);
        enteros.add(-30);
        System.out.println(enteros);
        System.out.println("Nº de elementos: " + enteros.size());
        Integer manipula = enteros.get(1);
        System.out.println("El elemento que hay en la posición 1 es " + manipula);
    }

}
