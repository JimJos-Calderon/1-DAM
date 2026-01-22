package OctavaClase;

import java.util.Arrays;
import java.util.Scanner;

public class Propuesto8 {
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
		int contador =0; 
		
		Scanner sc = new Scanner(System.in);
		System.out.println("cuantas letras quieres generar hoy: ");
		veces = sc.nextInt();
		//array
		char [] letras= new char [veces];
		
		System.out.println("vamos a contar las vocales");
		
		
		for (int i = 0 ; i < veces; i++) {
		
		char aux=getLetras();
		
		letras [i]=aux;
		if (aux == 'a'||aux=='e'||aux=='i'||aux=='o'||aux=='u') {
		contador++;}
		//cierre de for
		
		}
		
System.out.println("hay un total de: "+ contador+" vocales");
System.out.println("hay un total de: "+(veces-contador+" consonantes"));
System.out.println(Arrays.toString(letras));
System.out.println("Fin.");

		
		

		//System.out.println("fin");
		
		sc.close(); 
		/* System.out.println(getLetras()); System.out.println(getLetras());
		 * System.out.println(getLetras());
		 */
	}
}
