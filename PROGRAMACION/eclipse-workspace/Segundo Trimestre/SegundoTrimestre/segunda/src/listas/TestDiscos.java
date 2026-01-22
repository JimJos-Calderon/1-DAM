package listas;

import java.util.Scanner;

public class TestDiscos {
    static Diego[] discos;
    static Scanner sc = new Scanner(System.in);

    public static void crearColeccion() {
        discos = new Diego[100];
    }

    public static void iniciaColeccion() {
        // Carga varios discos
        discos[0] = new Diego(
                "GASA41", "Wim Mertens", "Maximazing the Audience", "instrumental", 50);
        discos[1] = new Diego(
                "FGHQ64", "Metallica", "Black album", "hard rock", 46);
        discos[2] = new Diego(
                "TYUI89", "Supersubmarina", "Viento de cara", "pop rock", 42);
    }

    public static void visualizarColeccion() {
        for (Diego d : discos) {
            if (d != null) {
                System.out.println(d.toString());
            }

        }
    }

    private static void insertaDiego() {
        int contador = 0;
        for (Diego d : discos) {
            if (d != null) {
                // System.out.println(d.toString());
                contador++;
            } else {
                System.out.println("INDICE LIBRE: " + contador);
                break;
            }

        }
        // pedir los datos del disco e insertar en esa posicion
        pedirDatos(contador);
    }

    private static void pedirDatos(int contador) {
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
        discos[contador] = new Diego(codigoIn, autorIn, tituloIn,
                generoIn, duracionIn);

        System.out.println("DISCO CREADO CON EXITO");
        System.out.println("=========================");

    }

    /*
     * private static Diego buscarDisco() throws NullPointerException {
     * Diego encontrado = null;
     * System.out.println("Por favor, introduzca el CODIGO del disco.");
     * System.out.print("Código: ");
     * String codigoIn = sc.nextLine();
     * for (int j = 0; j < discos.length; j++) {
     * 
     * Diego recorrido = discos[j];
     * if (recorrido != null && recorrido.getCodigo().equals(codigoIn)) {
     * System.out.println("Disco encontrado");
     * System.out.println(recorrido.toString());
     * encontrado = recorrido;
     * return encontrado;
     * }
     * } // Fin for
     * System.out.println("Disco no ENCONTRADO");
     * return encontrado;
     * }
     */

    private static void modificaDatos(Diego d, int j) {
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

        // en la posicion donde modifico seteo un disco
        discos[j] = d;

        System.out.println("DISCO CREADO CON EXITO");
        System.out.println("=========================");
    }

    private static void modificarDisco() {
        Diego encontrado = null;
        boolean esta = false;
        System.out.println("Por favor, intruzca el CODIGO del disco.");
        System.out.println("Codigo: ");
        String codigoIn = sc.nextLine();
        // metodo de busqueda
        for (int j = 0; j < discos.length; j++) {
            if (discos[j] != null && discos[j].getCodigo().equals(codigoIn)) {
                System.out.println("DISCO ENCONTRADO");
                System.out.println(discos[j].toString());
                encontrado = discos[j];
                esta = true;
                // MODIFICAR
                modificaDatos(encontrado, j);
                System.out.println("DISCO MODIFICADO viene de otro lado");
                break;

            } // fin if
        } // fin for
        if (!esta) {
            System.out.println("CODIGO NO ENCONTRADO");
        }

    }

    private static void borrarDisco() {
        boolean encontrado = false;
        // obtenemos el disco con el metodo buscar
        System.out.println("Por favor, introduzca el CODIGO del disco.");
        System.out.print("Código: ");
        String codigoIn = sc.nextLine();
        // metodo de busqueda
        for (int j = 0; j < discos.length; j++) {
            // Diego recorrido = discos[j];
            if (discos[j] != null && discos[j].getCodigo().equals(codigoIn)) {
                System.out.println("Disco encontrado");
                encontrado = true;
                System.out.println(discos[j].toString());
                // ANTES DE BORRAR SE PODRIA PREGUNTAR
                System.out.println("Borrar \n si/no");
                char respuesta = sc.nextLine().charAt(0);
                if (respuesta == 's') {
                    discos[j] = null;
                    System.out.println("Disco borrado!!!!!!");
                    break;

                }
            }
        } // Fin for
        if (!encontrado) {

            System.out.println("Disco no ENCONTRADO");
        }

    }

    public static void main(String[] args) {

        crearColeccion();
        iniciaColeccion();
        visualizarColeccion();
        int opcion = 0;
        /*
         * bucle de gestion de la coleccion
         * 1 --> listamos
         * 2--> añadir diego ¿en que posicion??
         * 3-->modificar diego existente
         * 4--> borrar un diego existente
         * 5--> salir
         */
        do {
            System.out.println("\n COLECCION DE DISCOS");
            System.out.println("=========================");
            System.out.println("1. Listado");
            System.out.println("2. Nuevo disco");
            System.out.println("3. Modificar");
            System.out.println("4. Borrar");
            System.out.println("5. Salir");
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
                    insertaDiego();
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
                    System.out.println("\nABANDONANDO LA GESTION DE LA COLECCION");
                    System.out.println("=================");
                    sc.close();
                    break;
                default:
                    System.out.println("OPCION NO VALIDA");
            }// switch
        } while (opcion != 5);

    }

}
