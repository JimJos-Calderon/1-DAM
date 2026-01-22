package CarreraCiclistaB;

public class Contrarelojista extends Ciclista {

	// Atributo que define la velocidad máxima de un contrarrelojista
	private double velocidadMáxima;
	
	public Contrarelojista(int identificador, String nombre, double
	velocidadMáxima) {
	super(identificador, nombre);
	this.velocidadMáxima = velocidadMáxima;
	}
	
	protected double getVelocidadMáxima() {
	return velocidadMáxima;
	}
	
	protected void setVelocidadMáxima(double velocidadMáxima) {
	this.velocidadMáxima = velocidadMáxima;
	}
	
	
	@Override
	public String toString() {
		return super.toString()+"\n\tContrarelojista velocidadMáxima: " + velocidadMáxima;
	}

	/**
	* Método que devuelve el tipo de ciclista
	* @return Un valor String con el texto “Es un constrarrelojista”
	*/
	protected String imprimirTipo() {
	return "Es un constrarrelojista";
	}
	
	@Override
	public void calcularTiempoParcial() {
		// TODO Auto-generated method stub
		super.calcularTiempoParcial();
		double tiempo= this.getTiempoAcumulado();
		tiempo+=this.velocidadMáxima*3;
		this.setTiempoAcumulado(tiempo);
	}
	
}