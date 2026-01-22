package RecuVehiculos;

public class VAN extends Truck{

	private double cilindrada;

	public VAN(int velocidad, double precioNormal, String color, int peso, double cilindrada) {
		super(velocidad, precioNormal, color, peso);
		this.cilindrada = cilindrada;
	}

	public double getCilindrada() {
		return cilindrada;
	}

	public void setCilindrada(double cilindrada) {
		this.cilindrada = cilindrada;
	}

	@Override
	public double getPrecioVenta() {
		if(cilindrada>3000) {
		return super.getPrecioVenta()+3*this.cilindrada;
		}else {
			return super.getPrecioVenta()+4*this.cilindrada;

		}
	}
	@Override
	public String toString() {
		return super.toString()+"VAN [cilindrada=" + cilindrada + "]";
	}
	
	
}
