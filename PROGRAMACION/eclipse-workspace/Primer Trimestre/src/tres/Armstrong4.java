package tres;

import java.util.Scanner;

public class Armstrong4 {
    public static boolean esArmstrong4(int numero) {
        // trocear el numero
        int unidad = numero % 10;
        int decena = (numero / 10) % 10;
        int centena = ((numero/10)/10)%10;
        int milena = ((numero/10)/10)/10;
     
        System.out.println("milena " + milena);
        System.out.println("centena " + centena);
        System.out.println("decena " + decena);
        System.out.println("unidad " + unidad);

        if (Math.pow(milena, 4) + Math.pow(centena, 4) + Math.pow(decena, 4) + Math.pow(unidad, 4) == numero)
            return true;// System.out.println("el numero "+numero+" es ARMSTRONG");
        else
            return false;// System.out.println("el numero "+numero+" NO es ARMSTRONG");
    }// METODO

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        do {
        // deberiamos filtrar la entrada
        System.out.println("Introduce un entero de cuatro cifras: ");
        numero = sc.nextInt();
        } while (numero < 1000 || numero > 9999);
        System.out.println("es Armstrong????? -->"+esArmstrong4(numero) );
        sc.close();

    }// MAIN

}// FIN
