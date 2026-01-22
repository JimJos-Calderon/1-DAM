package tres;

import java.util.Scanner;

public class Testletra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una letra para guardar: ");
        char reco= sc.next().charAt(0);
        
        Letra ejemplo = new Letra(reco);
        System.out.println(ejemplo.toString());
        sc.close();


    }//main

}
