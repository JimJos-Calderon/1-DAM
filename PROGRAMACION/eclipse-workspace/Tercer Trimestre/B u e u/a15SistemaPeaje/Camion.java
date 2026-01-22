package a15SistemaPeaje;

public class Camion extends Vehiculos{

	static double valorPeaje=3.53;
	int numEjes;
	
	Camion(String matricula, int ejes){
		super(matricula);
		this.numEjes=ejes;
	}

	public  double getValorPeaje() {
		return valorPeaje*this.numEjes;
	}

	private static void setValorPeaje(double valorPeaje) {
		valorPeaje = valorPeaje;
	}
	
	public int getNumEjes() {
		return numEjes;
	}

	public void setNumEjes(int numEjes) {
		this.numEjes = numEjes;
	}

	@Override
	public String toString() {
		return "Camion [Matricula--->"+this.getMatricula()+", Peaje"+getValorPeaje()+", Ejes"+getNumEjes()+"]";
	}
}
