package ExamenJimmyCalderon;

public class Longitud {
    double pies;
    double pulgadas;

    public Longitud() {
        this.pies = 0;
        this.pulgadas = 0;
    }

    public Longitud(double pies, double pulgadas) {
        this.pies = pies;
        this.pulgadas = pulgadas;
    }

    public double getPies() {
        return pies;
    }

    public void setPies(double pies) {
        this.pies = pies;
    }

    public double getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(double pulgadas) {
        this.pulgadas = pulgadas;
    }

    @Override
    public String toString() {
        return "Longitud [pies=" + pies + ", pulgadas=" + pulgadas + "]";
    }

    public double medidas(double pulgadas, double pies) {
        pies = pies * 30.48;
        pulgadas = pulgadas * 2.54;

        return pies + pulgadas;
    }

}
