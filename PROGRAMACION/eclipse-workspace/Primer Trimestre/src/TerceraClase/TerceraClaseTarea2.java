package TerceraClase;

import java.util.Scanner;

public class TerceraClaseTarea2 {
	public static int suma (int num1,int num2) {
		int resultado;
	resultado=  num1 + num2;
	return resultado; 
				}
	public static void main(String[] args) {
		int num1,num2, suma;
		Scanner escaner = new Scanner (System.in);
		System.out.println("Introduce tu número");
	num1= escaner.nextInt();
		System.out.println("Introduce tu número");
	num2= escaner.nextInt();
		suma= suma(num1, num2);
		System.out.println("El resultado es:" + suma);
		escaner.close();
	}
	
	
	
	

}
	
