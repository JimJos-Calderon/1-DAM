package Entrenamiento.B;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Supermercado {
    public static void main(String[] args) {
        Random random = new Random();
        int numeroProductos = 1 + random.nextInt(8);
        List<Producto> productos = new ArrayList<>();

        for (int i = 1; i < numeroProductos; i++) {
            int cantidad = 1 + random.nextInt(10);
            float precio = 1 + random.nextFloat() * 9;
            productos.add(new Producto("Producto" + i, cantidad, precio));
        }

        float subtotal = 0;

        String header = String.format("%-12s%-10s%-10s%-10s\n", "Producto", "Cantidad", "Precio", "Total");
        System.out.println(header);

        for (Producto p : productos) {
            float totalProducto = p.getTotal();
            subtotal += totalProducto;

            String linea = String.format("%-12s%-10d%-10.2f%-10.2f\n", p.getNombre(), p.getCantidad(), p.getPrecio(),
                    totalProducto);
            System.out.println(linea);

        }

        float iva=subtotal*0.20f;
        float totalFinal= subtotal+iva;

        String separador="--------------------------------------\n";
        System.out.println(separador);

        String resumen1 = String.format("%-32s%.2f\n", "Precio",subtotal);
        String resumen2=String.format("%-32s%.2f\n", "IVA 20%", iva);
        String resumen3=String.format("%-32s%.2f\n", "Total",totalFinal);

        System.out.println(resumen1+resumen2+resumen3);


    }

}
