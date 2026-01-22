
import java.util.Scanner;

public class recursividadExamen {
    // Programar un algoritmo recursivo que permita sumar los dígitos de un
    // número. Ejemplo: Entrada: 1234 Salida 10
    public static int recurArm(int numero) {
        if (numero < 10) {
            System.out.println("if " + numero);
            return numero;
        } else
            System.out.println("else " + numero);
        return (numero % 10) + recurArm(numero / 10);
    }

    public static void main(String[] args) {
        int numero;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero: ");
        numero = sc.nextInt();
        // int milena= (((numero/10)/10)/10)%10;
        // int centena= ((numero/10)/10)%10;
        // int decena= (numero/10)%10;
        // int unidad= numero%10;

        // System.out.println(milena);
        // System.out.println(centena);
        // System.out.println(decena);
        // System.out.println(unidad);
        System.out.println("el numero es:" + numero);
        System.out.println("sumado es:" + recurArm(numero));

    }
}
