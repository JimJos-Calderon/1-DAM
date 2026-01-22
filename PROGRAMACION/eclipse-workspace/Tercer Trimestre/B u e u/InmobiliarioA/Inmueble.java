package InmobiliarioA;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;


public abstract class Inmueble implements Impuesto, Serializable {

    private static final String NOMBRE_FICHERO = "JuanCarlos.DAT";

	
	//vamos a crear un map para almacenar los precios unitarios para 
	//cada categoria de las 7 q m proporciona el ejercicio
/*
Inmueble Valor por metro cuadrado
Casa rural $ 1525
Casa en conjunto cerrado $ 2225
Casa independiente $ 3400
Apartaestudio $ 1875
Apartamento familiar $ 2500
Local comercial $ 3575
Oficina $ 3975
	*/
	


	//STATIC??
	protected HashMap<String,Double> valorUni;
	
	//STATIC???
	public void listaValores(){
		valorUni=new HashMap<String,Double>();
		this.valorUni.put("Casa rural", 1525.0);
		this.valorUni.put("Casa en conjunto cerrado", 2225.0);
		this.valorUni.put("Casa independiente", 3400.0);
		this.valorUni.put("Apartaestudio", 1875.0);
		this.valorUni.put("Apartamento familiar", 2500.0);
		this.valorUni.put("Local comercial", 3575.0);
		this.valorUni.put("Oficina", 3975.0);
		this.valorUni.put("zero", 0d);
	}
	
	
	//atr
	protected int idInmo;
	protected int area;
	protected String direccion;
	protected double precioVenta;

	
	
	 Inmueble(int idInmo, int area, String direccion) {
		
		this.idInmo = idInmo;
		this.area = area;
		this.direccion = direccion;
		this.precioVenta=0d;
	}
	
	/**
	 * Metodo que a partir del valorArea de un inmueble calcula el precio de venta
	 * @param valorAreaUnitaria el valor del area de un inmueble segun tabla
	 * @return precio de venta
	 * */
	 void precioVenta() {
	
		 this.precioVenta=area*valorUni.get("zero");
	 }

	 

	public double getPrecioVenta() {
		return precioVenta;
	}
	public int getArea() {
		return area;
	}
	
	 public static void guardarArrayList(ArrayList<Inmueble> inmo) {
	        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOMBRE_FICHERO))) {
	            oos.writeObject(inmo);
	            System.out.println("Array guardado correctamente");
	        } catch (IOException e) {
	            System.out.println("Error al guardar");
	        }
	    }
	 
	   public static ArrayList<Inmueble> cargarArrayList() {
		   ArrayList<Inmueble> lista;
	        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOMBRE_FICHERO))) {
	            lista = (ArrayList<Inmueble>) ois.readObject();
	            System.out.println("Arraylist cargado");
	        } catch (IOException | ClassNotFoundException e) {
	            System.out.println("Error al cargar");
	            lista = new ArrayList<Inmueble>(new ArrayList<>());
	        }
	        return lista;
	    }

	@Override
	public String toString() {
		return "Inmueble: idInmo=" + idInmo + ", area=" + area + ", direccion=" + direccion + ", precioVenta="
				+ precioVenta;
	}



	
}
