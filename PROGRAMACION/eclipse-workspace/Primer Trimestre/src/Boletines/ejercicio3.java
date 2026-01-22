package Boletines;

import java.util.Scanner;

public class ejercicio3 {
   // Leer numeros hasta que se introduzca un 0 .
   // Para cada uno indicar si es par o impar
   public static void main(String[] args) {
      int n = 0;
      int par = 0;
      int impar = 0;
      Scanner sc = new Scanner(System.in);
      do {
         System.out.println("Introduce un numero positivo (el 0 finaliza el bucle): ");
         n = sc.nextInt();
         if (n % 2 == 0) {
            System.out.println("es par");
            par++;
         } else {
            System.out.println("es impar");
            impar++;
         }
      } while (n != 0);
      System.out.println("Fin");
      System.out.println("Los pares que has introducido son: " + par);
      System.out.println("Los impares que has introducido son: " + impar);

   }

}