package repaso;

public class Circulo {
    static final double PI = 3.141592;
    private int radio;

    public Circulo(int radio) {
        this.radio = radio;
    }

    public int getRadio() {
        return radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
    }

    @Override
    public String toString() {
        return "Circulo [radio=" + radio + "]";
    }

    public double area() {
        return PI*this.radio*tis.radio;
    }
    public double perimetro() {
        return 2*PI*this.radio;
    }
}
