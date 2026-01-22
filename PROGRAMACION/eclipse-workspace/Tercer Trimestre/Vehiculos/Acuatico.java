package Vehiculos;

public class Acuatico extends Vehiculo implements Motor, Vela {
    public Acuatico(int velocidadActual, int velocidadMaxima) {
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

    public int calcularRevolucionesMotor(int fuerza, int radio) {
        return (fuerza * radio);
    }

    public void recomendarVelocidad(int velocidadViento) {
        if (velocidadViento > 80 || velocidadViento < 10) {
            this.velocidadActual = 0;
        }
    }
}
