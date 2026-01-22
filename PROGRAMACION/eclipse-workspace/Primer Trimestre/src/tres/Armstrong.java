package tres;

import java.util.Scanner;
// 4. Realiza un método que, dado un número de tres cifras, averigüe si es un número Armstrong. Un número es
// Armstrong cuando la suma de cada uno de los números que lo componen elevado al número de dígitos de dicho
// número da como resultado el propio número. Como esta definición es algo compleja, con la siguiente imagen se verá
// más claro qué es un número Armstrong:

//ejemplo 153 = 1 al cubo + 5 al cubo + 3 al cubo = 1 + 125 + 27 =153

public class Armstrong {
    public static boolean esArmstrong(int numero) {
        // trocear el numero
        int unidad = numero % 10;
        int decena = (numero / 10) % 10;
        int centena = (numero / 10) / 10;

        if (Math.pow(centena, 3) + Math.pow(decena, 3) + Math.pow(unidad, 3) == numero)
            return true;// System.out.println("el numero "+numero+" es ARMSTRONG");
        else
            return false;// System.out.println("el numero "+numero+" NO es ARMSTRONG");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        do {
            // deberiamos filtrar la entrada
            System.out.println("Introduce un entero de tres cifras: ");
            numero = sc.nextInt();
            sc.close();
        } while (numero < 100 || numero > 999);

        // // trocear el numero
        // int unidad = numero % 10;
        // int decena = (numero / 10) % 10;
        // int centena = (numero / 10) / 10;

        // System.out.println("La centena es: " + centena);
        // System.out.println("La decena es: " + decena);
        // System.out.println("La unidad es: " + unidad);

        // if (Math.pow(centena, 3) + Math.pow(decena, 3) + Math.pow(unidad, 3) == numero)
        //    return true; //System.out.println("el numero " + numero + " es ARMSTRONG");
        // else
        //     return false;//System.out.println("el numero " + numero + " NO es ARMSTRONG");
        System.out.println("es Armstrong???? --> "+esArmstrong(numero));
    }
}
