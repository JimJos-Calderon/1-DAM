package listas;

import java.util.ArrayList;

public class sample1AddyGet {
    // insercion de elementos y obtencion de elementos
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<String>();
        System.out.println(lista);
        System.out.println("Numero de elementos: " + lista.size());
        System.out.println(lista);
        lista.add("rojo");
        lista.add("verde");
        lista.add("azul");
        System.out.println("Numero de elementos: " + lista.size());
        System.out.println(lista);
        lista.add("blanco");
        System.out.println("Numero de elementos: " + lista.size());
        System.out.println(lista);

        String manipula = lista.get(0);
        System.out.println("El elemento que hay en la posición 0 es " + manipula);
        System.out.println("El elemento que hay en la posición 3 es " + lista.get(3));
        
    }
}
