package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;

public class ApartamentoFamiliar extends Apartamento {

    protected int valorAdministracion;

    public ApartamentoFamiliar(int idInmo, int area, String direccion, int numeroHabitaciones, int numeroBannos,
            int valorAdministracion) {
        super(idInmo, area, direccion, numeroHabitaciones, numeroBannos);
        this.valorAdministracion = valorAdministracion;
        listaValores();
        precioVenta("Apartamento familiar");
    }

   @Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("\n=== APARTAMENTO FAMILIAR ===\n");
    sb.append(String.format("| %-22s | %-18d |%n", "ID Inmueble", idInmo));
    sb.append(String.format("| %-22s | %-18s |%n", "Dirección", direccion));
    sb.append(String.format("| %-22s | %-18d m² |%n", "Área", area));
    sb.append(String.format("| %-22s | %-18.2f $ |%n", "Precio Venta", precioVenta));
    sb.append(String.format("| %-22s | %-18d |%n", "Habitaciones", numeroHabitaciones));
    sb.append(String.format("| %-22s | %-18d |%n", "Baños", numeroBannos));
   sb.append(String.format("| %-22s | %-18.2f $ |%n", "Valor Administración", (double)valorAdministracion));
    sb.append("======================================\n");
    return sb.toString();
}

    @Override
    public double comision() {
 
        return super.comision()+(4*valorAdministracion);
    }

    

   

}
