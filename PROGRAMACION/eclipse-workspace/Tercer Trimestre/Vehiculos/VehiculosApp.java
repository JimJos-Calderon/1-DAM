package Vehiculos;

public class VehiculosApp {
    public static void main(String[] args) {

        Terrestre camioneta = new Terrestre(100, 250);
        System.out.println("Terrestre -->Camioneta");
        System.out.println(camioneta);
        camioneta.acelerar(50);
        System.out.println("Nueva Velocidad actual");
        System.out.println(camioneta);

        Acuatico motoAcuatica = new Acuatico(50, 110);
        System.out.println("Acuatico-->Moto acuática");
        System.out.println(motoAcuatica);
        System.out.println("Revoluciones del motor = " +
                motoAcuatica.calcularRevolucionesMotor(1200, 2));
        motoAcuatica.recomendarVelocidad(20);
        System.out.println(motoAcuatica);


        VehiculoAereo albion= new VehiculoAereo(500, 1000);
        System.out.println(albion);

        albion.acelerar(400);
        albion.despegar();
        albion.volar();
        albion.aterrizar();

        System.out.println(albion.calcularRevolucionesMotor(1000, 5));
        albion.frenar(800);
        System.out.println(albion);

        System.out.println(albion.encender("ACME"));

       

    }

}
