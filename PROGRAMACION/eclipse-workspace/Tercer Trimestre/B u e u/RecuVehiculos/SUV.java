package RecuVehiculos;

public class SUV extends Car{

	private double potencia;

	public SUV(int velocidad, double precioNormal, String color, double potencia) {
		super(velocidad, precioNormal, color);
		this.potencia = potencia;
	}

	public double getPotencia() {
		return potencia;
	}

	public void setPotencia(double potencia) {
		this.potencia = potencia;
	}

	@Override
	public double getPrecioVenta() {
		if(potencia>200) {
		return super.getPrecioVenta()+5*this.potencia;
		}else {
			return super.getPrecioVenta()+3*this.potencia;

		}
	}
	@Override
	public String toString() {
		return super.toString()+ "SUV [potencia=" + potencia + "]";
	}
	
	
}
