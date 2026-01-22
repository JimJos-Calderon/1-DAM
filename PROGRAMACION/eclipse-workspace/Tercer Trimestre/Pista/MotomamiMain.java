package Pista;

public class MotomamiMain {
    public static void main(String[] args) {
        Peaje peaje = new Peaje("Vilaboa", "PO", null);
        Camion camion1 = new Camion("PKA-420", 2);
        peaje.addVehiculo(camion1);
        peaje.calcularPeaje(camion1);
        System.out.println(camion1);

        Camion camion2 = new Camion("KLM-420", 3);
        peaje.addVehiculo(camion2);
        peaje.calcularPeaje(camion2);
        System.out.println(camion2);

        Camion camion3 = new Camion("XXX-420", 4);
        peaje.addVehiculo(camion3);
        peaje.calcularPeaje(camion3);
        System.out.println(camion3);

        Moto moto1= new Moto("ABC-420");
        peaje.addVehiculo(moto1);
        peaje.calcularPeaje(moto1);
        System.out.println(moto1);
        
        Moto moto2= new Moto("AAA-420");
        peaje.addVehiculo(moto2);
        peaje.calcularPeaje(moto2);
        System.out.println(moto2);

        Coche coche1= new Coche("CCC-420");
        peaje.addVehiculo(coche1);
        peaje.calcularPeaje(coche1);
        System.out.println(coche1);
        
        Coche coche2= new Coche("DDD-420");
        peaje.addVehiculo(coche2);
        peaje.calcularPeaje(coche2);
        System.out.println(coche2);


        System.out.println("RESUMEN DEL DIA");
        peaje.imprimir();
    }

}
