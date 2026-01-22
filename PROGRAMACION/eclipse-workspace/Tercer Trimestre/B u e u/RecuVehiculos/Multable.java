package RecuVehiculos;

public interface Multable {

	static final int MULTA_MAX=100;
	
	String disminuirMulta (int cantidad);
	String aumentarMulta (int cantidad);
}
