package Arrays;
import java.util.Scanner;

public class BuscarElemento {
    // Desarrolla un programa que, dado un numero entero,
    // busque dicho numero en un array
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (1 + Math.random() * 999);
        }
        // for (int i = 0; i < array.length; i++) {

        //     System.out.println(array[i]);
        // }
        System.out.println("Dame un entero entre 1 y 999: ");
        int busca = sc.nextInt();
        // if (array.length == busca) {
        //     System.out.println("Encontraste el numero");
        // } else
        //     System.out.println("No encontraste el numero");
        boolean cortar=false;
        int contador=0;
        while (contador<array.length&& !cortar) {
            if (busca==array[contador]) {
                cortar=true;
            }
            contador++;
        }
        if (cortar)
        System.out.println("Encontrado en la posicion "+(contador-1));
        else
        System.out.println(" No encontado");

        // System.out.println(Arrays.toString(array));
        sc.close();

    }// main
}// fin
