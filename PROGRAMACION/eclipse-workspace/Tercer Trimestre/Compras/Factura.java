package Compras;

import java.util.ArrayList;

public class Factura {

    private int identificador;
    private ArrayList<Linea> itemsFactura;

    public Factura(int identificador) {
        this.identificador = identificador;
        itemsFactura = new ArrayList<>();
    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public double calcularTotalFactura() {
        double total = 0;
        for (Linea linea : itemsFactura) {
            total += linea.calcularPrecioLinea();
        }
        return total;
    }

   /* calcular iva */
    public double calcularIVA() {
        return calcularTotalFactura() * 0.15;
    }

    /*calcular total  */
    public double calculoFinalconIva() {
        return calcularTotalFactura() + calcularIVA();
    }

    @Override
    public String toString() {
        StringBuilder lineaGuapa = new StringBuilder();
        lineaGuapa.append("=".repeat(60)).append("\n");
        lineaGuapa.append(String.format("FACTURA ID: %d%n", identificador));
        lineaGuapa.append("=".repeat(60)).append("\n");
        lineaGuapa.append(String.format("%-5s %-20s %-10s %-10s %-10s%n", 
                "ID", "Producto", "Cantidad", "Precio", "Total"));
        lineaGuapa.append("-".repeat(60)).append("\n");

        for (Linea linea : itemsFactura) {
            lineaGuapa.append(String.format("%-5d %-20s %-10d $%-9.2f $%-9.2f%n",
                    linea.getIdentificador(),
                    linea.getProducto().getNombre(),
                    linea.getCantidad(),
                    linea.getProducto().getPrecio(),
                    linea.calcularPrecioLinea()));
        }

        lineaGuapa.append("-".repeat(60)).append("\n");
        lineaGuapa.append(String.format("%45s $%-9.2f%n", "Subtotal:", calcularTotalFactura()));
        lineaGuapa.append(String.format("%45s $%-9.2f%n", "IVA (15%):", calcularIVA()));
        lineaGuapa.append(String.format("%45s $%-9.2f%n", "TOTAL CON IVA:", calculoFinalconIva()));
        lineaGuapa.append("=".repeat(60)).append("\n");

        return lineaGuapa.toString();
    }

    public void imprimir() {
        System.out.println(this.toString());
    }

    public void annadirLinea(int identificador, Producto producto) {
        Linea linea = new Linea(identificador, producto);
        itemsFactura.add(linea);
    }

    public ArrayList<Linea> getItemsFactura() {
        return itemsFactura;
    }
}