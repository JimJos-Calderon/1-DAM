package Clase9;

import java.util.Scanner;

public class Propuesto11Rafa {

	public static void main(String[] args) {
		
int t,hour,min,sec,oraora;
		
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Dime el tiempo a calcular en segundos: ");
		t = sc.nextInt();

		System.out.println("Vamos a convertir " + t + " segundos a horas, minutos y segundos.");
		
		hour = t/3600;
		oraora = t%3600;
		min = oraora/60;
		oraora = oraora%60;
		sec = oraora;
		
		System.out.println(t+" segundos son: "+hour+" horas, "+min+" minutos y "+sec+" segundos.");
		
		sc.close();
		
		
		
		
		
	}
	
	
	
	
	
}
