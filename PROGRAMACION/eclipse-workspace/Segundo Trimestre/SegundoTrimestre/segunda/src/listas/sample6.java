package listas;

import java.util.ArrayList;

public class sample6 {
    public static void main(String[] args) {
        ArrayList<String> colores = new ArrayList<String>();
        colores.add("rojo");
        colores.add("verde");
        colores.add("azul");
        colores.add("blanco");
        colores.add("amarillo");
        System.out.println("Contenido de la lista: ");
        System.out.println(colores);

        //quiero poner de primero a turquesa porque si (PELIGRO ES ERRAR EL INDEX)
        colores.add(1, "turquesa");
        System.out.println("Contenido de la lista después de insertar en la posición 1: ");
        System.out.println(colores);
    }

}
