
import java.util.Scanner;

public class Rebajas {

	public static double calculaPorcentaje(double antes, double despues) {

		double aux = antes - despues;
		double coci = aux / antes;
		return coci * 100; // para ser porcentaje

	}

	public static double calculaPrecioFinal(double antes, double porcentaje) {

		double aux = 0;
		aux = 1 - (porcentaje / 100);
		return antes * aux;

	}

	public static double calculaPrecioInicial(double despues, double porcentaje) {

		double aux = porcentaje * 100;
		double coci = aux / despues;
		return coci;

	}

	public static void main(String[] args) {

		int tipo;
		Scanner keyboard = new Scanner(System.in);
		boolean sigue = true;

		do {
			System.out.println("¿Qué quieres calcular?");
			System.out.println("1. Porcentaje");
			System.out.println("2. Precio final");
			System.out.println("3. Precio inicial");
			tipo = keyboard.nextInt();

			switch (tipo) {
				case 1: {

					double uno, dos;
					System.out.println("Introduce el precio original:");
					uno = keyboard.nextDouble();
					System.out.println("Introduce el precio final:");
					dos = keyboard.nextDouble();

					System.out.println("El porcentaje de dto. es: " + calculaPorcentaje(uno, dos) + "%");

					break;
				}
				case 2: {

					double ori, por;
					System.out.println("Introduce el precio original:");
					ori = keyboard.nextDouble();
					System.out.println("Introduce el porcentaje:");
					por = keyboard.nextDouble();
					System.out.println("El precio final es: " + calculaPrecioFinal(ori, por));

					break;
				}
				case 3: {

					double fin, por;
					System.out.println("Introduce el precio final:");
					fin = keyboard.nextDouble();
					System.out.println("Introduce el porcentaje:");
					por = keyboard.nextDouble();
					System.out.println("El precio inicial es: " + calculaPrecioInicial(fin, por));

					break;
				}
				default:
					System.out.println("Esa opción no se encuentra disponible.");
					break;

			}

			System.out.println("¿Quieres continuar?(Y/N)");
			char cont = keyboard.next().charAt(0);
			if (cont == 'N') {
				sigue = false;
			}

		} while (sigue);
		keyboard.close();
	}

}
