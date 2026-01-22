import java.util.Arrays;
import java.util.Scanner;

public class correccionEjercicio4A {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] temp = { 23, 25, 32, 12, 7, 2, 1 }; // new int[7];

        // pedir datos
        // for(int i = 0;i<7;i++){
        // System.out.println("Dame dia " + (i + 1) + " :");
        // temp[i] = sc.nextInt();
        // }
        System.out.println(Arrays.toString(temp));

        double promedio = 0d;
        for (int i = 0; i < 7; i++) {
            promedio += temp[i];
        }
        promedio = promedio / temp.length;
        System.out.println("Promedio semanal: " + promedio);

        int max = temp[0];
        int posmax = 0;
        int min = temp[0];
        int posmin = 0;

        for (int i = 0; i < 7; i++) {
            if (temp[i] > max) {
                max = temp[i];
                posmax = i;
            }
            if (temp[i] < min) {
                min = temp[i];
                posmin = i;
            }
        }

        System.out.println("La temperatura max es: " + max + " el dia " + (posmax + 1));

        System.out.println("La temperatura min es: " + min + " el dia " + (posmin + 1));

        int cal = 0;
        int fred = 0;
        for (int i = 0; i < 7; i++) {
            if (temp[i] < 5)
                fred++;
            if (temp[i] > 30)
                cal++;
        }

        System.out.println("Dias de calor: " + cal);
        System.out.println("Dias de frio: " + fred);

        System.out.println("Amplitud termica: "+(max-min));
        sc.close();
    }
}
