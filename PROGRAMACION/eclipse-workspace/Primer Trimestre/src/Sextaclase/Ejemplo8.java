package Sextaclase;

import java.util.Scanner;

public class Ejemplo8 {
	public static void main(String[] args) {
		int m, n;
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un entero m: ");
		m = sc.nextInt();
		System.out.println("Dame un entero n");
		n = sc.nextInt();
		
		System.out.println("m es: " + m + " y n es: " + n);
		System.out.println("---------------------");
		
		m *= n;
		System.out.println("m es: " + m);
		m /= n;
		System.out.println("m es: " + m);
		m %= n;
		System.out.println("m es: " + m);
		m += n;
		System.out.println("m es: " + m);
		m -= n;
		System.out.println("m es: " + m);
		sc.close();
	}

}
