package tres;
// Realiza una clase minumero con un metodo esVampiro que diga si un numero es

// vampiro o no. Un numero es vampiro si es obtenido a partir del producto
// de dos numeros que se obtienen a partir de los digitos del mismo 
// (los dos colmillos).
// Por ejemplo  2187=27x81 o 1260=21x60

import java.util.Scanner;

public class PropuestoVampiro {
    public static boolean esVampiro(int n) {
        boolean vamp = false;
        int d = n % 10;
        // System.out.println(d);
        int c = (n / 10) % 10;
        // System.out.println(c);
        int b = ((n / 10) / 10) % 10;
        // System.out.println(b);
        int a = ((n / 10) / 10) / 10;
        // System.out.println(a);

        if ((a * 10 + b) * (c * 10 + d) == n)
            ;
        vamp = true;

        if ((a * 10 + b) * (d * 10 + c) == n)
            ;
        vamp = true;

        if (((b * 10 + a) * (c * 10 + d)) == n)
            ;
        vamp = true;

        if ((b * 10 + a) * (d * 10 + c) == n)
            ;
        vamp = true;

        if ((a * 10 + c) * (b * 10 + d) == n)
            ;
        vamp = true;

        if ((a * 10 + c) * (d * 10 + b) == n)
            ;
        vamp = true;

        if ((c * 10 + a) * (b * 10 + d) == n)
            ;
        vamp = true;

        if ((c * 10 + a) * (d * 10 + b) == n)
            ;
        vamp = true;

        if ((a * 10 + d) * (b * 10 + c) == n)
            ;
        vamp = true;
        if ((a * 10 + d) * (c * 10 + b) == n)
            ;
        vamp = true;

        if ((d * 10 + a) * (b * 10 + c) == n)
            ;
        vamp = true;

        if ((d * 10 + a) * (c * 10 + b) == n)
            ;
        vamp = true;

        return vamp;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introdice un entero positivo");
        int n = sc.nextInt();

        System.out.println("el numero: " + n + " es Vampiro? " + esVampiro(n));

        // combinaciones posibles
        // ab cd
        // ab dc
        // ba cd
        // ba dc
        //
        //
        // ac bd
        // ac db
        // ca bd
        // ca db
        //
        //
        // ad bc
        // ad cb
        // da bc
        // da cb

    }

}
