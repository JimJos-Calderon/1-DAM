import java.util.Scanner;

public class testCoche {
	public static void main(String[] args) {
		// objeto creado con constructor sin parametros

		Coche ferrari = new Coche();
		System.out.println("Ferrari");
		System.out.println(ferrari.toString());

		ferrari.acelera(15);
		System.out.println(ferrari.toString());

		ferrari.acelera(100);
		System.out.println(ferrari.toString());
		ferrari.acelera(15);
		System.out.println(ferrari.toString());
		ferrari.frena(40);
		System.out.println(ferrari.toString());
		ferrari.frena(1000);
		System.out.println(ferrari.toString());

		Coche mercho = new Coche(25);
		System.out.println("Mercho");
		System.out.println(mercho.toString());

		int potito = mercho.getVelocidad();
		System.out.println("la variable potito vale: " + potito);
		Scanner sc = new Scanner(System.in);
		System.out.println("que velocidad quieres para Mercho: ");
		int potita = sc.nextInt();
		mercho.setVelocidad(potita);
		System.out.println(mercho.toString());
		sc.close();
	}

}
