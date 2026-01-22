package listas;

import java.util.ArrayList;

public class sample7RemoveIf {
    public static void main(String[] args) {
        ArrayList<String> colores = new ArrayList<String>();
        colores.add("naranja");
        colores.add("rojo");
        colores.add("verde");
        colores.add("azul");
        colores.add("blanco");
        colores.add("amarillo");


        System.out.println("Contenido de la lista: ");
        System.out.println(colores);


        colores.removeIf(col -> col.contains("a"));
        System.out.println("Contenido de la lista después de borrar las palabras que contienen la  letra \"a\": ");
        System.out.println(colores);
        }

}
