package Practica_examen_2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TestDiscoMapa {
	// crear y mantener una coleccion usando
	static HashMap<String, DiscoMap> discos; // mi coleccion

	static Scanner sc = new Scanner(System.in);

	public static void crearMapa() {
		discos = new HashMap<String, DiscoMap>();
	}

	// mock de discos
	public static void iniciaColeccion() {

		discos.put("ABC123", new DiscoMap("ABC123", "El Fary", "Carabirubí", "METAL", 420));
		discos.put("DEF456", new DiscoMap("DEF456", "El Fary2", "Torito", "METAL", 420));
		discos.put("GHI789", new DiscoMap("GHI789", "El Fary3", "Canción del Fary 3", "METAL", 420));

	}

	public static void visualizarColeccion() {
		for (DiscoMap discoPrint : discos.values()) {
			System.out.println(discoPrint.toString());
		}
	}

	// MAIN
	public static void main(String[] args) {

		// REVISAR
		crearMapa();
		iniciaColeccion();
		visualizarColeccion();
		int option = 0;

		do {// BUCLE DE GESTION DE LA COLECCION
			System.out.println("\nCOLECCION DE DISCOS");
			System.out.println("======================");
			System.out.println("1. LISTADO");
			System.out.println("2. NUEVO DISCO");
			System.out.println("3. MODIFICAR");
			System.out.println("4. BORRAR");
			System.out.println("5. GUARDAR DESDE FICHERO");
			System.out.println("6. CARGAR DESDE FICHERO");
			System.out.println("7. SALIR");
			System.out.println("Introduzca una opción: ");
			option = Integer.parseInt(sc.nextLine());

			switch (option) {
				case 1:// 1-->LISTAMOS
					System.out.println("\nLISTADO");
					System.out.println("==============");
					visualizarColeccion();
					break;
				case 2:// 2-->AÑADE DISCO ¿EN QUE POSICIÓN?
					System.out.println("\nNUEVO DISCO");
					System.out.println("==============");
					pideDatos();
					break;
				case 3: // 3-->MODIFICAR DISCO EXISTENTE
					System.out.println("\nMODIFICAR");
					System.out.println("==============");
					modificaDatos();
					break;
				case 4:// 4-->BORRAR UN DISCO EXISTENTE
					System.out.println("\nBORRAR");
					System.out.println("==============");
					borrarDisco();
					break;
				case 5:// 5-->GUARDAR UN DISCO EXISTENTE
					System.out.println("\nGUARDAR COLECCION");
					System.out.println("==============");
					guardarMapa();
					break;
				case 6:// 6-->CARGAR UN DISCO EXISTENTE
					System.out.println("\nCARGAR COLECCION");
					System.out.println("==============");
					cargarMapa();
					break;
				case 7:// 5-->SALIR
					System.out.println("ABANDONANDO LA GESTION DE LA COLECCION");
					// OJO!IGUAL DEBERIA GUARDAR O AL MENOS PREGUNTAR
					sc.close();
					break;
				default:
					System.out.println("OPCION NO VALIDA");
			}// SWITCH
		} while (option != 7);
	}// FIN-MAIN

	private static void cargarMapa() {
		// COMO --> CARGO EL MAPA Y DONDE --> FICHERO
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("misDiscosMap.bin"))) {
			discos = (HashMap<String, DiscoMap>) ois.readObject();
			System.out.println("Mi coleccion de discos guardada en archivo binario");
			for (Map.Entry<String, DiscoMap> elemento : discos.entrySet()) {
				System.out.println(elemento);
			}

		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	private static void guardarMapa() {
		// COMO --> GUARDO EL ARRAY LIST Y DONDE --> en un FICHERO
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("misDiscosMap.bin"))) {
			oos.writeObject(discos);// se crea el obj y luego se usa
			System.out.println("Mi coleccion de discos guardada en archivo binario");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static void modificaDatos() {

		System.out.println("\nEscribe la clave del disco a modificar");
		String key = sc.nextLine();
		DiscoMap discoAux = discos.get(key);
		System.out.println("Por favor, introduzca los datos del disco.");
		System.out.print("Autor: ");
		discoAux.setAutor(sc.nextLine());
		System.out.print("Título: ");
		discoAux.setTitulo(sc.nextLine());
		System.out.print("Género: ");
		discoAux.setGenero(sc.nextLine());
		System.out.print("Duración: ");
		discoAux.setDuracion(Integer.parseInt(sc.nextLine()));
		discos.replace(key, discoAux);
		System.out.println("Disco creado con exito");
	}

	private static void borrarDisco() {
		System.out.println("Por favor, introduzca el CODIGO del disco. ");
		System.out.println("Código: ");
		String codigoIn = sc.nextLine();
		// METODO DE BUSQUEDA
		for (DiscoMap discoCheck : discos.values()) {
			if (discos.containsKey(codigoIn)) {
				System.out.println("¡DISCO ENCONTRADO!");
				// encontrado = true;
				System.out.println(discoCheck.toString());
				System.out.println("borrar s/n");
				char respuesta = sc.nextLine().charAt(0);
				if (respuesta == 's') {
					discos.remove(codigoIn);
					System.out.println("DISCO BORRADO");
				} // if
				return;
			} // fin if
		} // fin for
		System.out.println("CODIGO NO ENCONTRADO...");
	}

	private static void pideDatos() {
		System.out.println("Por favor, introduzca los datos del disco.");
		System.out.print("Código: ");
		String codigoIn = sc.nextLine();
		// HABRIA QUE VER SI NO REPETIMOS CODIGO
		System.out.print("Autor: ");
		String autorIn = sc.nextLine();
		System.out.print("Título: ");
		String tituloIn = sc.nextLine();
		System.out.print("Género: ");
		String generoIn = sc.nextLine();
		System.out.print("Duración: ");
		int duracionIn = Integer.parseInt(sc.nextLine());
		discos.put(codigoIn, new DiscoMap(codigoIn, autorIn, tituloIn, generoIn, duracionIn));
		System.out.println("Disco creado con exito");
	}

}
