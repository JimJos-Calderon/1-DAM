public class PropuestoSatelite5 {

    /* atributos */
    private double meridiano;
    private double paralelo;
    private double distancia_tierra;

    // constructor con todos los parametros
    PropuestoSatelite5(double m, double p, double d) {
        meridiano = m;
        paralelo = p;
        distancia_tierra = d;
    }

    // constructor sin parametros
    PropuestoSatelite5() {
        meridiano = paralelo = distancia_tierra = 0;
    }

    /* metodos setter y getter */
    public double getMeridiano() {
        return meridiano;
    }

    public void setMeridiano(double meridiano) {
        this.meridiano = meridiano;
    }

    public double getParalelo() {
        return paralelo;
    }

    public void setParalelo(double paralelo) {
        this.paralelo = paralelo;
    }

    public double getDistancia_tierra() {
        return distancia_tierra;
    }

    public void setDistancia_tierra(double distancia_tierra) {
        this.distancia_tierra = distancia_tierra;
    }

    // se llama asi porque le peto al truñer
    public void setPosicion(double m, double p, double d) {
        meridiano = m;
        paralelo = p;
        distancia_tierra = d;
    }

    public void printPosicion() {

        System.out.println("El satelite se encuentra en el paralelo " + paralelo + "y el Meridiano" + meridiano
                + " a una distancia de la tierra de " + distancia_tierra + " Kilometros");
    }

    @Override
    public String toString() {
        return "Satelite [meridiano=" + meridiano + ", paralelo=" + paralelo + ", distancia_tierra=" + distancia_tierra
                + "]";
    }
// nuevos metodos propuesto 5
    public void variaAltura(double desplazamiento) {
        if (distancia_tierra + desplazamiento < 0)
            System.out.println("Estas chiguireando.....");
        else
            this.distancia_tierra += desplazamiento;
    }

    public boolean enOrbita() {
        if (this.distancia_tierra == 0)
            return false;
        else
            return true;
    }
    
public void variaPosicion(double variap, double variam){
    this.paralelo+=variap;
    this.meridiano+=variam;
}
}// fin


