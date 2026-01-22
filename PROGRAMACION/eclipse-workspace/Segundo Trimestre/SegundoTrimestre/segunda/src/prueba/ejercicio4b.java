

import java.util.Scanner;

public class ejercicio4b {
    // Crea un programa que reciba una cadena de caracteres y la devuelva invertida
    // con efecto espejo
    // esto es, se concatena a la palabra original su inversa, compartiendo la
    // ultima letra, que hara de espejo
    // por lo que la palabra obtenida se lee igual hacia adelante que hacia atras.
    // Por ejemplo al introducrir
    // "Teclado" devolvera "tecladodalcet" y al introducir "goma" devolvera
    // "gomamog"
    public static String juntaPalabras(String palabra) {
        String palabrainvertida = "";
        String palabrainvertidajunta = "";
        for (int i = palabra.length() - 2; i >= 0; i--) {
            palabrainvertida += palabra.charAt(i);
            palabrainvertidajunta = palabra + palabrainvertida;
        }
        return palabrainvertidajunta;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la palabra: ");
        String palabra = sc.nextLine();
        System.out.println(juntaPalabras(palabra));

    }

}
