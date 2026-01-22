public class Coche extends Object {
	// atributo
	private int velocidad;

	// constructor
	Coche() {
		velocidad = 0;
	}
	/*
	 * AÑADE LOS METODOS int getVelocidad(). //Este método devuelve la velocidad
	 * actual. void acelera(int mas). //Este método actualiza la velocidad a mas
	 * kilómetros más. void frenafint menos). //Este método actualiza la velocidad a
	 * menos kilómetros menos.
	 */

	/* getter & setter */

	public int getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}
	
		
	
	public Coche(int velocidad) {
		super();
		this.velocidad = velocidad;
	}



	//limite 120
	public void acelera(int chop) {
		// velocidad=velocidad+chop;
		if (velocidad + chop > 120) {
			System.out.println("ojo radares");
			velocidad = 120;
		} else {
			velocidad += chop;
		}
	}

	public void frena(int cant) {
		if (velocidad - cant < 0) {
			System.out.println("no puedes ir hacia atras");
			velocidad = 0;
		} else {
			velocidad -= cant;
		}

	}

	@Override
	public String toString() {
		return "Coche [velocidad=" + velocidad + "]";
	}

}// fin class
