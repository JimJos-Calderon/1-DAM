package repaso;

public class triangulorectangulo {
    private int cateto1;
    private int cateto2;

    public triangulorectangulo(int cateto1, int cateto2) {
        this.cateto1 = cateto1;
        this.cateto2 = cateto2;
    }

    public int getCateto1() {
        return cateto1;
    }

    public void setCateto1(int cateto1) {
        this.cateto1 = cateto1;
    }

    public int getCateto2() {
        return cateto2;
    }

    public void setCateto2(int cateto2) {
        this.cateto2 = cateto2;
    }

    @Override
    public String toString() {
        return "triangulorectangulo [cateto1=" + cateto1 + ", cateto2=" + cateto2 + "]";
    }

    public double area() {
        return 0.5 * this.cateto1 * this.cateto2;
    }

    public double calculoHipotenusa() {
        return Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));
    }

    public double perimetro() {
        return this.cateto1 + this.cateto2 + this.calculoHipotenusa();
    }

    // metodo para saber si el triangulo rectangulo es escaleno, isoceles o
    // quilatero

    public void tipoTriangulo(){
        if(cateto1==cateto2)
        System.out.println("Triangulo isoceles");
        else
        System.out.println("Triangulo escaleno.");
    }
}
