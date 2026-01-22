package RecuVehiculos;

import java.util.ArrayList;

public class TestConcesionario3 {
    public static void main(String[] args) {
        ArrayList<Car> vehiculos = new ArrayList<>();

        // SUVs
        vehiculos.add(new SUV(200, 30000, "Negro", 220));
        vehiculos.add(new SUV(180, 25000, "Blanco", 180));

        // VANs
        vehiculos.add(new VAN(160, 28000, "Gris", 2100, 2500));
        vehiculos.add(new VAN(150, 26000, "Azul", 1800, 3200));

        System.out.println("Gestionando multas:\n");

        for (Car v : vehiculos) {
            System.out.println(v.getClass().getSimpleName());

            System.out.println(v.aumentarMulta(30));  // +30
            System.out.println(v.aumentarMulta(80));  // debería fallar
            System.out.println(v.disminuirMulta(10)); // -10
            System.out.println(v.disminuirMulta(50)); // -50 (podría fallar si baja de 0)
            System.out.println("Multa actual: " + v.getMulta() + "\n");
        }
    }
}

