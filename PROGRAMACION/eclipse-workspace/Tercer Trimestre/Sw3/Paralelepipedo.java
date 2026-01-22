package Sw3;

public class Paralelepipedo extends FiguraGeometrica {
    private double largo;  
    private double ancho; 
    private double altura; 

    public Paralelepipedo(double largo, double ancho, double altura) {
        this.largo = largo;
        this.ancho = ancho;
        this.altura = altura;
        this.setVolumen(this.calcularVolumen());
        this.setSuperficie(this.calcularSuperficie());
    }

    public double calcularVolumen() {
        return this.largo * this.ancho * this.altura;
    }

    public double calcularSuperficie() {
        return 2 * (this.largo * this.ancho + this.largo * this.altura + this.ancho * this.altura);
    }
}