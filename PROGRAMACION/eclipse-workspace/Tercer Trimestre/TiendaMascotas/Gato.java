package TiendaMascotas;

public class Gato extends Mascota {
    protected double saltAltura;
    protected double saltoLargura;

    /* Constructor */

    public Gato(String nombre, int edad, String color, double saltAltura, double saltoLargura) {
        super(nombre, edad, color);
        this.saltAltura = saltAltura;
        this.saltoLargura = saltoLargura;
    }

    /* To String */
    @Override
    public String toString() {
        return "Gato [saltAltura=" + saltAltura + ", saltoLargura=" + saltoLargura + ", nombre=" + nombre + "]";
    }

    @Override
    public String sonido() {
        return "Los gatos ronronea y maullan";
    }

}
