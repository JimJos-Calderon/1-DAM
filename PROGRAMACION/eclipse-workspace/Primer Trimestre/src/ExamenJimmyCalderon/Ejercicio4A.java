package ExamenJimmyCalderon;

import java.util.Scanner;

public class Ejercicio4A {
    //no recuerdo como se hacia el resto 😥
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] temperatura= new int[7];
        int contadorcal=0;
        int contadorfri=0;
        int min=0;
        int max=0;
        int ampl=0;

        for(int i=0;i<temperatura.length;i++){
            System.out.println("Introduce la temperatura: ");
            temperatura[i]=sc.nextInt();
            if (temperatura[i]>=30) {
                contadorcal++;
            } else if (temperatura[i]<=5) {
                contadorfri++;
            }
        }

        System.out.println("dias calurosos: "+contadorcal);
        System.out.println("dias frios: "+contadorfri);
    }
    
}
