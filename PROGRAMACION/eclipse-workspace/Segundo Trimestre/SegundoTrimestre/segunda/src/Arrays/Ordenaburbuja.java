package Arrays;
import java.util.Arrays;

public class Ordenaburbuja {
    public static void ordenarBurbuja(int[] ref) {

        for (int i = 1; i < ref.length; i++) {

            // System.out.println("Posicion i "+ i);
            for (int j = 0; j < ref.length - i; j++) {
                if (ref[j] > ref[j + 1]) {
                    int aux = ref[j];
                    ref[j] = ref[j + 1];
                    ref[j + 1] = aux;

                }
            }
        }

    }

    public static void main(String[] args) {
        int[] rayado = { 6, 5, 3, 1, 8, 7, 2, 4 };
        System.out.println("Antes");
        System.out.println(Arrays.toString(rayado));
        System.out.println("Despues");
        ordenarBurbuja(rayado);
        System.out.println(Arrays.toString(rayado));

    }

}
