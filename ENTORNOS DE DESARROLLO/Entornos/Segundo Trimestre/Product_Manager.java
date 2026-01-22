import java.util.ArrayList;
import java.util.Scanner;

class Producto {
    String nombre;
    float precio;
    int stock;

    public Producto(String nombre, float precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

}

public class Product_Manager {
    static Scanner s = new Scanner(System.in);

    public static int mostrarMenu() {
        System.out.println("1. Agregar producto");
        System.out.println("2. Mostrar productos");
        System.out.println("3. Salir");
        int opt = s.nextInt();
        return opt;
    }

    private static Producto solicitarDatosProducto() {
        System.out.println("Nombre: ");
        String name = s.nextLine();
        System.out.println("Precio: ");
        double price = s.nextDouble();
        System.out.println("Stock: ");
        int stk = s.nextInt();
        return new Producto(name, (float) price, stk);

    }

    static void mostrarProductosEnConsola(ArrayList<Producto> productos) {
        for (Producto producto : productos) {
            System.out.println(producto);
        }
    }

    public static void main(String[] args) {

        ArrayList<Producto> productos = new ArrayList<>();

        while (true) {

            int opt = mostrarMenu();
            if (opt == 1) {
                Producto nuevoProducto = solicitarDatosProducto();
                productos.add(nuevoProducto);
            } else if (opt == 2) {
                mostrarProductosEnConsola(productos);
            } else if (opt == 3) {
                break;
            } else {
                System.out.println("Opción inválida.");
            }
        }
        s.close();
    }
}
