package ComprasA;

import java.io.FileWriter;
import java.io.PrintWriter;

public class Main {

	public static void main(String[] args) {
		Producto pro1 = new Producto(1, "leche xd", "es leche");
		Producto pro2 = new Producto(2, "bolleria", "rellenos de crema");
		Producto pro3 = new Producto(3, "gambas", "gamba Freskisima");
		Producto pro4 = new Producto(4, "leche", "leche (es vegano)");
		Producto pro5 = new Producto(5, "panceta", "es de verdad");
		Producto pro6 = new Producto(6, "chorizo", "gallego gallego");

		Orden orden = new Orden(1);

		orden.anadirItem(1, pro1);
		orden.anadirItem(2, pro2);
		orden.anadirItem(3, pro3);
		orden.anadirItem(4, pro4);
		orden.anadirItem(5, pro5);
		orden.anadirItem(6, pro6);

		orden.calcularTotalFactura();

		System.out.println(orden.toString());
		
		String textoTicket=orden.toString();
		
		escribirArchivo(textoTicket);

	}
	
	public static void escribirArchivo(String cosas) {
		FileWriter archivo = null;
		PrintWriter impresor = null;

		try {
			System.out.println("\nCreando fichero, por favor espere....");
			archivo = new FileWriter("JuanCarlosLorenzo.txt");//lo crea en el directorio raiz del proyecto
			impresor = new PrintWriter(archivo);
				impresor.println(cosas);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (archivo != null)
					archivo.close();
				System.out.println("Cerrando fichero, esto puede llevar horas, por favor espere...");
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
	}

}
