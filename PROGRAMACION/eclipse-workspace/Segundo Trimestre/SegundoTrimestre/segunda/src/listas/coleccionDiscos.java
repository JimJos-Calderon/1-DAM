package listas;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class coleccionDiscos {
    static ArrayList<Disco> discos;
    static Scanner sc = new Scanner(System.in);

    public static void crearColeccion() {
        discos = new ArrayList<Disco>();
    }

    public static void iniciaColeccion() {
        // Carga varios discos
        discos.add(new Disco(
                "GASA41", "Wim Mertens", "Maximazing the Audience", "instrumental", 50));
        discos.add(new Disco(
                "FGHQ64", "Metallica", "Black album", "hard rock", 46));
        discos.add(new Disco(
                "TYUI89", "Supersubmarina", "Viento de cara", "pop rock", 42));
    }

    public static void visualizarColeccion() {
        for (Disco d : discos) {
            System.out.println(d.toString());
        }
    }

    // no necesito posicion de insercion en la coleccion
    private static void pedirDatos() {
        System.out.println("Por favor, introduzca los datos del disco.");
        System.out.print("Código: ");
        String codigoIn = sc.nextLine();
        System.out.print("Autor: ");
        String autorIn = sc.nextLine();
        System.out.print("Título: ");
        String tituloIn = sc.nextLine();
        System.out.print("Género: ");
        String generoIn = sc.nextLine();
        System.out.print("Duración: ");
        int duracionIn = Integer.parseInt(sc.nextLine());
        // SE PODRIA CONFIRMAR LOS DATOS ANTES DE INTRODUCIR EL DISCO
        discos.add(new Disco(codigoIn, autorIn, tituloIn,
                generoIn, duracionIn));

        System.out.println("DISCO CREADO CON EXITO");
        System.out.println("=========================");

    }

    private static void borrarDisco() {
        // obtenemos el disco con el metodo buscar
        System.out.println("Por favor, introduzca el CODIGO del disco.");
        System.out.print("Código: ");
        String codigoIn = sc.nextLine();
        // metodo de busqueda
        for (Disco d : discos) {
            // Disco manipulado = d;
            if (d.getCodigo().equals(codigoIn)) {
                System.out.println("Disco encontrado");
                System.out.println(d.toString());
                // ANTES DE BORRAR SE PODRIA PREGUNTAR
                System.out.println("Borrar \n si/no");
                char respuesta = sc.nextLine().charAt(0);
                if (respuesta == 's') {
                    discos.remove(d);
                    System.out.println("Disco borrado!!!!!!");
                }
                return;
            }
        } // Fin for
        System.out.println("Disco no ENCONTRADO");
    }

    private static void modificarDisco() {
        // Disco encontrado = null;
        System.out.println("Por favor, intruzca el CODIGO del disco.");
        System.out.println("Codigo: ");
        String codigoIn = sc.nextLine();
        int cont = 0;

        // metodo de busqueda
        for (Disco d : discos) {
            Disco recorrido = discos.get(cont);
            if (d.getCodigo().equals(codigoIn)) {
                System.out.println("DISCO ENCONTRADO");
                System.out.println(d.toString());

                // MODIFICAR
                modificaDatos(recorrido, cont);
                System.out.println("DISCO MODIFICADO en otro metodo....");
                return;
            } // fin if
            cont++;
        } // fin for
        System.out.println("CODIGO NO ENCONTRADO");

    }

    private static void modificaDatos(Disco d, int cont) {
        System.out.println("Por favor, introduzca los datos del disco.");
        System.out.print("Código: ");
        d.setCodigo(sc.nextLine());
        System.out.print("Autor: ");
        d.setAutor(sc.nextLine());
        System.out.print("Título: ");
        d.setTitulo(sc.nextLine());
        System.out.print("Género: ");
        d.setGenero(sc.nextLine());
        System.out.print("Duración: ");
        d.setDuracion(Integer.parseInt(sc.nextLine()));

        // DEBERIA PREGUNTAR ANTES DE MODIFICAR

        // en la posicion donde modifico seteo un disco
        discos.set(cont, d);

        System.out.println("DISCO MODIFICADO CON EXITO");
        System.out.println("=========================");
    }

    private static void guardarColeccion() {
        /*
         * COMO --> guardo el ARRAY
         * DONDE --> en un fichero
         */
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("misDiscos.bin"))) {
            oos.writeObject(discos);
            System.out.println("Mi coleccion de Discos guardada en archivo binario.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private static void cargarColeccion() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("misDiscos.bin"))) {
            // OJO QUE MACHACAMOS LO QUE HAYA EN DISCO CON LO DEL FICHERO
            discos = (ArrayList<Disco>) ois.readObject();
            System.out.println("ArrayList leido del archivo:");
            for (Disco elemento : discos) {
                System.out.println(elemento);
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {

        crearColeccion();
        iniciaColeccion();
        visualizarColeccion();
        int opcion = 0;

        do {
            System.out.println("\n COLECCION DE DISCOS");
            System.out.println("=========================");
            System.out.println("1. Listado");
            System.out.println("2. Nuevo disco");
            System.out.println("3. Modificar");
            System.out.println("4. Borrar");
            System.out.println("5. Guardar a fichero");
            System.out.println("6. Cargar desde fichero");
            System.out.println("7. Salir");
            System.out.println("Introduzca una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    System.out.println("\nLISTADO");
                    System.out.println("=================");
                    visualizarColeccion();
                    break;
                case 2:

                    System.out.println("\nNUEVO DISCO");
                    System.out.println("=================");
                    // codigo
                    pedirDatos();
                    break;
                case 3:
                    System.out.println("\nMODIFICAR");
                    System.out.println("=================");
                    modificarDisco();
                    break;
                case 4:
                    System.out.println("\nBORRAR");
                    System.out.println("=================");
                    borrarDisco();
                    break;
                case 5:
                    System.out.println("\nGUARDARLA LA COLECCION");
                    System.out.println("=================");
                    // CHEQUEA CODIGO
                    guardarColeccion();
                    break;
                case 6:
                    System.out.println("\nCARGAR LA COLECCION");
                    System.out.println("=================");
                    // CHEQUEA CODIGO
                    cargarColeccion();
                    break;
                case 7:
                    System.out.println("\nABANDONANDO LA GESTION DE LA COLECCION");
                    System.out.println("=================");
                    // OJO IGUAL DEBERIA GUARDAR O AL MENOS PREGUNTAR
                    sc.close();
                    break;
                default:
                    System.out.println("OPCION NO VALIDA");

            }// switch
        } while (opcion != 7);

    }// main

}
