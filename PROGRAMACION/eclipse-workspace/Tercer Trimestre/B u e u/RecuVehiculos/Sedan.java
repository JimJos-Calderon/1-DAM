package RecuVehiculos;

public class Sedan extends Car{

	protected int longitud;

	public Sedan(int velocidad, double precioNormal, String color, int longitud) {
		super(velocidad, precioNormal, color);
		this.longitud = longitud;
	}

	public int getLongitud() {
		return longitud;
	}

	public void setLongitud(int longitud) {
		this.longitud = longitud;
	}
	
	@Override
	public double getPrecioVenta() {
		if(longitud>5) {
		double total = super.getPrecioVenta();
		double descuentoAplicado = total * 0.05;
		return total - descuentoAplicado;
		}else {
			double total = super.getPrecioVenta();
			double descuentoAplicado = total * 0.10;
			return total - descuentoAplicado;
		}
		
	}

	@Override
	public String toString() {
		return super.toString()+"Sedan [longitud=" + longitud + "]";
	}
	
	

}
