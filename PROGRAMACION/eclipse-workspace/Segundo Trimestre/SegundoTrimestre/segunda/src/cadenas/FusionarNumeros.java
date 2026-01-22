package cadenas;

import java.util.Scanner;

public class FusionarNumeros {

    public static int fusion(int num_1, int num_2) {
        StringBuilder builder = new StringBuilder(String.valueOf(num_1));
        String fusion = builder.append(num_2).toString();

        return Integer.parseInt(fusion);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce entero 1: ");
        int num_1 = Integer.parseInt(sc.nextLine());
        System.out.println("Introduce entero 2: ");
        int num_2 = Integer.parseInt(sc.nextLine());

        System.out.println("La fusion de ambos numeros es: " + fusion(num_1, num_2));

        sc.close();
    }// main
}
