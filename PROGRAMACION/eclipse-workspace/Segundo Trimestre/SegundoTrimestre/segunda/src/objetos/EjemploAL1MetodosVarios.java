package objetos;

import java.util.ArrayList;
import java.util.Comparator;

public class EjemploAL1MetodosVarios implements Comparator<String> {
    public static void main(String[] args) {
        // Crea un ArrayList para almacenar nombres
        ArrayList<String> nombres = new ArrayList<>();

        // Agregar elementos al ArrayList
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Marta");

        // Mostrar todos los elementos delArrayList
        System.out.println("Lista de nombres");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
        // --------------------------------------------
        // criterio de ordenamiento con expresion lambda
        nombres.sort((o1, o2) -> o1.compareTo(o2));
        System.out.println("-------------Sort");
        System.out.println(nombres);
        // criterio de ordenamiento con comparator
        // Ordenar alfabeticamente usando un Comparator

        System.out.println("------------- natural order");
        nombres.sort(Comparator.naturalOrder());
        System.out.println(nombres);
        System.out.println("------------- reverse order");
        nombres.sort(Comparator.reverseOrder());
        System.out.println(nombres);
        System.out.println("-------------");
        // --------------------------------------------
        // Acceder a un elemento por su indice
        System.out.println("\nEl primer nombre es: " + nombres.get(0));
        // for para visualizar
        for (int i = 0; i < nombres.size(); i++) {
            String elemento = nombres.get(i);
            System.out.println("El elmento " + i + " de la lista de nombres es: " + elemento.toUpperCase());

        }
        // ------------------------------------------
        // modificar un elemento
        nombres.set(2, "Lucía");// cambia "Carlos" por "lucia" ojo chequea antes de set
        System.out.println("\nLista después de modificar el tercer elemento");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
        // ------------------------------------------
        // Elimina un elemento por su índice
        nombres.remove(1);// Elimina "Luis"
        System.out.println("\nLista después de eliminar el segundo elemento: ");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
        // ------------------------------------------
        // Verifica si el ArrayList contiene un elemento
        if (nombres.contains("Carlos")) {
            System.out.println("\nCarlos esrá en la lista.");
        } else {
            System.out.println("\nCarlos no está en la lista.");
        }
        // ------------------------------------------
        // obtener el tamaño del ArrayList
        System.out.println("\nEl tamaño del ArayList es: " + nombres.size());
        // ------------------------------------------
        // Colocar una cadena en una posicion
        nombres.add(2,"Angel");
        System.out.println("\nLista después de añadir el index 2: ");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
        // ------------------------------------------
        // Limpiar todos los elementos del ArrayList
        nombres.clear();
        System.out.println("\n¿El ArrayList está vacío?" + nombres.isEmpty());

        //-------------------------------------------
        nombres.add(null);
        nombres.add(null);

        System.out.println(nombres);
        System.out.println(nombres.size());
        nombres.add("Maruxa");
        System.out.println(nombres);

    }

    @Override
    public int compare(String s1, String s2) {
        return s1.compareTo(s2);
    }
}
