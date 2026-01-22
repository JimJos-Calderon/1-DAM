package tres;

import java.util.Random;

public class propuesto7 {
    public static void main(String[] args) {

        int mayor =800;
        int menor = 800;
        for (int j = 0; j < 1000; j++) {
            Random rnd = new Random();
            // nextInxt genera entre 0 y 99 ambos inclusive
            //el numero que sumo es el que marca el principio del intervalo 
            int valor = 700 + rnd.nextInt(201);
            System.out.println("Se ha generado: " + valor);
            if (valor >= mayor) {
                mayor = valor;
            }
            if (valor <= menor) {
                menor = valor;

            }
        } // for
        System.out.println("el mayor es: " + mayor);
        System.out.println("el menor es: " + menor);
    }// main

}// fin
