import java.util.Scanner;

public class ResueltoTemperatura {
	/**
	 * Fahrenheit a Celsius C = (F - 32)/l,8 Celsius a Fahrenheit F = (1,8)C + 32
	 */

	public static double celsiusToFarenheit(double temp) {
		return (1.8) * temp + 32;
	}

	public static double farenheitToCelsius(double temp) {
		return (temp - 32) / 1.8;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int resp;
		double aux;
		System.out.println("Que conversion desea?");
		boolean sigue = true;
		do {
			System.out.println("1 para cent a fahr");
			System.out.println("2 para fahr a cent");
			resp = sc.nextInt();

			switch (resp) {
			case 1:
				System.out.println("Conversor de Cent a Fahr");
				System.out.println("introduce temperatura en C");
				aux = sc.nextDouble();
				System.out.println("En Farenheit es: " + celsiusToFarenheit(aux));
				break;
			case 2:
				System.out.println("Conversor de Fahr a Cent");
				System.out.println("introduce temperatura en F");
				aux = sc.nextDouble();
				System.out.println("En Celcius es: " + farenheitToCelsius(aux));
				break;
			default:
				System.out.println("Opcion no valida GILIPOLLAS");

			}// fin switch
			System.out.println("Quiere continuar (s/n): ");
			char ans = sc.next().charAt(0);
			if (ans == 'n') {
				sigue = false;
			}
		} while (sigue);
		System.out.println("Bye");
		sc.close();
	}// fin main
}// fin clase
