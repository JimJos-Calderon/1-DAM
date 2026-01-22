package RecuProductos;

public class ProductoPerecedero extends Productos{

	private int diasCaducar;

	public ProductoPerecedero(String nombre, int diasCaducar) {
		super(nombre);
		this.diasCaducar = diasCaducar;
	}

	public int getDiasCaducar() {
		return diasCaducar;
	}

	public void setDiasCaducar(int diasCaducar) {
		this.diasCaducar = diasCaducar;
	}
	
	@Override
	public float calcular(int cantidadProductos) {
		if(diasCaducar==1) {
			return super.calcular(cantidadProductos)/4;
		}
		if(diasCaducar==2) {
			return super.calcular(cantidadProductos)/3;
		}
		if(diasCaducar==3) {
			return super.calcular(cantidadProductos)/2;
		}
		return super.calcular(cantidadProductos);
	}

	@Override
	public String toString() {
		return super.toString()+ "\nProductoPerecedero [diasCaducar=" + diasCaducar + "]";
	}

	
	
	
}
