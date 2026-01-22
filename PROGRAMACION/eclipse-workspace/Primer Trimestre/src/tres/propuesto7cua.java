package tres;

import java.util.Random;

public class propuesto7cua {
    //tirando 1000 veces un dado cuenta el numero de veces que aparece un 6
    public static void main(String[] args) {
        int contador = 0;
        for (int j = 0; j < 1000; j++) {
            Random rndm = new Random();
            int valor = 1+rndm.nextInt(6);
            System.out.println("Se ha generado: " + valor);
            if (valor==6) {
                contador++;
            }
        }//for
        System.out.println("Las veces que sale 6 es: "+ contador);
        
        
    }

}
