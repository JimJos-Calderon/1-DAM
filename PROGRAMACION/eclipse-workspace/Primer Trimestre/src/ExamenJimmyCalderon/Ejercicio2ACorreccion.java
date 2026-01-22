package ExamenJimmyCalderon;

import java.util.Scanner;

public class Ejercicio2ACorreccion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Precio del producto: €...");
        double precio = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Todos los descuentos en formato cadena literal...");

        System.out.println("Tipo de producto (laptop/smartphone/tablet/accesorio):");
        String tipoProducto = scanner.nextLine().toLowerCase();

        System.out.print("Cantidad de productos: ");
        int cantidad = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Metodo de pago (efectivo/debito/credito): ");
        String metodoPago = scanner.nextLine().toLowerCase();

        System.out.print("Codigo de cupon PROMO10, Flash5 (si no tiene, presione Enter): ");
        String cupon = scanner.nextLine().toUpperCase();

        double descuento = calcularDescuento(tipoProducto, precio, cantidad, metodoPago, cupon);
        double precioTotal = precio * cantidad;
        double importeDescuento = precioTotal * (descuento / 100);
        double precioFinal = precioTotal - importeDescuento;

        System.out.printf("\n Precio original: $%.2f\n", precioTotal);
        System.out.printf("Descuento aplicado: %.2f%%\n", descuento);
        System.out.printf("Importe de descuento: $%.2f\n", importeDescuento);
        System.out.printf("Precio final: $%.2f\n", precioFinal);

        scanner.close();

    }

    private static double calcularDescuento(String tipoProducto, double precio, int cantidad, String metodoPago,
            String cupon) {
        double descuento = 0;

        if (tipoProducto.equals("laptop"))
            descuento += 5;
        else if (tipoProducto.equals("smartphone"))
            descuento += 3;
        else if (tipoProducto.equals("tablet"))
            descuento += 2;
        else if (tipoProducto.equals("accesorio"))
            descuento += 1;

        if (cantidad >= 10)
            descuento += 8;
        else if (cantidad >= 5)
            descuento += 5;
        else if (cantidad >= 2)
            descuento += 2;

        if (metodoPago.equals("efectivo"))
        descuento+=2;
        else if (metodoPago.equals("debito"))
        descuento +=1;

        if (cupon.equals("PROMO10"))
        descuento += 10;
        else if (cupon.equals("FLASH5"))
        descuento +=5;


        if(descuento>25)
        descuento=25;

        
    
        return 0;
    }

}
