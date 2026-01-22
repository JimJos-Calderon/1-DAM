package Potter;

import java.util.ArrayList;

public class Biblioteca {
    String nombre;
    ArrayList<Libro> coleccion;

    Biblioteca(String nombre) {
        this.nombre = nombre;
        coleccion = new ArrayList<Libro>();
    }

    void addLibro(Libro libro) {
        coleccion.add(libro);

    }

    void listarLibros() {
        for (int i = 0; i<coleccion.size(); i++) {
            Libro libro = (Libro) coleccion.get(i);
            libro.imprimir();
        }
    }

}
