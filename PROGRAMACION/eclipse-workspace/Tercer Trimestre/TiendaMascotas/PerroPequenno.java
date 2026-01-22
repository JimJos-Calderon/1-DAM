package TiendaMascotas;

public class PerroPequenno extends Perro {
    enum razas {
        caniche, yorkshireTerrier, schnauzer, chihuahua
    }

    private razas Pequeno;

    public PerroPequenno(String nombre, int edad, String color, double peso, boolean muerde, razas pequeno) {
        super(nombre, edad, color, peso, muerde);
        Pequeno = pequeno;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString() + "raza = " + Pequeno;
    }

    @Override
    public String sonido() {
        // TODO Auto-generated method stub
        return super.sonido() + " mierdi guau";
    }

}
