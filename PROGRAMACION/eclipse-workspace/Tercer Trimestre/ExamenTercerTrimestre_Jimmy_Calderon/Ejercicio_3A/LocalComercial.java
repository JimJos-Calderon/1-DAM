package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;

public class LocalComercial extends Local {
    protected String centroComercial;

    public LocalComercial(int idInmo, int area, String direccion, String centroComercial) {
        super(idInmo, area, direccion);
        this.centroComercial = centroComercial;
        listaValores();
        precioVenta("Local comercial");
    }

   @Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("\n=== LOCAL COMERCIAL ===\n");
    sb.append(String.format("| %-20s | %-15d |%n", "ID Inmueble", idInmo));
    sb.append(String.format("| %-20s | %-15s |%n", "Dirección", direccion));
    sb.append(String.format("| %-20s | %-15d m² |%n", "Área", area));
    sb.append(String.format("| %-20s | %-15.2f $ |%n", "Precio Venta", precioVenta));
    sb.append(String.format("| %-20s | %-15s |%n", "Centro Comercial", centroComercial));
    sb.append("==============================\n");
    return sb.toString();
}


    
    
    

}
