package Arrays;

import java.util.Scanner;

public class Ejercicio5MaxyMin {
    // Escribe un programa que pida 10 numeros por teclado y que luego muestre los
    // numeros introducidos junto con las palabras "maximo" y "minimo" al lado del
    // maximo y del minimo respectivamente
    public static void main(String[] args) {

        int[] array = new int[10];

        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < array.length; i++) {
            System.out.println("Introduce los numeros");
            array[i] = sc.nextInt();
        }
        int max = array[0];
        int min = array[0];

        for (int i = 0; i < array.length; i++) {
            if (array[i] > max)
                max = array[i];

            if (array[i] < min)
                min = array[i];
        }

        
        for (int j = 0; j < array.length; j++) {
            if (array[j] == max) {
                System.out.println(array[j] + "\t" + "maximo");
            } else if (array[j] == min) {
                System.out.println(array[j] + "\t" + "minimo");
            } else
                System.out.println(array[j]);
        }
        sc.close();
    }
}
