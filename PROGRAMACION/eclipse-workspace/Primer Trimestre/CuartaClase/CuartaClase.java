package CuartaClase;

public class CuartaClase {
	public static void main(String[] args) {

		byte a;
		short b, c = 3;
		int d = -30;
		int e = 0xC125;

		long f = 434123;

		long g = 5L; /* la L en este caso indica Long */

		char car1 = 'c';

		char car2 = 99; /* car1 y car2 son lo mismo porque el 99 en decimal es la ‘c’ */
		System.out.println("char es: " + car2);

		float pi = (float) 3.1416;

		float otro = 3.1416F; /* la F en este caso indica Float */
		float medio = 1 / 2F; /* 0.5 */
		System.out.println("medio es: " + medio);

		double millon = 1e6; /* 1x106 */
		System.out.println("millon es:" + millon);

		double otra = 1 / 2D; /* 0.5 la D en este caso indica Double */
		System.out.println("otra es: " + otra);
	}

}
