package Sextaclase;

import java.util.Scanner;

public class SextaClaseEjemploOperadoresRelacionales {
	public static void main(String[] args) {

		int m, n;
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame un entero m: ");
		m = sc.nextInt();
		System.out.println("Dame un entero n");
		n = sc.nextInt();
		boolean res;
		System.out.println("m es: "+m + " y n es: "+n);
		System.out.println("---------------------");
		res = m > n;// res=false
		System.out.println("m mayor que n:" + res);
		res = m < n;// res=true
		System.out.println("m menor que n:" + res);
		res = m >= n;// res=false
		System.out.println("m mayor o igual que n:" + res);
		res = m <= n;// res=true
		System.out.println("m menor o igual que n:" + res);
		res = (m == n);// res=false
		System.out.println("m igual que n:" + res);
		res = (m != n);// res=true
		System.out.println("m distinto que n:" + res);
		System.out.println("fin!!!");
		sc.close();

	}
}
