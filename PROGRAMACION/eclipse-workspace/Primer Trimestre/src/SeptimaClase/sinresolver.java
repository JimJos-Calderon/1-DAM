package SeptimaClase;

import java.util.Scanner;

public class sinresolver {

	public static char getLetras() {

		char arturito;
		arturito = 'a';
		// System.out.println(arturito);

		double azar = Math.random();
		// System.out.println(azar);

		double mayor = azar * 26;
		// System.out.println(mayor);

		int recortes = (int) mayor;
		// System.out.println(recortes);

		arturito += recortes;
		// System.out.println(arturito);

		return arturito;

		// return (char) (Math.random() * 26 + 'a');
	}

	public static void main(String[] args) {
		int veces = 0;
		char letra= ' ';
		int contador=0;
		char segundaletra= ' ';
		int otrocontador=0;
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("cuantas letras quieres generar hoy: ");
		veces = sc.nextInt();
		System.out.println("dime que letrita quieres que cuente: ");
		letra=sc.next().charAt(0);
		
		System.out.println("quieres contar la letra: "+letra);
		System.out.println("cual es la segunda letra: "+segundaletra);
		segundaletra=sc.next().charAt(0);
	
		
		
		for (int i = 0; i < veces; i++) {
		char aux=getLetras();
		System.out.println("He generado: "+ aux);
		
		
		if (aux==letra) {
		contador++;}
		//cierre de for
		
		
		if (aux==segundaletra) { 
			otrocontador++;}
		}
		
		System.out.println("la letra: "+letra+" aparece: "+contador+" veces");
		System.out.println("la segunda letra: "+segundaletra+ " aparece: "+otrocontador+ " veces");
		
		

		//System.out.println("fin");
		
		sc.close(); 
		/* System.out.println(getLetras()); System.out.println(getLetras());
		 * System.out.println(getLetras());
		 */
	}

}

