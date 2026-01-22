package CuartaClase;

import java.util.Scanner;

public class CuartaClaseCalcularAreaYPerimetro {
	public static void main(String[] args) {
		


		double base, altura, perimetro, area;
		Scanner sc = new Scanner(System.in);

		System.out.println("Introduce la base:");
		base = sc.nextDouble();

		System.out.println("Introduce la altura: ");
		altura = sc.nextDouble();

		perimetro = 2 * (base + altura);
		area = base * altura;
		System.out.println("El area es: " + area);
		System.out.println("El perimetro es: " + perimetro);
		sc.close();

}

}
