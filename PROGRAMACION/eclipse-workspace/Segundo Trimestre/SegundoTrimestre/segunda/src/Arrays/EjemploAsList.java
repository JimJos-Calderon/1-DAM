package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EjemploAsList {
    public static void main(String[] args) {
        String[] colores = { "rojo", "verde", "azul" };
        // es fija
        List<String> listaColores = Arrays.asList(colores);
        // es DINAMICA
        List<String> listaDeColores = new ArrayList<String>(listaColores);

        // no modifica
        // listaColores.add(0, "gris");
        System.out.println("Lista Fija: " + listaColores);

        // SI modifica
        listaDeColores.add(0, "gris");
        System.out.println("Lista dinamica: " + listaDeColores);

        // regreso de nuevo a un array estatico de colores
        // convertir la lista dinamica a un array estatico
        String[] arrayEstaticoColores = listaDeColores.toArray(new String[0]);
        // imprimir el array estatico
        System.out.println("Array estatico: ");
        for (String color : arrayEstaticoColores) {

            System.out.println(color);
        }
        System.out.println("Tamaño nuevo: " + arrayEstaticoColores.length);
    }

}
