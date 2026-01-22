package Libros;

import java.util.ArrayList;

import Libros.Novela.tipo;

public class SimulaLibro {
    public static void main(String[] args) {
        Libro libro=new Libro("Programacion for dumies", "Dummies");
        libro.setPrecio(10.0f);
        // System.out.println(libro.toString());

        LibroTexto laBiblia = new LibroTexto("La Biblia", "Yisuscraist", "Religion");
        laBiblia.setPrecio(12.5f);
        // System.out.println(laBiblia.toString());

        LibroTextoUni laBiblia2 = new LibroTextoUni("La Biblia 2", "Yisus", "Religion", "Religion");
        laBiblia2.setPrecio(25.5f);
        // System.out.println(laBiblia2.toString());

        Novela dandadan = new Novela("Dandadan", "Yo", tipo.AVENTURAS);
        dandadan.setPrecio(11.2f);
        // System.out.println(dandadan.toString());

        ArrayList<Libro> coleccion= new ArrayList<Libro>();

        coleccion.add(libro);
        coleccion.add(laBiblia);
        coleccion.add(laBiblia2);
        coleccion.add(dandadan);

        for (Libro libro2 : coleccion) {
            System.out.println(libro2.toString());
        }
            
        
    }
}
