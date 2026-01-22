package SegundaClase;

import java.util.Scanner;

public class SegundaClaseTareaEnClases {
	public static void main(String[] args) {
		int num1,num2, suma;
		Scanner escaner = new Scanner (System.in);
		System.out.println("Introduce tu número");
	num1= escaner.nextInt();
		System.out.println("Introduce tu número");
	num2= escaner.nextInt();
		suma= num1 + num2;
		System.out.println("El resultado es:" + suma);
		escaner.close();
	}

}
