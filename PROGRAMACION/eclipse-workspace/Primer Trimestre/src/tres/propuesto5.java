package tres;
// //Se deesea conocer el lucky number (numero de la suerte) de cualquier persona.

// El numero de la suerte se consigue reduciendo la fecha de nacimiento a un numero de un solo digito
// Por ejemplo, la fecha de nacimiento de Emma es la siguiente:
// 16-08-197 -> 16+8+1973=
// 1997 -> 1+9+9+7=26 -> 2+6=8. El numero de la suerte de Emma será el 8

import java.util.Scanner;

public class propuesto5 {
    public static int sumaDigitos(int n) {
        int suma = 0;
        do {
            suma += n % 10;
            System.out.println("digito " + (n % 10));
            System.out.println("resto a manipular: "+(n/10));
            n = n / 10;
        } while (n > 0);
        return suma;

    }

    public static void main(String[] args) {
        int dia = 0, mes = 0, anho = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame dia: ");
        dia = sc.nextInt();
        System.out.println("Dame mes: ");
        mes = sc.nextInt();
        System.out.println("Dame anho: ");
        anho = sc.nextInt();

        int fecha = dia + mes + anho;

     
        System.out.println("Tu lucky number es: " + fecha);
        int res=sumaDigitos(fecha);
        System.out.println(res);
        if(res>9){
            res=sumaDigitos(res);
        }
        System.out.println("Tu lucky number es: " + res);        
        sc.close();
    }

}
