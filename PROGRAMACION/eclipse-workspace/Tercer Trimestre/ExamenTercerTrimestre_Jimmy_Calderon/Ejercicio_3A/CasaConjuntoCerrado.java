package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;
public class CasaConjuntoCerrado extends CasaUrbana {
    protected double valorAdministracion;
    protected boolean tienePiscina;
    protected boolean tieneCamposDeportivos;

    public CasaConjuntoCerrado(int idInmo, int area, String direccion, int numeroHabitaciones, int numeroBannos,
            int numeroPisos, double valorAdministracion, boolean tienePiscina, boolean tieneCamposDeportivos) {
        super(idInmo, area, direccion, numeroHabitaciones, numeroBannos, numeroPisos);
        this.valorAdministracion = valorAdministracion;
        this.tienePiscina = tienePiscina;
        this.tieneCamposDeportivos = tieneCamposDeportivos;
        listaValores();
        precioVenta("Casa en conjunto cerrado");
    }

    @Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("\n=== CASA EN CONJUNTO CERRADO ===\n");
    sb.append(String.format("| %-22s | %-15d |%n", "ID Inmueble", idInmo));
    sb.append(String.format("| %-22s | %-15s |%n", "Dirección", direccion));
    sb.append(String.format("| %-22s | %-15d m² |%n", "Área", area));
    sb.append(String.format("| %-22s | %-15.2f $ |%n", "Precio Venta", precioVenta));
    sb.append(String.format("| %-22s | %-15d |%n", "Número de pisos", numeroPisos));
    sb.append(String.format("| %-22s | %-15d |%n", "Número de habitaciones", numeroHabitaciones));
    sb.append(String.format("| %-22s | %-15d |%n", "Número de baños", numeroBannos));
    sb.append(String.format("| %-22s | %-15.2f $ |%n", "Valor Administración", valorAdministracion));
    sb.append(String.format("| %-22s | %-15s |%n", "Tiene piscina", tienePiscina ? "Sí" : "No"));
    sb.append(String.format("| %-22s | %-15s |%n", "Tiene campos deportivos", tieneCamposDeportivos ? "Sí" : "No"));
    sb.append("===================================\n");
    return sb.toString();
}

    @Override
    public double comision() {
        if (tieneCamposDeportivos) {
            return super.comision() + 5000;
        } else if (tienePiscina) {
            return super.comision() + 4000;
        } else
            return super.comision();
    }

}
