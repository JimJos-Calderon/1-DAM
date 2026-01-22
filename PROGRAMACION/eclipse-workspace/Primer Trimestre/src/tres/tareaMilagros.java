package tres;

import java.util.Scanner;

public class tareaMilagros {
     public static int filtraNumero() {

        int n = 0;

        Scanner sc = new Scanner(System.in);

        do {

            System.out.println("Introduce un numero decimal: ");
            System.out.println("Por encima de 0 y por debajo de 256");
            n = sc.nextInt();

        } while (n >= 256 || n <= 0);

        return n;

    }

    public static void resultado() {
        System.out.println("convertido a binario es: " + decimalABinario(filtraNumero()));

    }

    public static String decimalABinario(int decimal){
        String binario= "";
        while (decimal> 0){
            binario= (decimal%2)+binario;
            decimal= decimal /2;
        }
        return binario;
    }
    // public static String decimalABinario (int n){
    //     String con= "";
    //     while (n>0){
    //         if (n%2==0){
    //             con = "0"+con;
    //         } else{
    //             con="1"+con;
    //         }
    //         n/=2;
    //     }
    //     return con;
    // }
    public static void main(String[] args) {
        resultado();
    }

}
