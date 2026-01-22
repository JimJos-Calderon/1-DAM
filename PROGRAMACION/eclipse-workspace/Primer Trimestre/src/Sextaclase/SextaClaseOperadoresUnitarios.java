package Sextaclase;

import java.util.Scanner;

public class SextaClaseOperadoresUnitarios {
public static void main(String[] args) {

	
	int m, n;
	Scanner sc = new Scanner(System.in);
	System.out.println("Dame un entero m: ");
	m = sc.nextInt();
	System.out.println("Dame un entero n");
	n = sc.nextInt();
	
	System.out.println("m es: " + m + " y n es: " + n);
	System.out.println("---------------------");
		
	
	m++;
	System.out.println("m ahora es: "+m);
	n--;
	System.out.println("n ahora es: "+n);
	
	//m= 	m+2;
	m+=2;
	System.out.println("m ahora es: "+m);
		
	//n= n-5;
	n-=5;
	System.out.println("n ahora es: "+n);
	
	sc.close();
	
}
}
