package RecuProductos;

import java.util.ArrayList;

public class ProductoTest {

	public static void main(String[] args) {
		ArrayList<Productos> carrito = new ArrayList<>();

		Productos pro = new Productos("choripan");
		Productos pro2 = new Productos("castaña");
		Productos pro3 = new Productos("cheese");

		ProductoPerecedero pere0 = new ProductoPerecedero("salamai", 3);
		ProductoPerecedero pere1 = new ProductoPerecedero("sandia", 2);
		ProductoPerecedero pere2 = new ProductoPerecedero("melon", 1);
		ProductoPerecedero pere4 = new ProductoPerecedero("leche", 34);
		ProductoPerecedero pere5 = new ProductoPerecedero("kesito", 100);

		ProductoNoPerecedero nopere = new ProductoNoPerecedero("higo");
		ProductoNoPerecedero nopere1 = new ProductoNoPerecedero("naranja");

		carrito.add(pro);
		carrito.add(pro2);
		carrito.add(pro3);
		carrito.add(pere0);
		carrito.add(pere1);
		carrito.add(pere2);
		carrito.add(pere4);
		carrito.add(pere5);
		carrito.add(nopere);
		carrito.add(nopere1);

		for (Productos p : carrito) {
			System.out.println(p + " precio producto " + p.calcular(1) + "\n");
		}

	}
}
