package Arrays;

import java.util.Arrays;
import java.util.Random;

public class Ejercicio11ExamenPrimo {
    // Ejercicio 11
    // Realiza un programa que pida 10 números por teclado y que los almacene en
    // un array. A continuación se mostrará el contenido de ese array junto al
    // índice
    // (0 – 9) utilizando para ello una tabla. Seguidamente el programa pasará los
    // primos a las primeras posiciones, desplazando el resto de números (los que no
    // son primos) de tal forma que no se pierda ninguno. Al final se debe mostrar
    // el
    // array resultante.
    public static boolean esPrimo(int n) {

        //Variables
        boolean primo = true;
        int i = 2;

        //Inicio bucle
        while (i < n && primo) { // Si i es menor que n y que primo

            if (n % i == 0) { // Si el resto de n entre i es igual a 0
                primo = false; // Convierte primo a false
            }
            i++; // Le suma 1 a i
        }
        return primo;
    } //Fin metodo

    public static int[] reorganizarPrimos(int[] array) {
        int[] primos = Arrays.stream(array).filter(num -> esPrimo(num)).toArray();
        int[] noprimos = Arrays.stream(array).filter(num -> !esPrimo(num)).toArray();

        int resultado[] = new int[array.length];
        System.arraycopy(primos, 0, resultado, 0, primos.length);
        System.arraycopy(noprimos, 0, resultado, primos.length, noprimos.length);

        return resultado;
    }

    public static void main(String[] args) {
        int[] datos = new int[50];
        Random random = new Random();
        // llenar el vector con numeros aleatorios entre 1 y 10
        for (int i = 0; i < datos.length; i++) {
            datos[i] = 1 + random.nextInt(100);
        }

        System.out.println(Arrays.toString(datos));

        int[]nuevo=reorganizarPrimos(datos);
        System.out.println(Arrays.toString(nuevo));


    }

}
