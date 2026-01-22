package cadenas;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Ejercicio 39
// Crea una función con la siguiente cabecera:
// public String convierteEnPalabras(int n)
// Esta función convierte los dígitos del número n en las correspondientes palabras y lo devuelve todo en una cadena de caracteres. Por ejemplo, el 470213
// convertido a palabras sería:
// cuatro, siete, cero, dos, uno, tres
// Utiliza esta función en un programa para comprobar que funciona bien. Desde
// la función no se debe mostrar nada por pantalla, solo se debe usar print desde
// el programa principal. Fíjate que hay una coma detrás de cada palabra salvo al
// final.

public class NumerosAPalabras {

    static Map<Character, String> equivale = new HashMap<>();

    public static void completaEquivalencias() {
        equivale.put('0', "cero");
        equivale.put('1', "uno");
        equivale.put('2', "dos");
        equivale.put('3', "tres");
        equivale.put('4', "cuatro");
        equivale.put('5', "cinco");
        equivale.put('6', "seis");
        equivale.put('7', "siete");
        equivale.put('8', "ocho");
        equivale.put('9', "nueve");
    }
    public static String convierteEnPalabras(int n) {
        completaEquivalencias();
        String converso = "";
        String numero=String.valueOf(n);
        for (int i=0;i<numero.length();i++) {
        //    morse+= equivale.get(Integer.parseInt(new StringBuilder(numero.charAt(i)).toString()));
        converso+=" "+equivale.get(numero.charAt(i));
        }

        return converso;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("dame un telefono para palabrear");
        int numero= Integer.parseInt(sc.nextLine());
        System.out.println("convertido a PALABROS --> "+convierteEnPalabras(numero));

    }



}
