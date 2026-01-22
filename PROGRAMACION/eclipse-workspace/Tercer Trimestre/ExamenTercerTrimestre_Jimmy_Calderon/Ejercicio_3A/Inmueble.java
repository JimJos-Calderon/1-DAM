package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_3A;
import java.util.HashMap;

public class Inmueble implements Comisionable {
    /*VAMOS A CREAR UN MAP PARA ALMACENAR LOS PRECIOS UNITARIOS */
    protected HashMap<String, Double> valorUnitario;

    public void listaValores() {
        valorUnitario = new HashMap<>();
        this.valorUnitario.put("Casa rural", 1750d);
        this.valorUnitario.put("Casa en conjunto cerrado", 2250d);
        this.valorUnitario.put("Casa independiente", 3150d);
        this.valorUnitario.put("Apartaestudio", 1850d);
        this.valorUnitario.put("Apartamento familiar", 2350d);
        this.valorUnitario.put("Local comercial", 3350d);
        this.valorUnitario.put("Oficina", 3750d);
    }

    /* Atributo para identificar inmobiliario de un inmueble */
    protected int idInmo;
    /* Atributo que identifica el area de un inmueble */
    protected int area;
    /* Atributo que identifica la direccion de un inmueble */
    protected String direccion;
    /* Atributo que identifica el precio de venta de un inmueble */
    protected double precioVenta;

    /* Constructor */
    public Inmueble(int idInmo, int area, String direccion) {
        this.idInmo = idInmo;
        this.area = area;
        this.direccion = direccion;
    }

    /*
     * metodo que calcula el precio de la venta, se calcula su precio dependiendo el
     * tamaño del valorAreaUnitaria
     */
    void precioVenta(String nombreInmueble) {
        this.precioVenta = area * valorUnitario.get(nombreInmueble);

    }
   

    public double getPrecioVenta() {
        return precioVenta;
    }

   @Override
public String toString() {
    // Primero asegurarnos de que tenemos los valores unitarios cargados
    if (valorUnitario == null) {
        listaValores();
    }
    
    StringBuilder sb = new StringBuilder();
    sb.append("\n=== INMUEBLE ===\n");
    sb.append(String.format("| %-15s | %-20d |%n", "ID Inmueble", idInmo));
    sb.append(String.format("| %-15s | %-20s |%n", "Dirección", direccion));
    sb.append(String.format("| %-15s | %-20d m² |%n", "Área", area));
    sb.append(String.format("| %-15s | %-20.2f $ |%n", "Precio Venta", precioVenta));
    
    
    return sb.toString();
}

    @Override
    public double comision() {
        return precioVenta;
    }

    

         
}
