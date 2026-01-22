package ComprasB;

public class LineaPedido {

	private int id;
	private int cantidad;
	private Producto producto;

	public LineaPedido(int id, Producto producto) {
		super();
		this.id = id++;
		this.cantidad = (int) (1 + Math.random() * 10);
		this.producto = producto;
	}

	// se pordira crear un constructor con mas detalles de producto

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public double calcularPrecioLinea() {
		return this.cantidad * this.producto.getPrecio();
	}

	@Override
	public String toString() {
		return "Producto \n\t\tid=" + id + "\n\t\tcantidad=" + cantidad + "\n\t\tproducto=" + producto.getNombre() + "\n\t\tPrecio individual " +String.format("%.2f", producto.getPrecio())
				+ "\n\t\tSubTotal " + String.format("%.2f", calcularPrecioLinea()) + "\n";
	}

}
