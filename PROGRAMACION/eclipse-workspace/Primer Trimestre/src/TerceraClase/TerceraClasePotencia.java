package TerceraClase;

import java.util.Scanner;

public class TerceraClasePotencia {

	public static void main(String[] args) {
		//variables
		int base,exponente,potencia;
		
		//para importar ctrl+shift+o
		
		Scanner sc = new Scanner (System.in);
		
		//pedir y almacenar la base
		System.out.println("Dame una base:");
		base= sc.nextInt();
		
		//pedir y almacenar el exponente
		System.out.println("Dame el exponente.");
		exponente= sc.nextInt();
		
		//algoritmo de potenciacion
		potencia= (int) Math.pow(base, exponente);
		
		//salida del resultado
		System.out.println("La potencia de "+base+" elevado a "+exponente+" es "+potencia);
		sc.close();
				
	}
}
