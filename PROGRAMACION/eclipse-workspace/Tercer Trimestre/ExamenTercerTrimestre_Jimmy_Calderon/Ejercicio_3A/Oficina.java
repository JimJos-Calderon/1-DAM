package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;

public class Oficina extends Local {
    protected boolean esGobierno;

    public Oficina(int idInmo, int area, String direccion, boolean esGobierno) {
        super(idInmo, area, direccion);
        this.esGobierno = esGobierno;
        listaValores();
        precioVenta("Oficina");
    }

   @Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("\n=== OFICINA ===\n");
    sb.append(String.format("| %-20s | %-15d |%n", "ID Inmueble", idInmo));
    sb.append(String.format("| %-20s | %-15s |%n", "Dirección", direccion));
    sb.append(String.format("| %-20s | %-15d m² |%n", "Área", area));
    sb.append(String.format("| %-20s | %-15.2f $ |%n", "Precio Venta", precioVenta));
    sb.append(String.format("| %-20s | %-15s |%n", "Oficina Gobierno", esGobierno ? "Sí" : "No"));
    sb.append("============================\n");
    return sb.toString();
}

    @Override
    public double comision() {
        if (esGobierno) {
            return super.comision() + 2500;
        } else
            return super.comision();
    }

}
