package tres;

import java.util.Random;

public class propuesto7ter {
    // generea un intervalo entre 0 y 1000
    // cuenta los numeros pares generados
    // usa random
    public static void main(String[] args) {
        int contador = 0;
        for (int j = 0; j < 500; j++) {
            Random rndm = new Random();
            int valor = 1+rndm.nextInt(1001);
            System.out.println("Se ha generado: " + valor);
            if (valor%2==0) {
                contador++;
            }
        }//for
        System.out.println("Los numeros pares son: "+ contador);
        System.out.println("Los numeros impares son: " +(500-contador));
    }//main
}//fin
