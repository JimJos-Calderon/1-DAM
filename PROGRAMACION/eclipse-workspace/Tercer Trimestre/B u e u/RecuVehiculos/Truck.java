package RecuVehiculos;

public class Truck extends Car{

	protected int peso;

	public Truck(int velocidad, double precioNormal, String color, int peso) {
		super(velocidad, precioNormal, color);
		this.peso = peso;
	}

	public int getPeso() {
		return peso;
	}

	public void setPeso(int peso) {
		this.peso = peso;
	}

	@Override
	public double getPrecioVenta() {
		if(peso>2000) {
			double total = super.getPrecioVenta();
			double descuentoAplicado = total * 0.10;
			return total - descuentoAplicado;
		}else {
			double total = super.getPrecioVenta();
			double descuentoAplicado = total * 0.20;
			return total - descuentoAplicado;
		}
	}
	@Override
	public String toString() {
		return super.toString()+ "Truck [peso=" + peso + "]";
	}
	
	

}
