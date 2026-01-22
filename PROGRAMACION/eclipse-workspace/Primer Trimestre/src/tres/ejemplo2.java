package tres;

import java.util.Scanner;

public class ejemplo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mates = 0, lengua = 0;
        System.out.println("Dime tu nota de mates: ");
        mates = sc.nextInt();
        System.out.println("Dime tu nota de lengua: ");
        lengua = sc.nextInt();

        if (mates >= 5) {
            if (lengua >= 5) {
                System.out.println("HAS APROBADO MATES Y HAS APROBADO LENGUA");
            } else {
                System.out.println("HAS APROBADO MATES Y NO HAS APROBADO LENGUA");
            }
        } else {
            if (lengua >=5){
                System.out.println("NO HAS APROBADO MATES Y HAS APROBADO LENGUA");
            } else{
            System.out.println("NO HAS APROBADO MATES Y NO HAS APROBADO LENGUA");
            }
        }
        sc.close();
    }// fin main

}// Fin class
