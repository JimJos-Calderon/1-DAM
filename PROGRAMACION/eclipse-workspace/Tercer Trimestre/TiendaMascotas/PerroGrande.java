package TiendaMascotas;

public class PerroGrande extends Perro {
    enum razas {
        pastorAleman, doberman, rotweiller
    }

    private razas Grande;

    

    public PerroGrande(String nombre, int edad, String color, double peso, boolean muerde, razas grande) {
        super(nombre, edad, color, peso, muerde);
        Grande = grande;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString() + "raza = " + Grande;
    }

    @Override
    public String sonido() {
        // TODO Auto-generated method stub
        return super.sonido() + " y estos amedrentan";
    }

}
