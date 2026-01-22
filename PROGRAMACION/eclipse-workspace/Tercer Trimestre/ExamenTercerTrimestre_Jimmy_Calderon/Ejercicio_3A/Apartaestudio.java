package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;

public class Apartaestudio extends Apartamento {

    public Apartaestudio(int idInmo, int area, String direccion, int numeroHabitaciones, int numeroBannos) {
        super(idInmo, area, direccion, numeroHabitaciones, numeroBannos);
        listaValores();
        precioVenta("Apartaestudio");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== APARTAESTUDIO ===\n");
        sb.append(String.format("| %-20s | %-15d |%n", "ID Inmueble", idInmo));
        sb.append(String.format("| %-20s | %-15s |%n", "Dirección", direccion));
        sb.append(String.format("| %-20s | %-15d m² |%n", "Área", area));
        sb.append(String.format("| %-20s | %-15.2f $ |%n", "Precio Venta", precioVenta));
        sb.append(String.format("| %-20s | %-15d |%n", "Habitaciones", numeroHabitaciones));
        sb.append(String.format("| %-20s | %-15d |%n", "Baños", numeroBannos));
        sb.append("===============================\n");
        return sb.toString();
    }

    
}
