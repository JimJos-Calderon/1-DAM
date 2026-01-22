package RecuProductos;

public class ProductoNoPerecedero extends Productos {

	private int porcentajeDescuento;

	public ProductoNoPerecedero(String nombre) {
		super(nombre);
		this.porcentajeDescuento = (int) ((int) 1 + Math.random() * 10);
	}

	public int getPorcentajeDescuento() {
		return porcentajeDescuento;
	}

	public void setPorcentajeDescuento(int porcentajeDescuento) {
		this.porcentajeDescuento = porcentajeDescuento;
	}

	@Override
	public float calcular(int cantidad) {
		float total = super.calcular(cantidad);
		float descuentoAplicado = total * (porcentajeDescuento / 100);
		return total - descuentoAplicado;
	}

	@Override
	public String toString() {
		return super.toString() + "\nProductoNoPerecedero [porcentajeDescuento=" + porcentajeDescuento + "]";
	}

}
