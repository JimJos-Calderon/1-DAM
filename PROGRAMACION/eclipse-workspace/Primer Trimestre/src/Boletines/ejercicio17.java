package Boletines;

public class ejercicio17 {
    // Una empresa que se dedica a la venta de desinfectantes
    // necesita un programa para gestionar las facturas.
    // En cada factura figura: el codigo del articulo, la cantidad vendida
    // en litros y el precio por litro.
    // Se pide de 5 facturas introducidas: Facturacion total, cantidad
    // en litros vendidos del articulo 1 y cuantas facturas se emitieron
    // de mas de 600€.
    public static void main(String[] args) {
        // Arrays para almacenar los datos de las facturas
        String[] codigosArticulo = new String[5];
        double[] cantidadesLitros = new double[5];
        double[] preciosPorLitro = new double[5];
        double total = 0;
        int contador = 0;

        // Inicializar con datos de ejemplo (puedes cambiarlos por input del usuario)
        codigosArticulo[0] = "1";
        codigosArticulo[1] = "2";
        codigosArticulo[2] = "4";
        codigosArticulo[3] = "3";
        codigosArticulo[4] = "7";

        cantidadesLitros[0] = 10.0;
        cantidadesLitros[1] = 15.0;
        cantidadesLitros[2] = 8.0;
        cantidadesLitros[3] = 12.0;
        cantidadesLitros[4] = 20.0;

        preciosPorLitro[0] = 50.0;
        preciosPorLitro[1] = 40.0;
        preciosPorLitro[2] = 55.0;
        preciosPorLitro[3] = 45.0;
        preciosPorLitro[4] = 60.0;

        System.out.println("codigo \t cantidad \t precio U \t PRECIO");
        for (int j = 0; j < codigosArticulo.length; j++) {
            System.out.println(codigosArticulo[j] + "\t" + cantidadesLitros[j] + "\t" + preciosPorLitro[j] + "\t"
                    + preciosPorLitro[j] * cantidadesLitros[j] + " Euros");
            if (preciosPorLitro[j] * cantidadesLitros[j] > 550) {
                contador++;
            }
            total += preciosPorLitro[j] * cantidadesLitros[j];
        } // for
        System.out.println("-------------------------------------");
        System.out.println("\t\t total a pagar " + total);

        System.out.println("\n el numero de lineas mayores de 550€ es: " + contador);
        System.out.println("el numero de litros del articulo 1 es " + cantidadesLitros[0] + " litros");
    }
}
