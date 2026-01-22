package Boletines;
import java.util.Arrays;
import java.util.Scanner;

public class ejercicio23 {
    //23. Pedir 5 numeros e indicar si alguno es mÃºltiplo de 3

    public static void main(String[] args) {
        int mul=0;

        Scanner sc = new Scanner (System.in);
        int[] numeros = new int[5];

        //pedir
        for(int i=0; i<numeros.length; i++) {
            System.out.println("dame el numero " +i);
            numeros[i] = sc.nextInt();
            if(numeros[i]%3 == 0)
            mul++;    
        }

        System.out.println(Arrays.toString(numeros));
        System.out.println("numero de multiplos de tres es: " +mul);
    }
}