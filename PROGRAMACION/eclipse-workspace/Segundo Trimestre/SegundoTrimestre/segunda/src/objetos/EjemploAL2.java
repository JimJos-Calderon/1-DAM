package objetos;

import java.util.ArrayList;
import java.util.Iterator;

public class EjemploAL2 {
    // recorido con Iterator
    public static void main(String[] args) {
        // Crea un ArrayList para almacenar nombres
        ArrayList<String> nombres = new ArrayList<>();

        // Agregar elementos al ArrayList
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Marta");
        nombres.add("Pedro");
        nombres.add("Lucía");
        nombres.add("Sofía");
        nombres.add("Javier");

        // -----------------------------
        // Mostrar los elementos usando un Iterator
        // En general para objetos "Simples" no hace falta

        System.out.println("Lista original");
        Iterator<String> iterator = nombres.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        // -----------------------------
        //Usar el Iterator para eliminar todos los nombres que empiezan con 'L'
        //esto si que renta
        iterator=nombres.iterator();//reiniciar el iterador
        while (iterator.hasNext()) {
            String nombre= iterator.next();
            if (nombre.startsWith("L")) {//Si el nombre empieza con 'L'
                iterator.remove();//Elimina el nombre
            }
        }


        //------------------------------
        //Mostrar los elementos después de la eliminación
        System.out.println("\nLista después de eliminar los nombres que empiezan con 'L': ");
        iterator=nombres.iterator();//Reinicia el iterador nuevamente
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

}
