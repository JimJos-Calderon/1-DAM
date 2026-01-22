package ComprasA;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Orden {

	private int id;
	
	private ArrayList<LineaPedido> itemPedido;
	
	public Orden(int id) {
		this.id=id;
		itemPedido=new ArrayList<LineaPedido>();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public double calcularTotalFactura() {
		double total=0;
		
		for(int i=0;i<itemPedido.size();i++) {
			LineaPedido linea= (LineaPedido) itemPedido.get(i);
			total+=linea.calcularPrecioLinea();
		}
		return total;
	}
	
	public double calcularIva() {
		double iva=calcularTotalFactura()*1.17;
		return iva;
	}
	
	public void anadirItem(int id, Producto producto) {
		LineaPedido linea= new LineaPedido(id, producto);
		itemPedido.add(linea);
	}
	
	
	

	@Override
	public String toString() {
		return "Orden id=" + id + "\nitemPedido->\n\t" + itemPedido + "\nTotal Sin IVA=" + String.format("%.2f", calcularTotalFactura())+ "\nTotal con IVA del 17%="+String.format("%.2f", calcularIva());
	}
	
	
	
}
