package listas;

import java.util.ArrayList;

public class sample4Remove {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<String>();
        colors.add("rojo");
        colors.add("verde");
        colors.add("azul");
        colors.add("blanco");
        colors.add("amarillo");
        colors.add("blanco");
        System.out.println("Contenido de la lista: ");
        for (String color : colors) {
            System.out.println(color);
        }
        // true /false
        if (colors.contains("blanco")) {
            System.out.println("El blanco está en la lista de colores");
            colors.remove("blanco");
        } else {
            System.out.println("NO BLACNO NO CRY");
        }
        System.out.println("Contenido de la lista después de quitar la " +
                "primera ocurrencia del color blanco: ");
        for (String color : colors) {
            System.out.println(color);
        }

        //ESTO ES PELIGROSO sin visualizar antes
        colors.remove(2);
        System.out.println("Contenido de la lista después de quitar el " +
                "elemento de la posición 2: ");
        for (String color : colors) {
            System.out.println(color);
        }
    }

}
