package Boletines;
import java.util.Scanner;

public class ejercicio7 {
// Pedir numeros hasta que se teclee un 0, mostrar la suma de todos los numeros introducidos

public static void main(String[] args) {
    Scanner sc=new Scanner (System.in);
    int n;
    int suma=0;
    int contador=0;

    do{ 
        
        System.out.println("Introduce un numero (Negativo para salir): ");
        n=sc.nextInt();
        if(n>=0){
            contador= contador+1;
            suma+=n;

        }
        
    }while (n>=0);
    System.out.println("La suma de los numeros es: "+suma);
    System.out.println("el contador de numeros es: "+ contador);
    System.out.println("la media es: "+suma/(double)contador);
}
}
