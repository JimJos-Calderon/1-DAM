package tres;

import java.util.Scanner;

public class Armstrong5 {

    public static boolean esArmstrong5(int numero) {
        // trocear el numero
        int unidad = numero % 10;
        int decena = (numero / 10) % 10;
        int centena = ((numero / 10) / 10) % 10;
        int milena = (((numero / 10) / 10) / 10) % 10;
        int decemil = ((((numero / 10) / 10) / 10) / 10) % 10;

        System.out.println("decena de milena " + decemil);
        System.out.println("milena " + milena);
        System.out.println("centena " + centena);
        System.out.println("decena " + decena);
        System.out.println("unidad " + unidad);

        if (Math.pow(decemil, 5) + Math.pow(milena, 5) + Math.pow(centena, 5) + Math.pow(decena, 5)
                + Math.pow(unidad, 5) == numero)
            return true;// System.out.println("el numero "+numero+" es ARMSTRONG");
        else
            return false;// System.out.println("el numero "+numero+" NO es ARMSTRONG");
    }// METODO

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        do {
            // deberiamos filtrar la entrada
            System.out.println("Introduce un entero de cinco cifras: ");
            numero = sc.nextInt();
        } while (numero < 10000 || numero > 99999);
        System.out.println("es Armstrong????? -->" + esArmstrong5(numero));
        sc.close();

    }// MAIN
}
