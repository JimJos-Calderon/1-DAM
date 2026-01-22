package InmobiliarioB;

public class Apartamento extends Vivienda implements Impuesto{

	public Apartamento(int idInmo, int area, String direccion, int numHabitaciones, int numBannos) {
		super(idInmo, area, direccion, numHabitaciones, numBannos);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public double calcularImpuesto() {
		return this.precioVenta * 0.04;
	}
	

	@Override
	public String toString() {
		return super.toString()+ "\nApartamento:";
	}

	
	
}
