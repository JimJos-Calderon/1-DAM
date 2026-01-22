package Arrays;
import java.util.Arrays;
import java.util.Random;

public class Resuelto1 {

    public static void main(String[] args) {
        int filas = 5;
        int columnas = 8;
        int[][] matriz = new int[filas][columnas];
        Random random = new Random();
        // llenar el array con numeros aleatorios entre 0 y 99
        for (int i=0; i < filas; i++){
            for (int j=0; j < columnas; j++){
                matriz[i][j]=random.nextInt(10);
            }
        }
        // for(int i =0;i<filas;i++){
        //     for (int j=0;j<columnas;j++){
        //         System.out.printf("%2d", matriz[i][j]);
        //     }
        //     System.out.println();
        // }
        for (int k=0; k<filas;k++){

            System.out.println(Arrays.toString(matriz[k]));
        }
    }
}
