package Arrays;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Resuelto2Burbuja {
    public static void burbuja(int array[]) {
        int aux;
        for (int i = array.length; i > 0; i--) {
            for (int j = 0; j < i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    aux = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = aux;
                }
            }
        }
    }
    public static void burbujaDesc(int array[]) {
        int aux;
        for (int i = array.length; i > 0; i--) {
            for (int j = 0; j < i - 1; j++) {
                if (array[j] < array[j + 1]) {
                    aux = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = aux;
                }
            }
        }
    }

    final static int POS = 50;// numero de posiciones del Array
    final static int LIMITE = 100;// numeros enrre 1 ..... Limite

    public static void main(String[] args) {
        int array[] = new int[POS];
        // inicializarlo
        for (int i = 0; i < POS; i++) {
            Random r = new Random();
            array[i] = r.nextInt(LIMITE);
        }
        // verlo desordenado
        // System.out.println(Arrays.toString(array));
        // ordenamos
        burbuja(array);
        System.out.println(Arrays.toString(array));
        // Arrays.sort(array)
        Scanner sc = new Scanner(System.in);
        System.out.println("Por favor introduce in numero entre 0 y 9: ");
        int numero = sc.nextInt();

        int k=0;
        boolean sigue=true;
        while (sigue && k<POS) {
            if(array[k]==numero){
                System.out.println("Encontrado");
                sigue=false;
            }
            k++;
        }//fin while
        Arrays.binarySearch(array, numero);
        sc.close();
    }
}
