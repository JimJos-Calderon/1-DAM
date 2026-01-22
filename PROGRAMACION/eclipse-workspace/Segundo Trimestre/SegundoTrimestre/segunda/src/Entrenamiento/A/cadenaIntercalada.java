package Entrenamiento.A;

import java.util.Scanner;

public class cadenaIntercalada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Primer mensaje: ");
        String primera = sc.nextLine();
        System.out.println("Segundo mensaje: ");
        String segunda = sc.nextLine();

        StringBuilder intercalada = new StringBuilder();

        int maxLength = Math.max(primera.length(), segunda.length());

        for (int i = 0; i < maxLength; i++) {
            if (i < primera.length()) {
                intercalada.append(primera.charAt(i));
            }
            if (i < segunda.length()) {
                intercalada.append(segunda.charAt(i));
            }
        }

        System.out.println("Cadena intercalda: \n" + intercalada.toString());

    }

}
