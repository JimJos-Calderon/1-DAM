package tres;

import java.util.Scanner;

public class propuesto1ter {
public static void main(String[] args) {
    int a = 0, b = 0, c = 0,mayor,menor;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame a: ");
        a = sc.nextInt();
        System.out.println("Dame b: ");
        b = sc.nextInt();
        System.out.println("Dame c: ");
        c = sc.nextInt();

        //Encontrar el menor
    menor=a;
    if (b<menor){
        menor = b;
    }
    if (c<menor){
        menor=c;
    }

    mayor=a;
    if(b>mayor){
        mayor=b;
    }
    if (b>mayor){
        mayor=c;
    }

    //mostrar resultados
    System.out.println("El valor menor es: "+menor);
    System.out.println("El valor mayor es: "+mayor);
sc.close();

}//main
}//fin
