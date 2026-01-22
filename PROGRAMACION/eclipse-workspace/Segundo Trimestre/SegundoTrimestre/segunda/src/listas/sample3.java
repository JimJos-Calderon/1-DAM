package listas;

import java.util.ArrayList;

public class sample3 {
    public static void main(String[] args) {
        ArrayList<String> colores = new ArrayList<String>();
        colores.add("rojo");
        colores.add("verde");
        colores.add("azul");
        colores.add("blanco");
        colores.add("amarillo");
        System.out.println("Contenido de la lista: ");
        
        for (String c : colores) {
            System.out.println("Color-->"+c);
        }
        ArrayList<String> mayus=new ArrayList<String>();
        
        System.out.println("Contenido de la lista con GET: ");

        for (int i = 0; i < colores.size(); i++) {
            String pilla= colores.get(i);
            mayus.add(pilla.toUpperCase());
            System.out.println(i+"-->"+pilla.toUpperCase());
            System.out.println();
        }
        System.out.println(mayus);
    }
}
