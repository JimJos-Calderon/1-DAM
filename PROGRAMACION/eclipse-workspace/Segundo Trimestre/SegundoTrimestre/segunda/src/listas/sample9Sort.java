package listas;

import java.util.ArrayList;

public class sample9Sort {

    public static void main(String[] args) {
        ArrayList<Gato> jauria = new ArrayList<Gato>();
        jauria.add(new Gato("Garfield", "naranja", "mestizo"));
        jauria.add(new Gato("Pepe", "gris", "angora"));
        jauria.add(new Gato("Mauri", "blanco", "manx"));
        jauria.add(new Gato("Ulises", "marrón", "persa"));
        System.out.println("\nDatos de los gatos:\n");
        for (Gato gatoAux : jauria) {
            System.out.println(gatoAux + "\n");
        }
         jauria.sort(null);        // no necesito comparator
         System.out.println(jauria);

    }

}
