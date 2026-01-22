package objetos;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayCaracteresOrdena {
    // Crea un array de caracteres y luego ordenarlo alfabeticamente.
    // para conocer como trabajar con arrays consultar el apartado 1.5
    // de este libro
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una cadena para ordenar sus caracteres: ");
        String pedir = sc.nextLine();
        // convertimos la STRING en un array de caracteres
        char[] partes = pedir.toCharArray();
        System.out.println(Arrays.toString(partes));

        // perrillo
        Arrays.sort(partes);

        // ver
        System.out.println(Arrays.toString(partes));

        // reconstruye la cadena desde sus partes
        String reconstruida = Arrays.toString(partes);
        System.out.println("reconstruida  " + reconstruida);

        // no me gusta
        String niquelada = String.valueOf(partes);
        System.out.println("Ahora si esta niquelada: " + niquelada);

        // aun se puede mejorar
        String sinBlancos = niquelada.trim();
        System.out.println("Limpita: " + sinBlancos);
sc.close();
        

    }

}
