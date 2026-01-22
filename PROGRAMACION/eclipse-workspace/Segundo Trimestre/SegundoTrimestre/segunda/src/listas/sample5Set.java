package listas;

import java.util.ArrayList;

public class sample5Set {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<String>();
        colors.add("rojo");
        colors.add("verde");
        colors.add("azul");
        colors.add("blanco");
        colors.add("amarillo");

        System.out.println("Contenido del vector: ");
        System.out.println(colors);

        //OJO AL MACHAQUE DE SET PELIGROSO
        colors.set(2, "turquesa");
        System.out.println("Contenido del vector después de machacar la posición 2: ");
        System.out.println(colors);
    }
}
