package TerceraClase;

import java.util.Scanner;

public class TerceraClasePotenciaConMetodo {
	public static int potencia (int base, int exponente) {
		//algoritmo de potenciacion
		int auxiliar;
			auxiliar= (int) Math.pow(base, exponente);
			return auxiliar;
		}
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
						
				//FALTA UN POCO DE CODIGO 
				potencia= potencia(base, exponente);
											
				//salida del resultado
				System.out.println("La potencia de "+base+" elevado a "+exponente+" es "+potencia);
				sc.close();
		}
}
