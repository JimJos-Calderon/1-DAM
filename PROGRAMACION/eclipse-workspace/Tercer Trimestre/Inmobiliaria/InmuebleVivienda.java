package Inmobiliaria;

public class InmuebleVivienda extends Inmueble {
    protected int numeroHabitaciones;
    protected int numeroBannos;

    public InmuebleVivienda(int idInmo, int area, String direccion, int numeroHabitaciones, int numeroBannos) {
        super(idInmo, area, direccion);
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBannos = numeroBannos;
    }

    @Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("\n=== VIVIENDA ===\n");
    sb.append(String.format("| %-20s | %-15d |%n", "ID Inmueble", idInmo));
    sb.append(String.format("| %-20s | %-15s |%n", "Dirección", direccion));
    sb.append(String.format("| %-20s | %-15d m² |%n", "Área", area));
    sb.append(String.format("| %-20s | %-15.2f $ |%n", "Precio Venta", precioVenta));
    sb.append(String.format("| %-20s | %-15d |%n", "Habitaciones", numeroHabitaciones));
    sb.append(String.format("| %-20s | %-15d |%n", "Baños", numeroBannos));
    sb.append("===========================\n");
    return sb.toString();
}

    @Override
    public double comision() {
       return super.comision()+(200*numeroHabitaciones+100*numeroBannos);
    }

}
