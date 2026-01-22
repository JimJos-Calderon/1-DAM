public class Propuesto12 {

    // 11. El restaurante mejicano de Israel cuya especialidad son las papas con
    // chocos nos pide
    // diseñar un método con el que se pueda saber cuántos clientes pueden atender
    // con la materia prima que tienen en el
    // almacén. El método recibe la cantidad de papas y chocos en kilos y devuelve
    // el número de clientes que puede atender
    // el restaurante teniendo en cuenta que por cada tres personas, Israel utiliza
    // un kilo de papas y medio de chocos.

    // atributos

    private double patatas;
    private double chocos;

    Propuesto12() {
        patatas = 0;
        chocos = 0;
    }

    public Propuesto12(double p, double c) {
        this.patatas = p;
        this.chocos = c;
    }

    // getter y setters
    public double getPatatas() {
        return patatas;
    }

    public void setPatatas(double patatas) {
        this.patatas = patatas;
    }

    public double getChocos() {
        return chocos;
    }

    public void setChocos(double chocos) {
        this.chocos = chocos;
    }
    //no utilizar sin mostrar
    private int dimeClientes() {
        int num = 0;
        // calculos
        // mientras hay mas o igual a un kilo de patatas yyyyy
        while ((this.patatas >= 1) && (this.chocos >= 0.5)) {
            // haz
            // num aumento en 3
            num += 3;
            // patatas quito 1 Kilo
            this.patatas -= 1;
            // chocos quito 0'5 kilo
            this.chocos -= 0.5;
        } // y vuelvo a mirar

        return num;

    }

    @Override
    public String toString() {
        return "ALMACEN [patatas=" + patatas + ", chocos=" + chocos + "]";
    }

    public void addPatatas(double x) {
        this.patatas += x;
    }

    public void addChocos(double x) {
        this.chocos += x;
    }
    //deberiamos testearlo antes de darlo por bueno 
    public void muestraComensales(){
        System.out.println("podemos dar de comner a: "+this.dimeClientes());
    }

}
