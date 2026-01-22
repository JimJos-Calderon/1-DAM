package Pista;

public class Moto extends Vehiculo {
    static double valorPeaje = 4.53;

    Moto(String placa) {
        super(placa);
    }

    public static double getValorPeaje() {
        return valorPeaje;
    }

    private static void setValorPeaje(double valorPeaje) {
        valorPeaje = valorPeaje;
    }

    @Override
    public String toString() {
        return "Moto [ Matricula--> " + this.getPlaca() + " Peaje-->" + getValorPeaje() + " ]";
    }

}
