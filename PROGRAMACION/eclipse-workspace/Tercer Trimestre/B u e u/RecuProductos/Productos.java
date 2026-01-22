package RecuProductos;

public class Productos {

	protected String nombre;
	protected float precio;
	
	
	public Productos(String nombre) {
		super();
		this.nombre = nombre;
		this.precio = (float)((float)10+Math.random()*10);
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public float getPrecio() {
		return precio;
	}
	public void setPrecio(float precio) {
		this.precio = precio;
	}
	
	public float calcular(int cantidadProductos) {
		return precio*cantidadProductos;
	}
	
	
	@Override
	public String toString() {
		return "Productos [nombre=" + nombre + ", precio=" + precio + "]";
	}
	
}
