package ClasesObjetos1;

import java.util.Scanner;

public class Semana {
public static void main(String[] args) {
	char dia;
	Scanner sc=new Scanner(System.in);
	System.out.println("Dime dia: ");
	dia=sc.next().charAt(0);
	
	switch (dia) {
	case 'L','M','X':
		System.out.println("dia chungo...");
	 	break;
	case 'J':
		System.out.println("por fin es jueves......");
		break;
	case 'V':
		System.out.println("festa rachada.....");
		break;
	case 'S','D':
		System.out.println("");
		break;
	default:
		System.out.println("eres tonto tio.");
	
	}
	sc.close();
}

}
