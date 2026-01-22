package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_2A;

public class Conversor {
    public double euroADolar = 0.9345794392523364;
    public double dolarAEuro = 1.07;

    

    public Conversor(double euroADolar, double dolarAEuro) {
        this.euroADolar = euroADolar;
        this.dolarAEuro = dolarAEuro;
    }
    public double convertirADolares(int euros) {
        return (euros * euroADolar)  ;
    }
    public double convertirAEuros(int dolares) {
        return (dolares * dolarAEuro)  ;
    }

}
