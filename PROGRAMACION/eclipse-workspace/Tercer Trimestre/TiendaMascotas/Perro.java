package TiendaMascotas;

public class Perro extends Mascota {

    protected double peso;
    protected boolean muerde;

    

    public Perro(String nombre, int edad, String color, double peso, boolean muerde) {
        super(nombre, edad, color);
        this.peso = peso;
        this.muerde = muerde;
    }

    @Override
    public String toString() {
        return "Perro [peso=" + peso + ", muerde=" + muerde + "]";
    }

    @Override
    public String sonido() {
        // TODO Auto-generated method stub
        return "Los perros ladran";
    }

}
