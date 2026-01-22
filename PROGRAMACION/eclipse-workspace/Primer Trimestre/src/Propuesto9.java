import java.util.Scanner;

public class Propuesto9 {
    // atributos
    private double kms;
    private double litros;
    private double vmed;
    private double pgas;

    // constructores
    public Propuesto9(double kms, double litros, double vmed, double pgas) {
        this.kms = kms;
        this.litros = litros;
        this.vmed = vmed;
        this.pgas = pgas;
    }

    // setters getters
    public double getKms() {
        return kms;
    }

    public void setKms(double kms) {
        this.kms = kms;
    }

    public double getLitros() {
        return litros;
    }

    public void setLitros(double litros) {
        this.litros = litros;
    }

    public double getVmed() {
        return vmed;
    }

    public void setVmed(double vmed) {
        this.vmed = vmed;
    }

    public double getPgas() {
        return pgas;
    }

    public void setPgas(double pgas) {
        this.pgas = pgas;
    }

    // metodos propios de los objetos de la clase
    public double dimeTiempo() {
        return kms / vmed;
    }

    public double consumoMedio() {
        double aux = litros / kms;
        return aux * 100;
    }

    public double consumoEuros() {
        double aux = this.consumoMedio();
        return aux * pgas;
    }

    @Override
    public String toString() {
        return "Propuesto9 [kms=" + kms + ", litros=" + litros + ", vmed=" + vmed + ", pgas=" + pgas + "]";
    }

    // metodos para los datos
    public void pillaDatos() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime lectura de Kilometros: ");
        kms=sc.nextDouble();
        System.out.println("Dime lectura de litros: ");
        litros=sc.nextDouble();
        System.out.println("Dime lectura de velocidad");
        vmed=sc.nextDouble();
        System.out.println("Dime precio de la gasolina: ");
        pgas=sc.nextDouble();
        sc.close();
    }

    public void muestrameLosDatos() {
        System.out.println("Los Kilometros son: "+kms);
        System.out.println("Los Litros de consumo son: "+litros);
        System.out.println("La velocidad media es: "+vmed);
        System.out.println("El precio de la Gasolina es: "+pgas);

    }

}// fin Class
