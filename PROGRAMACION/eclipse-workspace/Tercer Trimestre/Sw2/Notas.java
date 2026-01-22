package Sw2;

import java.util.ArrayList;

public class Notas {

    public ArrayList<Double> listaNotas;

    public Notas() {
        listaNotas = new ArrayList<Double>();
    }

    public double calcularPromedio() {
        return listaNotas.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);
    }

    public double calcularDesviacion() {
        double prom = calcularPromedio();
        return Math.sqrt(listaNotas.stream()
                .mapToDouble(n -> Math.pow(n - prom, 2))
                .average()
                .orElse(0));
    }

    public double calcularMayor() {
        return listaNotas.stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElse(Double.NaN);
    }

    public double calcularMenor() {
        return listaNotas.stream()
                .mapToDouble(Double::doubleValue)
                .min()
                .orElse(Double.NaN);
    }
}