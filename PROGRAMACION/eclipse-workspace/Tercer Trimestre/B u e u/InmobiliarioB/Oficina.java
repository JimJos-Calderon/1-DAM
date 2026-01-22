package InmobiliarioB;

public class Oficina extends Local{

	private boolean esGobierno;

	public Oficina(int idInmo, int area, String direccion, tipo tipoLocal, boolean esGobierno) {
		super(idInmo, area, direccion, tipoLocal);
		// TODO Auto-generated constructor stub
		this.esGobierno=esGobierno;
	}
	
	void precioVenta() {
		 this.precioVenta=area*valorUni.get("Oficina");
	 }
	@Override
	public double calcularImpuesto() {
		if(esGobierno==false) {
		return super.calcularImpuesto()-3000;
		}else
		return super.calcularImpuesto();
	}
	@Override
	public String toString() {
		return super.toString()+ "\nOficina: esGobierno=" + esGobierno;
	}
	
	
	
	
}
