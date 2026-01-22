package Tareas;

import java.util.Scanner;

public class CalcularAreaYVolumenDeUnaEsfera {
public static void main(String[] args) {
	
			double radio, pi=Math.PI,area,volumen;
			
			Scanner sc = new Scanner (System.in);
			System.out.println("Introduce el radio de la esfera: ");
			radio= sc.nextDouble();
			
			area= 4*pi*radio*radio;
			volumen= (4*pi*radio*radio*radio)/3;
			
			System.out.println("El area de la esfera es: "+area);
			System.out.println("El volumen de la esfera es: "+volumen);
			sc.close();
			
			
			
		
	}
}
			
		
		