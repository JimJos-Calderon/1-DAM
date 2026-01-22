package Pista;

public class Camion extends Vehiculo {
    /* Atributo estatico que identifica el valor de peaje a pagar por EJE */
    static double valorPeaje = 3.53;
    int numeroEjes;

    Camion(String placa, int ejes) {
        super(placa);
        this.numeroEjes = ejes;
    }

    public  double getValorPeaje() {

        return valorPeaje * this.numeroEjes;
    }

    private static void setValorPeaje(double valorPeaje) {
        valorPeaje = valorPeaje;
    }

    public int getNumeroEjes() {
        return numeroEjes;
    }

    public void setNumeroEjes(int numeroEjes) {
        this.numeroEjes = numeroEjes;
    }

    @Override   
    public String toString() {
        return "Camion [ Matricula--> " + this.getPlaca() + " Peaje-->" + getValorPeaje() + " Ejes-->" + getNumeroEjes()
                + " ]";
    }

}
