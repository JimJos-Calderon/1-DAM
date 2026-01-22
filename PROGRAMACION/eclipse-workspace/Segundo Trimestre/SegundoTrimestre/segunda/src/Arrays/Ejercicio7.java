package Arrays;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio7 {
    // Ejercicio 7
    // Escribe un programa que genere 100 números aleatorios del 0 al 20 y que los
    // muestre por pantalla separados por espacios. El programa pedirá entonces por
    // teclado dos valores y a continuación cambiará todas las ocurrencias del
    // primer valor por el segundo en la lista generada anteriormente. Los números que se
    // han cambiado deben aparecer entrecomillados.
    public static void main(String[] args) {
        int[] datos = new int[100];
        Random random = new Random();
        // llenar el vector con numeros aleatorios entre 0 y 20
        for (int i = 0; i < datos.length; i++) {
            datos[i] = 0 + random.nextInt(20);
        }

        // System.out.println(Arrays.toString(datos));

        Scanner sc = new Scanner(System.in);
        System.out.println("Dime un entero para SALIR: ");
        int salir = sc.nextInt();
        System.out.println("Dime un entero para ENTRAR fuera de rango: ");
        int entrar = sc.nextInt();

        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == salir)
                datos[i] = entrar;
        }

        for (int j = 0; j < datos.length; j++) {
            if (datos[j] == entrar)
                System.out.println(datos[j] + "\t" + "ENTRAR");
            else
                System.out.println(datos[j]);
        }


        sc.close();
    }
}
