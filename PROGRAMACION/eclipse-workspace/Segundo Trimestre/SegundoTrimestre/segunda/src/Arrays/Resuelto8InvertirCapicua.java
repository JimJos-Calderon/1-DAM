package Arrays;
import java.util.Scanner;

// 8. Realiza un método esCapicua que tome como parámetro un entero
// y devuelva true si el número es capicua y false en caso contrario. Utiliza wrappers y objetos String.

public class Resuelto8InvertirCapicua {

    public static int invertirNumero(int numero) {
        int invertido = 0;
        while (numero > 0) {
            int ultimoDigito = numero % 10;
            invertido = (invertido * 10) + ultimoDigito;
            numero = numero / 10;
            System.out.println(invertido);

        }
        return invertido;

    }

    public static String invierteCadena(String cadena){

        // for (int k = 0; k < cadena.length(); k++) {
        //     System.out.print(" " + cadena.charAt(k) + " ");

        // }
        // System.out.println();
        String invertida = "";

        for (int j = cadena.length() - 1; j >= 0; j--) {
            invertida = invertida + cadena.charAt(j);
        }

        return invertida;


    }

    public static void main(String[] args) {

        Scanner conner = new Scanner(System.in);

        System.out.println("Dame un enterín: ");
        int numero = conner.nextInt();

        // System.out.println("Al derecho es: " + numero);

        // int reves = invertirNumero(numero);

        // System.out.println("Al reves es: " + reves);

        String cadena = String.valueOf(numero);// convertido a cadena
        // System.out.println(cadena);



        // System.out.println("la cadena invertida es: " + invertida);
        String invertida = invierteCadena(cadena);

        int regreso = Integer.parseInt(invertida);

        if (numero == regreso) {

            System.out.println("Es capicua");

        } else
            System.out.println("pues no lo es");
            
        conner.close();

    }

}