package ExamenSegundoTrimestreJimmyCalderon;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Ejercicio4A  {
    static ArrayList<DVD> peli;
    static Scanner sc = new Scanner(System.in);

    public static void crearColeccion() {
        peli = new ArrayList<DVD>();
    }

    public static void iniciaColeccion() {
        // Carga varios discos
        peli.add(new DVD("Anabelle", "Jimmy", 2025, "comedia"));
    }

    public static void visualizarColeccion() {
        for (DVD d : peli) {
            System.out.println(d.toString());
        }
    }

    private static void pedirDatos() {
        System.out.println("Por favor, introduzca los datos de la peli");
        System.out.print("Titulo: ");
        String tituloIn = sc.nextLine();
        System.out.print("Director: ");
        String directorIn = sc.nextLine();
        System.out.print("Año: ");
        int anioIn = Integer.parseInt(sc.nextLine());
        System.out.print("Género: ");
        String generoIn = sc.nextLine();

        // SE PODRIA CONFIRMAR LOS DATOS ANTES DE INTRODUCIR EL DISCO
        peli.add(new DVD(tituloIn, directorIn, anioIn,
                generoIn));

        System.out.println("PELI CREADA CON EXITO");
        System.out.println("=========================");

    }

    private static void borrarDVD() {
        // obtenemos el disco con el metodo buscar
        System.out.println("Por favor, introduzca el TITULO de la pelicula.");
        System.out.print("TITULO: ");
        String tituloIn = sc.nextLine();
        // metodo de busqueda
        for (DVD d : peli) {
            // Disco manipulado = d;
            if (d.getTitulo().equals(tituloIn)) {
                System.out.println("peli encontrada");
                System.out.println(d.toString());
                // ANTES DE BORRAR SE PODRIA PREGUNTAR
                System.out.println("Borrar \n si/no");
                char respuesta = sc.nextLine().charAt(0);
                if (respuesta == 's') {
                    peli.remove(d);
                    System.out.println("peli borrada!!!!!!");
                }
                return;
            }
        } // Fin for
        System.out.println("peli no ENCONTRADA");
    }

    private static void buscarDVD() {
        // Disco encontrado = null;
        System.out.println("Por favor, intruzca el TITULO de la peli.");
        System.out.println("TITULO: ");
        String tituoloIn = sc.nextLine();

        // metodo de busqueda
        for (DVD d : peli) {
            if (d.getTitulo().equals(tituoloIn)) {
                System.out.println("PELI ENCONTRADA");
                System.out.println(d.toString());

            }
        } // fin for

    }

    private static void guardarColeccion() {
        /*
         * COMO --> guardo el ARRAY
         * DONDE --> en un fichero
         */
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("misPelis.bin"))) {
            oos.writeObject(peli);
            System.out.println("Mi coleccion de Pelis guardada en archivo binario.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private static void cargarColeccion() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("misPelis.bin"))) {
            // OJO QUE MACHACAMOS LO QUE HAYA EN DISCO CON LO DEL FICHERO
            peli = (ArrayList<DVD>) ois.readObject();
            System.out.println("ArrayList leido del archivo:");
            for (DVD elemento : peli) {
                System.out.println(elemento);
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

    }

    private static void ordenarColeccion() {
        Collections.sort(peli, (d1, d2) -> d1.getAnio() - d2.getAnio());
        System.out.println("pelis ordenadas por año");
        
    }

    public static void main(String[] args) {

        crearColeccion();
        iniciaColeccion();
        visualizarColeccion();
        int opcion = 0;

        do {
            System.out.println("\n COLECCION DE PELIS");
            System.out.println("=========================");
            System.out.println("1. Añadir un DVD");
            System.out.println("2. Mostrar todos los DVDs");
            System.out.println("3. Buscar un DVD por titulo");
            System.out.println("4. Eliminar un DVD por titulo");
            System.out.println("5. Ordenar la coleccion por año");
            System.out.println("6. Guardar Colección a fichero");
            System.out.println("7. Recuperar Colección de fichero");
            System.out.println("8. Salir");
            System.out.println("Introduzca una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:

                    System.out.println("\nNUEVO DISCO");
                    System.out.println("=================");
                    // codigo
                    pedirDatos();
                    break;
                case 2:
                    System.out.println("\nLISTADO");
                    System.out.println("=================");
                    visualizarColeccion();
                    break;
                case 3:
                    System.out.println("\nBUSCAR");
                    System.out.println("=================");
                    buscarDVD();
                    break;
                case 4:
                    System.out.println("\nBORRAR");
                    System.out.println("=================");
                    borrarDVD();
                    break;
                case 5:
                    System.out.println("\nORDENAR LA COLECCION");
                    System.out.println("=================");
                    ordenarColeccion();
                    break;
                case 6:
                    System.out.println("\nGUARDARLA LA COLECCION");
                    System.out.println("=================");
                    // CHEQUEA CODIGO
                    guardarColeccion();
                    break;
                case 7:
                    System.out.println("\nCARGAR LA COLECCION");
                    System.out.println("=================");
                    // CHEQUEA CODIGO
                    cargarColeccion();
                    break;
                case 8:
                    System.out.println("\nABANDONANDO LA GESTION DE LA COLECCION");
                    System.out.println("=================");
                    // OJO IGUAL DEBERIA GUARDAR O AL MENOS PREGUNTAR
                    sc.close();
                    break;
                default:
                    System.out.println("OPCION NO VALIDA");

            }// switch
        } while (opcion != 8);
    }// main

   
}
