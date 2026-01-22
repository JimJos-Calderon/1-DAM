package a15SistemaPeaje;

public class Vehiculos {

	String matricula;

	public Vehiculos(String matricula) {
		super();
		this.matricula = matricula;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	@Override
	public String toString() {
		return "Vehiculos [matricula=" + matricula + "]";
	}
	
	
}
