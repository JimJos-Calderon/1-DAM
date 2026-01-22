package repaso;

public class triangulo {
    private int base;
    private int altura;
    public triangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;
    }
    public int getBase() {
        return base;
    }
    public void setBase(int base) {
        this.base = base;
    }
    public int getAltura() {
        return altura;
    }
    public void setAltura(int altura) {
        this.altura = altura;
    }
    @Override
    public String toString() {
        return "triangulo [base=" + base + ", altura=" + altura + "]";
    }
    

    public double area(){
        return 0.5*this.base*this.altura;
    }

    

}
