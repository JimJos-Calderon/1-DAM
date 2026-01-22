package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;

public class CasaRural extends Casa {
    protected int distanciaCabecera;
    protected int altitud;

    public CasaRural(int idInmo, int area, String direccion, int numeroHabitaciones, int numeroBannos, int numeroPisos,
            int distanciaCabecera, int altitud) {
        super(idInmo, area, direccion, numeroHabitaciones, numeroBannos, numeroPisos);
        this.distanciaCabecera = distanciaCabecera;
        this.altitud = altitud;
        listaValores();
        precioVenta("Casa rural");
    }
@Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("\n=== CASA RURAL ===\n");
    sb.append(String.format("| %-20s | %-15d |%n", "ID Inmueble", idInmo));
    sb.append(String.format("| %-20s | %-15s |%n", "Dirección", direccion));
    sb.append(String.format("| %-20s | %-15d m² |%n", "Área", area));
    sb.append(String.format("| %-20s | %-15.2f $ |%n", "Precio Venta", precioVenta));
    sb.append(String.format("| %-20s | %-15d km |%n", "Distancia cabecera", distanciaCabecera));
    sb.append(String.format("| %-20s | %-15d m |%n", "Altitud", altitud));
    sb.append(String.format("| %-20s | %-15d |%n", "Número de pisos", numeroPisos));
    sb.append(String.format("| %-20s | %-15d |%n", "Habitaciones", numeroHabitaciones));
    sb.append(String.format("| %-20s | %-15d |%n", "Baños", numeroBannos));
     
    sb.append("============================\n");
    return sb.toString();
}

    @Override
    public double comision() {

        return super.comision() + (4 * altitud);
    }

}
