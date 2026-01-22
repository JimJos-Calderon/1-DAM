package Pista;

import java.util.ArrayList;

public class Peaje {
    String nombre;
    String departamento;
    ArrayList<Vehiculo> vehiculos;
    double totalPeaje = 0;
    static int totalCamiones = 0;
    static int totalMotos = 0;
    static int totalCoches = 0;

    public Peaje(String nombre, String departamento, ArrayList<Vehiculo> vehiculos) {
    this.nombre = nombre;
    this.departamento = departamento;
    this.vehiculos = new ArrayList<Vehiculo>();  // Fixed: initialize the class field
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

    private void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void addVehiculo(Vehiculo vehiculo) {
        vehiculos.add(vehiculo);
    }

    public  double calcularPeaje(Vehiculo vehiculo) {
        double aux;
        if (vehiculo instanceof Coche) {
            totalCoches++;
            aux = Coche.getValorPeaje();
            totalPeaje += aux;
            return aux;
        } else if (vehiculo instanceof Moto) {
            totalMotos++;
            aux = Moto.getValorPeaje();
            totalPeaje += aux;
            return aux;
        } else if (vehiculo instanceof Camion) {
            totalCamiones++;
            Camion cam= (Camion) vehiculo;
            aux = cam.getValorPeaje(); /* camion.numeroEjes*camion.valorPeajeEje; */
            totalPeaje += aux;
            return aux;
        } else
            return -1;

    }

    public double getTotalPeaje() {
        return totalPeaje;
    }

    public void setTotalPeaje(double totalPeaje) {
        this.totalPeaje = totalPeaje;
    }

    public void imprimir() {
        System.out.println("Peaje= " + this.getNombre());
        System.out.println("Ubicacion= " + this.getDepartamento());
        System.out.println("Total de coches= " + totalCoches);
        System.out.println("Total motos= " + totalMotos);
        System.out.println("Total camiones= " + totalCamiones);
        int totalVehiculos = totalCoches + totalMotos + totalCamiones;
        System.out.println("Total de vehiculos= " + totalVehiculos);

        System.out.println("Dinero total= $" + this.getTotalPeaje());
    }

}
