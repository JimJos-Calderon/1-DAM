package repaso;

public class cuadrado {
    private int lado;

    public cuadrado(int lado) {
        this.lado = lado;
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }

    @Override
    public String toString() {
        return "cuadrado [lado=" + lado + "]";
    }
    
    public double area(){
        return Math.pow(lado,2);
    }

    public double perimetro(){
        return this.lado*4;
    }
}
