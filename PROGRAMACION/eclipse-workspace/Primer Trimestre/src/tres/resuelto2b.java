package tres;

import java.util.Scanner;

public class resuelto2b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantas filas quieres sacar ? ");
        int filas = sc.nextInt();

        for (int i = 0; i < filas; i++) {// tres filas
            for (int k = 0; k < (filas - 1) - i; k++) {// pone espacios cada vez menos
                System.out.print(" ");
            }

            for (int j = 0; j < 2 * i + 1; j++) {// pone * cada vez mas
                System.out.print("*");
            }
            System.out.println("");
         

    }sc.close();

}
}
