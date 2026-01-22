package Arrays;
import java.util.Arrays;
import java.util.Random;

public class Resuelto3Cocktail {

    // Realiza un programa que cree un vector de 50 posiciones cargado con valores
    // aleatorios. Los valores aleatorios deberan de estar entre 1 y 100. UNa vez
    // cargado el vector debera de ordenarlo mediante el metodo del cocktail sort y
    // mostrarlo por pantalla

    // utilizar un metodo de ordenamiento llamado COCKTAIL SORT
    //se podria llamar BURBUJA BIDIRECCIONAL

    public static void ordenacocktail(int array[]) {
        int i = 0, j = array.length - 1;
        while (i < j) {
            for (int k = i; k < j; k++) { // dirección ->
                if (array[k] > array[k + 1]) {
                    int temp = array[k];
                    array[k] = array[k + 1];
                    array[k + 1] = temp;
                }
            }
            j--;
    
            for (int k = j; k > i; k--) { // dirección <-
                if (array[k] < array[k - 1]) {
                    int temp = array[k];
                    array[k] = array[k - 1];
                    array[k - 1] = temp;
                }
            }
            i++;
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
        System.out.println(Arrays.toString(array));
        ordenacocktail(array);
        System.out.println(Arrays.toString(array));
        
    }

}
