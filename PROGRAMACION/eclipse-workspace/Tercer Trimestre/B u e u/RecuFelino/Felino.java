package RecuFelino;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Scanner;

public class Felino implements Serializable{
	
	private String nombre;
	private String especie;
	private int edad;
	private String colorPelaje;
	protected static int numeroEjemplares;
	private int id;

	public Felino(String esp, int ed, String color) {
		especie = esp;
		edad = ed;
		colorPelaje = color;
		numeroEjemplares++;
		id = numeroEjemplares;
	}
	

	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getEspecie() {
		return especie;
	}


	public void setEspecie(String especie) {
		this.especie = especie;
	}


	public int getEdad() {
		return edad;
	}


	public void setEdad(int edad) {
		this.edad = edad;
	}


	public String getColorPelaje() {
		return colorPelaje;
	}


	public void setColorPelaje(String colorPelaje) {
		this.colorPelaje = colorPelaje;
	}


	public static int getNumeroEjemplares() {
		return numeroEjemplares;
	}


	public static void setNumeroEjemplares(int numeroEjemplares) {
		Felino.numeroEjemplares = numeroEjemplares;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}
	
	public static void escribirArchivo(String cosas) {
		FileWriter archivo = null;
		PrintWriter impresor = null;

		try {
			System.out.println("\nCreando fichero, por favor espere....");
			archivo = new FileWriter("Felino.txt");//lo crea en el directorio raiz del proyecto
			impresor = new PrintWriter(archivo);
				impresor.println(cosas);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (archivo != null)
					archivo.close();
				System.out.println("Cerrando fichero, esto puede llevar horas, por favor espere...");
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
	}
	

	public static void leerArchivo() {
		Scanner sc = new Scanner(System.in);

		System.out.println("introduce nombre del archivo con la extension .txt");
		String nombreArchivo = sc.nextLine();// define el nombre del archivo a leer
		// ESTA EN LA RAIZ DONDE ESTA EL SRC DE PROYECTO

		FileInputStream archivo;// define flujo de datos

		InputStreamReader conversor;// definicion flujo de lectura

		BufferedReader filtro;// definicion bufer

		String linea;

		try {
			archivo = new FileInputStream(nombreArchivo);
			conversor = new InputStreamReader(archivo);
			filtro = new BufferedReader(conversor);
			linea = filtro.readLine();
			while (linea != null) {
				System.out.println(linea.toUpperCase());// imprime una linea
				linea = filtro.readLine();// leer siguiente linea
			}
			filtro.close();// cierra el archivo
		} catch (FileNotFoundException e) {
			System.err.println("No se encontro el archivo -> " + e.getMessage());
		} catch (IOException e) {
			System.err.println("Errror de E/S -> " + e.getMessage());
		}
	}


	@Override
	public String toString() {
		return "Felino [nombre=" + nombre + ", especie=" + especie + ", edad=" + edad + ", colorPelaje=" + colorPelaje
				+ ", id=" + id + "]";
	}


	
}
