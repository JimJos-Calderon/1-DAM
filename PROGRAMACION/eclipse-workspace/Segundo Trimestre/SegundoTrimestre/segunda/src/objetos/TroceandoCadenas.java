package objetos;

import java.util.Arrays;
import java.util.Scanner;

public class TroceandoCadenas {
    // Ejercicio Separar una cadena de texto en palabras individuales;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una cadena para ordenar sus palabras: ");
        String pedir = sc.nextLine();

        //troceamos en funcion del caracter 
        String[] palabras= pedir.split(" ");
        System.out.println(Arrays.toString(palabras));

        for(String p: palabras)
        System.out.println(p.toUpperCase());
sc.close();

    }

}
