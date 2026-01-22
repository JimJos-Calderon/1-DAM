package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;

public class Casa extends InmuebleVivienda {
    protected int numeroPisos;

    public Casa(int idInmo, int area, String direccion, int numeroHabitaciones, int numeroBannos, int numeroPisos) {
        super(idInmo, area, direccion, numeroHabitaciones, numeroBannos);
        this.numeroPisos = numeroPisos;
        
    }

   @Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("\n=== CASA ===\n");
    sb.append(String.format("| %-20s | %-15d |%n", "ID Inmueble", idInmo));
    sb.append(String.format("| %-20s | %-15s |%n", "Dirección", direccion));
    sb.append(String.format("| %-20s | %-15d m² |%n", "Área", area));
    sb.append(String.format("| %-20s | %-15.2f $ |%n", "Precio Venta", precioVenta));
    sb.append(String.format("| %-20s | %-15d |%n", "Número de pisos", numeroPisos));
    sb.append(String.format("| %-20s | %-15d |%n", "Número de habitaciones", numeroHabitaciones));
    sb.append(String.format("| %-20s | %-15d |%n", "Número de baños", numeroBannos));
    sb.append("=======================\n");
    return sb.toString();
}

    @Override
    public double comision() {
        return super.comision() * 0.06;
    }

}
