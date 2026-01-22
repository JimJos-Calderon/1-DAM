package TiendaMascotas;

public class GatoPeloCorto extends Gato {
    enum raza {
        azulRuso, britanico, manx, devonRex
    }

    private raza PeloCorto;

    public GatoPeloCorto(String nombre, int edad, String color, double saltAltura, double saltoLargura,
            raza peloCorto) {
        super(nombre, edad, color, saltAltura, saltoLargura);
        PeloCorto = peloCorto;
    }

    @Override
    public String toString() {
        return super.toString() + "raza= " + PeloCorto;

    }

    @Override
    public String sonido() {
        // TODO Auto-generated method stub
        return super.sonido() + " y son calurosos";
    }

}
