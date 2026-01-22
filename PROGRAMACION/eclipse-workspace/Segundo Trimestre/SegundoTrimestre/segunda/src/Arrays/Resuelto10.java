package Arrays;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Resuelto10 {
    // 10 genera un array como el resuelto 9 e inserta en la posicion apropiada un
    // numero pedido al usuario

    final static int POS = 20;// numero de posiciones del Array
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

        Arrays.sort(array);
        System.out.println(Arrays.toString(array));

        Scanner sc = new Scanner(System.in);
        System.out.println("Por favor introduce un numero entre 0 y 99: ");
        int numero = sc.nextInt();

        // tratamos de insertarlo
        int indice = 0;
        boolean sigue = true;
        while (sigue && indice < POS) {
            if (array[indice] >= numero) {
                System.out.println("Encontrado");
                sigue = false;
            }
            indice++;
        } // fin while
        System.out.println("Indice: " + (indice - 2));
        int[] nuevo = new int[POS + 1];
        // antes
        for (int i = 0; i <= indice - 2; i++)
            nuevo[i] = array[i];

        // insertamos en indice -1
        nuevo[indice - 1] = numero;
        // despues
        for (int i = indice; i < POS; i++)
            nuevo[i] = array[i-1];
        // ultima posicion
        nuevo[POS] = array[POS - 1];

        //hasta aqui 
        System.out.println(Arrays.toString(nuevo));
        sc.close();
    }

}
