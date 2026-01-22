package tres;

import java.util.Scanner;

public class ejemplo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("En que posicion llegaste: ");
        int posicion = sc.nextInt();
        switch (posicion) {
            case 1:
                System.out.println("ORO");
                break;
            case 2:
                System.out.println("PLATA");
                break;
            case 3:
                System.out.println("BRONCE");
                break;
            case 4, 5, 6, 7, 8:
                System.out.println("DIPLOMA");
                break;
            default:
                System.out.println("SIN PREMIO");
        }
        sc.close();
    }
}// fin class
