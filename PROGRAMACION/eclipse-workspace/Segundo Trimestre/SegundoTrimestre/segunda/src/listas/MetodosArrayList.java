package listas;

import java.util.ArrayList;
import java.util.Arrays;

public class MetodosArrayList {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();
        // add elemento
        frutas.add("Manzana");
        frutas.add("Platano");
        System.out.println("Despues de add: " + frutas);

        // add(indice,elemento)
        frutas.add(1, "Naranja");
        System.out.println("Despues de add con indice: " + frutas);
        
        // clear
        ArrayList<String> tempList = new ArrayList<>(frutas);
        tempList.clear();
        System.out.println("Despues de clear: " + tempList);

        // contains(elemento)
        boolean contieneManzana = frutas.contains("Manzana");
        System.out.println("¿Contiene Manzana?: " + contieneManzana);

        // Get indice
        String segundaFruta = frutas.get(1);
        System.out.println("Segunda fruta: " + segundaFruta);

        // indexof (saber el indice)
        int indexPlatano = frutas.indexOf("Platano");
        System.out.println("Indice de platano:  " + indexPlatano);

        // isEmpty (saber si algo esta vacio)
        boolean estaVacia = tempList.isEmpty();
        System.out.println("¿Está vacia?: " + estaVacia);

        // remove (remueve por el indice)
        String frutaRemovida = frutas.remove(1);
        System.out.println("Fruta removida por indice: " + frutaRemovida);
        System.out.println("Despues de remove por indice: " + frutas);

        // remove (remueve por nombre)
        boolean removidoManzana = frutas.remove("Manana");
        System.out.println("¿Se removio Manzana?: " + removidoManzana);
        System.out.println("Despues de remove por elemento: " + frutas);

        // add (añade)
        frutas.add("Uva");
        frutas.add("Pera");

        // removeIf (remueve + condicion)
        frutas.removeIf(f -> f.startsWith("P"));
        System.out.println("Despues de removeIf: " + frutas);

        // set(indice,elemento)
        frutas.set(0, "Kiwi");
        System.out.println("Despues de set: " + frutas);

        // size(tamaño)
        int tamaño = frutas.size();
        System.out.println("Tamaño de la lista: " + tamaño);

        // to Array
        String[] arraysFrutas = frutas.toArray(new String[0]);
        System.out.println("Array de frutas: " + Arrays.toString(arraysFrutas));

    }

}
