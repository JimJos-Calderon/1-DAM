package objetos;

import java.util.Scanner;

public class InvertirPalabras {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una cadena para obtener sus palabras: ");
        String pedir = sc.nextLine();

        String[] palabras = pedir.split(" ");

        // for (String pal : palabras) {
        //     System.out.println(pal);
        // }
        String invertido="";
        for (int k = palabras.length-1; k >=0 ; k--) {
            System.out.println(palabras[k]);
            invertido+=palabras[k]+" ";
        }

        System.out.println(invertido);









        sc.close();
    }

}
