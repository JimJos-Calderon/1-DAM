package InmobiliarioA;

public class Local extends Inmueble implements Impuesto{

	enum tipo{
		INTERNO, 
		CALLE
	};
	
	protected tipo tipoLocal;

	public Local(int idInmo, int area, String direccion, tipo tipoLocal) {
		super(idInmo, area, direccion);
		// TODO Auto-generated constructor stub
		this.tipoLocal=tipoLocal;
	}
	
	@Override
	public double calcularImpuesto() {
		return this.precioVenta * 0.06;
	}
	

	@Override
	public String toString() {
		return super.toString()+"\nLocal: tipoLocal=" + tipoLocal;
	}

}
