package Boletines;

import java.util.Scanner;

public class ejercicio4 {
public static void main(String[] args) {
    Scanner sc=new Scanner (System.in);
    int n=0;
    int contador=0;

    do {
        System.out.println("Introduce un numero positivo (el negativo cierra el bucle): ");
        n=sc.nextInt();
        if (n>0) 
        contador++;

        //     System.out.println("continua");
        // 
        

    } while (n>=0);
    System.out.println("FIN");
    System.out.println("las veces que has introducido un numero es: "+ contador);
    
}
}
