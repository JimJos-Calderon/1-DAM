import java.util.Scanner;

public class TestPropuesto2 {
    public static void main(String[] args) {
        // necesito un numero
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un entero");
        int numerete = sc.nextInt();

        Propuesto2 p2 = new Propuesto2(numerete);
        System.out.println(p2.toString());

        System.out.println("El doble es: " + p2.doble());
        System.out.println("El triple es: " + p2.triple());
        System.out.println("El cuadruple es: " + p2.cuadruple());

        System.out.println("Dame otro numero: ");
        int ondeflai=sc.nextInt();
        p2.aniade(ondeflai);
        System.out.println("Añadido a numero da: "+ p2.getNumero());
        p2.resta(ondeflai);
        System.out.println("Restado al numero da: "+p2.getNumero());
        sc.close();
    }// fin main

}// fin class
