package ExamenSegundoTrimestreJimmyCalderon;

import java.util.Random;
/* 
 * Ejercicio 3A 2p
Crea un programa que genere un número entero aleatorio de 1 a 999
(inclusive) y utilice un mapeado para convertir cada dígito del
número generado en su equivalente en palabras.
Además devuelve una cadena con los equivalentes en palabras de los
dígitos del número generado, mostrando el número generado y su
representación en palabras.
Ejemplo
Número generado: 213
En palabras: dos uno tres

 */

public class Ejercicio3A {
    public static void pasaPalabras(int numero) {
        String numCad = String.valueOf(numero);
        for (int i = 0; i < numCad.length(); i++) {
            char numsolo = numCad.charAt(i);
            if (numsolo == '0')
                System.out.print(" cero ");
            else if (numsolo == '1')
                System.out.print(" uno ");
            else if (numsolo == '2')
                System.out.print(" dos ");
            else if (numsolo == '3')
                System.out.print(" tres ");
            else if (numsolo == '4')
                System.out.print(" cuatro ");
            else if (numsolo == '5')
                System.out.print(" cinco ");
            else if (numsolo == '6')
                System.out.print(" seis ");
            else if (numsolo == '7')
                System.out.print(" siete ");
            else if (numsolo == '8')
                System.out.print(" ocho ");
            else if (numsolo == '9')
                System.out.print(" nueve ");
        }
    }

    public static void main(String[] args) {
        Random random = new Random();
        int numero = random.nextInt(999) + 1;

        System.out.println("numero: " + numero);

        pasaPalabras(numero);

    }
}
