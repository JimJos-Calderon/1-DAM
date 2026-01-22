package SwingB;

public class Peso {
	// atr
	private int piedras;
	private int libras;

//constructores
	Peso() {
		this.piedras = 0;
		this.libras = 0;
	}

	public Peso(int piedras, int libras) {
		super();
		this.piedras = piedras;
		this.libras = libras;
	}

	public int getPiedras(int i) {
		return piedras;
	}

	public void setPiedras(int piedras) {
		this.piedras = piedras;
	}

	public double getLibras(int i) {
		return libras;
	}

	public void setLibras(int libras) {
		this.libras = libras;
	}

	@Override
	public String toString() {
		return "Medida [piedras=" + piedras + ", libras=" + libras + "]";
	}

	public double kgTotal() {
		double kg_total;

		// pasar de piedra a kg
		double kg_piedras = this.piedras * 6.35;
		// pasar de libras a kg
		double kg_libras = this.libras * 0.4536;

		// sumar dos cosas
		kg_total = kg_libras + kg_piedras;
		return kg_total;
	}

//metodo inverso pasando kilos te pase libras y piedras
//devolviendo un array
	public int[] kilosAPL(double kilos) {
		int[] salida = { 0, 0 };// declaramos array

		int uno = (int) (kilos / 6.35);
		int dos = (int) ((kilos - uno * 6.35) / 0.4536);
		salida[0] = uno;
		salida[1] = dos;
		return salida;
	}
}
