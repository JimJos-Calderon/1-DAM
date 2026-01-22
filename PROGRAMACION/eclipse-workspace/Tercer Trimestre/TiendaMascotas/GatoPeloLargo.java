package TiendaMascotas;

public class GatoPeloLargo extends Gato {

    enum raza {
        angora, himalayo, balines, somali
    }

    private raza PeloLargo;

    public GatoPeloLargo(String nombre, int edad, String color, double saltAltura, double saltoLargura,
            raza peloLargo) {
        super(nombre, edad, color, saltAltura, saltoLargura);
        PeloLargo = peloLargo;
    }

    @Override
    public String toString() {
        return super.toString() + "raza= " + PeloLargo;

    }

    @Override
    public String sonido() {
        // TODO Auto-generated method stub
        return super.sonido() + " y son monos";
    }

}
