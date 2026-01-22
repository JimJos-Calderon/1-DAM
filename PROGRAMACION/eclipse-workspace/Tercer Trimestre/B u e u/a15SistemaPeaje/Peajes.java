package a15SistemaPeaje;

import java.util.ArrayList;
import java.util.Vector;

public class Peajes {

	String nombre;
	String departamento;
	ArrayList<Vehiculos> vehiculos;
	double totalPeajes;
	static int totalCamiones=0;
	static int totalMotos=0;
	static int totalCoches=0;
	
	public Peajes(String nombre, String departamento, ArrayList<Vehiculos> vehiculos, int totalPeajes) {
		super();
		this.nombre = nombre;
		this.departamento = departamento;
		vehiculos = new ArrayList<Vehiculos>();
		this.totalPeajes = totalPeajes;
	}

	public String getNombre() {
		return nombre;
	}

	private void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public ArrayList getVehiculos() {
		return vehiculos;
	}

	public void setVehiculos(ArrayList vehiculos) {
		this.vehiculos = vehiculos;
	}

	public double getTotalPeajes() {
		return totalPeajes;
	}

	public void setTotalPeajes(int totalPeajes) {
		this.totalPeajes = totalPeajes;
	}

	public static int getTotalCamiones() {
		return totalCamiones;
	}

	public static void setTotalCamiones(int totalCamiones) {
		Peajes.totalCamiones = totalCamiones;
	}

	public static int getTotalMotos() {
		return totalMotos;
	}

	public static void setTotalMotos(int totalMotos) {
		Peajes.totalMotos = totalMotos;
	}

	public static int getTotalCoches() {
		return totalCoches;
	}

	public static void setTotalCarros(int totalCarros) {
		Peajes.totalCoches = totalCarros;
	}
	
	public void addVehiculo(Vehiculos vehiculo) {
		vehiculos.add(vehiculo);
	}
	
	public double calcularPeaje(Vehiculos vehiculo) {
		double aux;
		if(vehiculo instanceof Coche) {
			totalCoches++;
			aux= Coche.getValorPeaje();
			totalPeajes+=aux;
			
		return aux;
		}else if(vehiculo instanceof Moto) {
			totalMotos++;
			aux= Moto.getValorPeaje();
			totalPeajes+=aux;
			
			return aux;
		}else if(vehiculo instanceof Camion) {
			totalCamiones++;
			Camion camion=(Camion) vehiculo;
			aux=camion.getValorPeaje();
			totalPeajes+=aux;
			
			return aux;
		}else return -1;
		
	}

	@Override
	public String toString() {
		return "Peajes [nombre=" + this.getNombre() + ", departamento=" + this.getDepartamento() + ", totalPeajes=" + getTotalPeajes() + "]";
	}
	
	
	
	
	
}
