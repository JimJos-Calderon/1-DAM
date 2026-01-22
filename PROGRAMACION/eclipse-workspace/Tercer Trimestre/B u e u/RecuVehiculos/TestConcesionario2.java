package RecuVehiculos;

import java.util.ArrayList;

public class TestConcesionario2 {
    public static void main(String[] args) {
        ArrayList<Car> vehiculos = new ArrayList<>();

        // SUVs
        vehiculos.add(new SUV(200, 30000, "Negro", 220)); 
        vehiculos.add(new SUV(180, 25000, "Blanco", 180)); 

        // VANs
        vehiculos.add(new VAN(160, 28000, "Gris", 2100, 2500)); 
        vehiculos.add(new VAN(150, 26000, "Azul", 1800, 3200)); 

        double total = 0;
        System.out.println("Precios de venta:");
        for (Car c : vehiculos) {
            double precio = c.getPrecioVenta();
            System.out.printf("%s -> %.2f €%n", c.getClass().getSimpleName(), precio);
            total += precio;
        }

        System.out.printf("%nPrecio total de todos los vehículos: %.2f €%n", total);
    }
}

