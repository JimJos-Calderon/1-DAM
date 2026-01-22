package listas;

import java.util.ArrayList;
import java.util.Comparator;

public class ordenGatos {
    public static void main(String[] args) {

        ArrayList<Gato> camada = new ArrayList<Gato>();

        camada.add(new Gato("Garfield", "naranja", "mestizo"));
        camada.add(new Gato("Pepe", "gris", "angora"));
        camada.add(new Gato("Mauri", "blanco", "manx"));
        camada.add(new Gato("Ulises", "marrón", "persa"));
        camada.add(new Gato("Adán", "negro", "angora"));

        camada.sort((g1, g2) -> g1.getNombre().compareTo(g2.getNombre()));
        
        camada.sort(Comparator.comparing(Gato::getNombre));
        // Collections.sort(camada);


        System.out.println("\nDatos de los gatos ordenados por nombre:");

        for (Gato gatoAux : camada) {
            System.out.println(gatoAux + "\n");
        }
    }
}
