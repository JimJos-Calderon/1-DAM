package QuintaClase;

import java.util.Scanner;

public class QuintaClase {
	public static void main(String[] args) {
		int dividendo, divisor, cociente, resto;
		Scanner sc = new Scanner(System.in);

		System.out.println("Dame un dividendo: ");
		dividendo = sc.nextInt();

		System.out.println("Dame un divisor: ");
		divisor = sc.nextInt();

		cociente = dividendo / divisor;
		resto = dividendo % divisor;
		
		System.out.println("Al dividir: "+dividendo);
		System.out.println("Entre: "+divisor);
		System.out.println("El cociente es: "+cociente);
		System.out.println("El resto es: "+resto);
		
		double divid=dividendo;
		double divis=divisor;
		System.out.println("La division si fuesen dobles seria: "+(divid/divis));
		sc.close();

	}

}
