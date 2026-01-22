package TiendaMascotas;

public class GatoSinPelo extends Gato {

    enum razas {
        esfinge, elfo, donskoy
    }

    private razas SinPelo;

    public GatoSinPelo(String nombre, int edad, String color, double saltAltura, double saltoLargura, razas sinPelo) {
        super(nombre, edad, color, saltAltura, saltoLargura);
        SinPelo = sinPelo;
    }

    @Override
    public String toString() {
        return super.toString() + "raza= " + SinPelo;

    }

    @Override
    public String sonido() {
        // TODO Auto-generated method stub
        return super.sonido() + " y dan grimilla";
    }
}
