package Boletines;

import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int n;
        int suma=0;
        System.out.println("Introduce un numero: ");
        n=sc.nextInt();
        System.out.println("del 1 al "+n);
        for(int i=0;i<n;i++){
            System.out.println(i+1);
            suma+=i+1;  
            System.out.println("la suma es "+suma);
        }
        
    }

    


}
