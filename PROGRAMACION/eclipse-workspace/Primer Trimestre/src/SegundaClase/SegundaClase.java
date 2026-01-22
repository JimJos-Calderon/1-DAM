package SegundaClase;

import java.util.Scanner;

public class SegundaClase {
	public static void main(String[] args) {
		System.out.println("Introduce tu nombre: ");

		String nombre;
		Scanner escaner = new Scanner(System.in);
		nombre = escaner.nextLine();
		System.out.println("Hola " + nombre);
		escaner.close();

	}

}
