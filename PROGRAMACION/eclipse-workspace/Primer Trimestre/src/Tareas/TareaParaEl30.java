//Area y volumen de un esfera 
package Tareas;


import java.util.Scanner;

public class TareaParaEl30 {

	public static void main(String[] args) {

		double radio;
		double pi = Math.PI;
		double area;
		double volumen;

		Scanner sc = new Scanner(System.in);

		System.out.println("Ingresa el radio de la circunferencia: ");
		radio = sc.nextDouble();

		area = 4 * pi * radio * radio;
		volumen = (4 * pi * radio * radio * radio) / 3;

		System.out.println("El area de la esfera es: " + area);
		System.out.println("El volumen de la esfera es: " + volumen);

		sc.close();

	}

}
