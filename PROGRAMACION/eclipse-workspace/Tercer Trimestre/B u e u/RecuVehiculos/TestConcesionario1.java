package RecuVehiculos;

import java.util.ArrayList;

public class TestConcesionario1 {
    public static void main(String[] args) {
        ArrayList<Car> vehiculos = new ArrayList<>();

        vehiculos.add(new Sedan(180, 20000, "Rojo", 6)); 
        vehiculos.add(new Ford(200, 25000, "Azul", 2022, 1500)); 
        vehiculos.add(new Ford(220, 30000, "Negro", 2021, 2500)); 
        vehiculos.add(new Car(160, 18000, "Gris"));

        System.out.println("Precios de venta:");
        for (Car c : vehiculos) {
            double precio = c.getPrecioVenta();
            System.out.println(c.getClass().getSimpleName() + " -> " + precio + " €");

        }
}
}