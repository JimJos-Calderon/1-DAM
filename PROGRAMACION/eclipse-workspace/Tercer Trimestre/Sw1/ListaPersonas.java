package Sw1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class ListaPersonas implements Serializable {

    private static final String NOMBRE_FICHERO = "DATOS.OBJ";
    ArrayList<Persona> listaPersonas;

    public ListaPersonas() {
        listaPersonas = new ArrayList<>();
    }

    public ListaPersonas(ArrayList<Persona> conjunto) {
        this.listaPersonas = conjunto;
    }

    public void annadirPersona(Persona p) {
        listaPersonas.add(p);
    }

    public void eliminarPersona(int i) {
        listaPersonas.remove(i);
    }

    public void borrarLista() {
        listaPersonas.removeAll(listaPersonas);

    }

    /* Añadir un metodo para guardar la lista en un fichero */
    public static void guardarArrayList(ListaPersonas lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOMBRE_FICHERO))) {
            oos.writeObject(lista);
            System.out.println("ArrayList guardado correctamente en " + NOMBRE_FICHERO);
        } catch (IOException e) {
            System.err.println("Error al guardar el ArrayList: " + e.getMessage());
        }
    }

    /* Añadir un metodo para cargar la lista desde un fichero */
    public static ListaPersonas cargarArrayList() {
        File archivo = new File(NOMBRE_FICHERO);
        if (!archivo.exists()) {
            System.err.println("El archivo " + NOMBRE_FICHERO + " no existe. Se cargará una lista vacía.");
            return new ListaPersonas(); // Devuelve una lista vacía si el archivo no existe
        }
    
        ListaPersonas lista = new ListaPersonas(); // Inicializa una lista vacía por defecto
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            lista = (ListaPersonas) ois.readObject(); // Deserializa un objeto de tipo ListaPersonas
            System.out.println("ListaPersonas cargada correctamente desde " + NOMBRE_FICHERO);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar ListaPersonas: " + e.getMessage());
        }
        return lista; // Devuelve la instancia deserializada de ListaPersonas
    }
    public ArrayList<Persona> obtenerLista() {
        return this.listaPersonas; // Devuelve la lista interna
    }

}
