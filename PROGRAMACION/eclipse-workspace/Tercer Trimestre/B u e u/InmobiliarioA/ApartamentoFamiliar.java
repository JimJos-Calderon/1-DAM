package InmobiliarioA;

public class ApartamentoFamiliar extends Apartamento{

	
	private int valorAdmin;
	
	
	public ApartamentoFamiliar(int idInmo, int area, String direccion, int numHabitaciones, int numBannos, int admin) {
		super(idInmo, area, direccion, numHabitaciones, numBannos);
		// TODO Auto-generated constructor stub
		
		this.valorAdmin=admin;
	}
	
	void precioVenta() {
		 this.precioVenta=area*valorUni.get("Apartamento familiar");
	 }

	@Override
	public double calcularImpuesto() {
		return super.calcularImpuesto()+(this.valorAdmin*3);
	}

	@Override
	public String toString() {
		return super.toString()+"\nApartamentoFamiliar: valorAdmin=" + valorAdmin;
	}
	
	

	
	
	
}
