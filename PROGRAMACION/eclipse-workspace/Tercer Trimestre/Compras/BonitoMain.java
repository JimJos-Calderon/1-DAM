package Compras;

import java.io.FileWriter;
import java.io.PrintWriter;

public class BonitoMain {

    public static void main(String[] args) {
        Producto producto1 = new Producto(1, "Leche", "Leche de vaca");
        Producto producto2 = new Producto(2, "Tinta ", "Tinta china de color negro");
        Producto producto3 = new Producto(3, "Cinta pegante", "Cinta adhesiva de color transparente");
        Producto producto4 = new Producto(4, "Cartulina", "Pliego de cartulina 60X40 cms");
        Producto producto5 = new Producto(5, "Mapa", "Mapa mundi");

        Factura fact = new Factura(123);
        fact.annadirLinea(1, producto1);
        fact.annadirLinea(2, producto2);
        fact.annadirLinea(3, producto3);
        fact.annadirLinea(4, producto4);
        fact.annadirLinea(5, producto5);

        fact.imprimir();

        /* System.out.println("Total de la factura "+ fact.calcularTotalFactura()); */

          /* Guardar  */
           
        try (FileWriter archivo = new FileWriter("Calderon_Andrade.txt");
                PrintWriter impresor = new PrintWriter(archivo)) {
                     System.out.println("Creando fichero....");

             /* Poner contenido en el fichero */
            impresor.print(fact.toString());
            System.out.println("Fichero guardado");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
