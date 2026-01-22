package Arrays;

import java.util.Arrays;
import java.util.Random;

// Ejercicio 9
// Realiza un programa que pida 8 números enteros y que luego muestre esos
// números junto con la palabra “par” o “impar” según proceda.

public class Ejercicio9ParesImpares {

    public static int[] reorganizarParesImpares(int[] array) {
        // obtener los pares usando Arrays.stream().filter()
        int[] pares = Arrays.stream(array)
                .filter(num -> num % 2 == 0)// Filtrar los pares
                .toArray();

        // Obtener los impares usando Arrays.stream().filter()
        int[] impares = Arrays.stream(array)
                .filter(num -> num % 2 != 0)
                .toArray();

        // Combinar pares e impares en un solo array
        int[] resultado = new int[array.length];
        System.arraycopy(pares, 0, resultado, 0, pares.length); // Copiar los pares al inicio
        System.arraycopy(impares, 0, resultado, pares.length, impares.length);// Copiar los impares despues de

        return resultado;
    }

    public static void main(String[] args) {
        int[] datos = new int[80];
        Random random = new Random();
        // llenar el vector con numeros aleatorios entre 1 y 10
        for (int i = 0; i < datos.length; i++) {
            datos[i] = 1 + random.nextInt(10);
        }

        System.out.println(Arrays.toString(datos));

        int cuentapares = 0;
        int cuentaimpares = 0;

        for (int i = 0; i < datos.length; i++) {
            if (datos[i] % 2 == 0) {
                System.out.println(datos[i] + "\t" + " PAR");
                cuentapares++;
            } else {
                System.out.println(datos[i] + "\t" + " IMPAR");
                cuentaimpares++;
            }
        }
        System.out.println("Pares: " + cuentapares);
        System.out.println("Impares: " + cuentaimpares);

        int[] pares = new int[cuentapares];
        int[] impares = new int[cuentaimpares];

        int par = 0;
        int impar = 0;

        // reparte los datos en cada array o bine va a pares o bien a impares
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] % 2 == 0) {
                pares[par] = datos[i];
                par++;
            } else {
                impares[impar] = datos[i];
                impar++;
            }
        }
        System.out.println(Arrays.toString(pares));
        System.out.println(Arrays.toString(impares));

        // Ejercicio 10
        // Escribe un programa que genere 20 números enteros aleatorios entre 0 y 100
        // y que los almacene en un array. El programa debe ser capaz de pasar todos
        // los números pares a las primeras posiciones del array (del 0 en adelante) y
        // todos los números impares a las celdas restantes. Utiliza arrays auxiliares
        // si es // necesario.

        System.out.println("Ejercicio 10");

        int [] nuevo=reorganizarParesImpares(datos);

        System.out.println(Arrays.toString(nuevo));

        

    }// main

}
