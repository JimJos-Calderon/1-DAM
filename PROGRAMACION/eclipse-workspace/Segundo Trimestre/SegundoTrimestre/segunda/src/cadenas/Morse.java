package cadenas;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Morse {
    // Ejercicio 37
    // Crea una función con la siguiente cabecera:
    // public String convierteEnMorse(int n)
    // Esta función convierte el número n al sistema Morse y lo devuelve en una
    // cadena de caracteres. Por ejemplo, el 213 es el . . _ _ _ . _ _ _ _ . . . _ _
    // en
    // Morse. Utiliza esta función en un programa para comprobar que funciona bien.
    // Desde la función no se debe mostrar nada por pantalla, solo se debe usar
    // print
    // desde el programa principal.
    // 1 . _ _ _ _ 6 _ . . . .
    // 2 . . _ _ _ 7 _ _ . . .
    // 3 . . . _ _ 8 _ _ _ . .
    // 4 . . . . _ 9 _ _ _ _ .
    // 5 . . . . . 0 _ _ _ _ _

    static Map<Character, String> equivale = new HashMap<>();

    public static void completaEquivalencias() {
        equivale.put('0', "-----");
        equivale.put('1', ".---");
        equivale.put('2', "..---");
        equivale.put('3', "...--");
        equivale.put('4', "....-");
        equivale.put('5', ".....");
        equivale.put('6', "-....");
        equivale.put('7', "--...");
        equivale.put('8', "---..");
        equivale.put('9', "----.");
    }

    public static String convierteEnMorse(int n) {
        completaEquivalencias();
        String morse = "";
        String numero=String.valueOf(n);
        for (int i=0;i<numero.length();i++) {
        //    morse+= equivale.get(Integer.parseInt(new StringBuilder(numero.charAt(i)).toString()));
        morse+=" "+equivale.get(numero.charAt(i));
        }

        return morse;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("dame un entero para morsear");
        int numero= Integer.parseInt(sc.nextLine());
        System.out.println("convertido a MORSE --> "+convierteEnMorse(numero));

    }

}
