package listas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IntSummaryStatistics;
import java.util.Random;

// Ejercicio 2

// Realiza un programa que introduzca valores aleatorios (entre 0 y 100) en un
// ArrayList y que luego calcule la suma, la media, el máximo y el mínimo de
// esos números. El tamaño de la lista también será aleatorio y podrá oscilar entre
// 10  y 20 elementos ambos inclusive.
public class Ejercicio2 {

    public static void main(String[] args) {

        Random random = new Random();
        Integer tamano = random.nextInt(10, 21);
        System.out.println("Tamaño lista: " + tamano);
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        for (int i = 0; i < tamano; i++) {
            Integer integer = random.nextInt(100);
            System.out.println("Generado: " + integer);
            numeros.add(integer);

        }

        // for (Integer itgr : numeros) {
        // System.out.println(itgr);
        // }
        System.out.println(numeros);
        // Collections.sort(null);
        numeros.sort(null);
        System.out.println(numeros);
        // calcule la suma, la media, el maximo y el minimo de esos
        System.out.println("Maximo es: " + Collections.max(numeros));
        System.out.println("El minimo es: " + Collections.min(numeros));

        // recorrer todo un array
        int suma = 0;
        for (Integer i : numeros) {
            suma += i;
        }
        System.out.println("La suma: " + suma);
        System.out.println("La media es: " + (float) suma / numeros.size());

        // Usar IntSummaryStatistics para calcular estadisticas
        IntSummaryStatistics stats = numeros.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();

        //imprimir resultados
        System.out.println("Lista: " +numeros);
        System.out.println("Tamaño de la lista: " +numeros.size());
        System.out.println("Suma: " +stats.getSum());
        System.out.println("Media: " +stats.getAverage());
        System.out.println("Máximo: " +stats.getMax());
        System.out.println("Mínimo: " +stats.getMin());

        //con streams pero mas facil
        //calcular suma
        int Suma=numeros.stream().mapToInt(Integer::intValue).sum();

        //calcular promedio
        double Promedio =numeros.stream().mapToInt(Integer::intValue).average().orElse(0.0);

        //calcular maximo
        int maximo =numeros.stream().mapToInt(Integer::intValue).max().orElse(100);

        //calcular minimo
        int minimo=numeros.stream().mapToInt(Integer::intValue).min().orElse(0);
    }

}
