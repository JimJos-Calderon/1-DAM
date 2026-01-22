package TerceraClase;

import java.util.Scanner;

public class TerceraClasePotenciaConMetodoBucle {
	public static int potenciaDistinta (int base, int exponente) {
		// algoritmo de potenciacion
		int auxiliar= 1; //neutro del producto
		System.out.println(auxiliar);
		// Estructura del bucle for
	    for(int i = 0; i < exponente; i++) {
	    System.out.println("Pasada "+i);
	    auxiliar= auxiliar*base;
	    System.out.println(auxiliar);
	   
	    }
		
		return auxiliar;
	}

	public static void main(String[] args) {
		// variables
		int base, exponente, potencia;

		// para importar ctrl+shift+o

		Scanner sc = new Scanner(System.in);

		// pedir y almacenar la base
		System.out.println("Dame una base:");
		base = sc.nextInt();

		// pedir y almacenar el exponente
		System.out.println("Dame el exponente.");
		exponente = sc.nextInt();

		// FALTA UN POCO DE CODIGO
		potencia = potenciaDistinta(base, exponente);

		// salida del resultado
		System.out.println("La potencia de " + base + " elevado a " + exponente + " es " + potencia);
		sc.close();
	}

}
