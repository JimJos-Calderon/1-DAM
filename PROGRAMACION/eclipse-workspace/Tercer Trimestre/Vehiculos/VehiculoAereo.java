package Vehiculos;

public class VehiculoAereo extends Vehiculo implements Motor, Reactor {
    public VehiculoAereo(int velocidadActual, int velocidadMaxima) {
        // Invoca al constructor de la clase padre
        super(velocidadActual, velocidadMaxima);
    }

    void acelerar(int velocidad) {
        int vel = velocidadActual + velocidad;
        if (vel > velocidadMaxima) {
            /* La velocidad actualizada no puede superar la velocidad máxima */
            System.out.println("Supera la velocidad máxima permitida");
        } else { /*
                  * Si no supera la velocidad máxima, se actualiza la
                  * velocidad actual
                  */
            this.velocidadActual = vel;
        }
    }

    void frenar(int velocidad) {
        int vel = velocidadActual - velocidad;
        if (vel < 0) { // La velocidad actualizada no puede ser negativa
            System.out.println("La velocidad no puede ser negativa");
        } else { /*
                  * Si la velocidad no se vuelve negativa, se actualiza la
                  * velocidad actual
                  */
            this.velocidadActual = vel;
        }
    }

    void despegar() {
        System.out.println(this.getClass().getName() + "Esta despegando");
    }

    void aterrizar() {
        System.out.println(this.getClass().getName() + "Esta aterrizando");
    }

    void volar() {
        System.out.println(this.getClass().getName() + "Esta aterrizando");
    }

    @Override
    public String encender(String string) {
        return "El reactor marca " + string + " esta encendido.";
    }

    @Override
    public String apagar(String string) {
        return "El reactor marca " + string + " esta apagado.";
    }

    public int calcularRevolucionesMotor(int fuerza, int radio) {
        return (fuerza * radio);
    }

}
