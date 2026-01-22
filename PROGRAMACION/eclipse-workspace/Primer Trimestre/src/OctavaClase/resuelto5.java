package OctavaClase;

import java.util.Scanner;

/*5. Dentro de una clase joven tenemos las variables enteras edad, nivel_de_estudios e ingresos.
Necesitamos almacenar en la variable booleana jasp el valor:
– Verdadero. Si la edad es menor o igual a 28, el nivel_de_estudios es mayor que tres y los ingresos superan
los 28.000 (euros).
– Falso. En caso contrario.*/

public class resuelto5 {
	public static void main(String[] args) {
		int edad, nivel, ingresos;
		boolean jasp;

		Scanner sc = new Scanner(System.in);
		System.out.println("dime edad: ");
		edad = sc.nextInt();

		System.out.println("dime nivel:	");
		nivel = sc.nextInt();

		System.out.println("dime ingresos: ");
		ingresos = sc.nextInt();

		if ((edad <= 28) && (nivel > 3) && (ingresos > 28000)) {
			jasp = true;
		} else {
			jasp = false;
		}
		
		System.out.println("eres un jasp??? "+jasp);
		sc.close();
	}

}
