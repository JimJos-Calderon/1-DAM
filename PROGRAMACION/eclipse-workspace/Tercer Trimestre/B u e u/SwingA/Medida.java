package SwingA;

public class Medida {
	// atr
	private double pies;
	private double pulgadas;

//constructores
	Medida() {
		this.pies = 0;
		this.pulgadas = 0;
	}

	public Medida(double pies, double pulgadas) {
		super();
		this.pies = pies;
		this.pulgadas = pulgadas;
	}


	public double getPies() {
		return pies;
	}

	public void setPies(double pies) {
		this.pies = pies;
	}

	public double getPulgadas() {
		return pulgadas;
	}

	public void setPulgadas(double pulgadas) {
		this.pulgadas = pulgadas;
	}
	
	

	@Override
	public String toString() {
		return "Medida [pies=" + pies + ", pulgadas=" + pulgadas + "]";
	}

	public double CmTotal() {
		double cm_total;

		// pasar de piedra a kg
		double cm_pies = this.pies * 30.48;
		// pasar de libras a kg
		double cm_pulgadas = this.pulgadas * 2.54;

		// sumar dos cosas
		cm_total = cm_pulgadas + cm_pies;
		return cm_total;
	}


}
