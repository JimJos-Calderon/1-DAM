package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;

public class Local extends Inmueble {

    public Local(int idInmo, int area, String direccion) {
        super(idInmo, area, direccion);

    }

    enum tipo {
        INTERNO, CALLE
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== LOCAL COMERCIAL ===\n");
        sb.append(String.format("| %-20s | %-15d |%n", "ID Inmueble", idInmo));
        sb.append(String.format("| %-20s | %-15s |%n", "Dirección", direccion));
        sb.append(String.format("| %-20s | %-15d m² |%n", "Área", area));
        sb.append(String.format("| %-20s | %-15.2f $ |%n", "Precio Venta", precioVenta));
        sb.append("==============================\n");
        return sb.toString();
    }

    @Override
    public double comision() {
        return super.comision() * 0.04; 
    }

}
