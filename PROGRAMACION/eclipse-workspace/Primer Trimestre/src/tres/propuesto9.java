package tres;

import java.util.Scanner;

// Realiza una clase minumero con un metodo esOmirp que diga si un numero es Omirp o no.
// Un numero es Omirp si es un numero primo y, ademas, al invertir sus digitos
//da otro numero primo. Por ejemplo 7951 y 1597

public class propuesto9 {

    public static boolean Omprim() {
        int n = 0; // numero que pido para comprobar
        int i = 2; // nuestro divisor
        boolean primo = true;// resultado final
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero entero: ");
        n = sc.nextInt();

        while (i < n && primo) {
            // System.out.println("comprobacion de: "+i);
            if (n % i == 0) {
                primo = false;
            }
            i++;
        } // fin de while
        System.out.println("El numero " + n + " es primo? " + primo);
        int unidad;
        int decena ;
        int centena ;
        int milena ;
        
        if (n < 10000 && n>1000) {
             unidad = n % 10;
             decena = (n / 10) % 10;
             centena = ((n / 10) / 10) % 10;
             milena = ((n / 10) / 10) / 10;
             System.out.println("El numero invertido es: " + unidad + decena + centena + milena);
        }
        if (n < 1000 && n>100) {
             unidad = n % 10;
             decena = (n / 10) % 10;
             centena = ((n / 10) / 10) % 10;
             System.out.println("El numero invertido es: " + unidad + decena + centena );
        }
        if (n < 100 && n>10) {
             unidad = n % 10;
             decena = (n / 10) % 10;
             System.out.println("El numero invertido es: " + unidad + decena );
        }
        if (n < 9) {
             unidad = n % 10;
             System.out.println("El numero invertido es: " + unidad );
        }

        

        return primo;
    }

    
    public static void main(String[] args) {
        Omprim();
        Omprim();

    }// main

}// fin
