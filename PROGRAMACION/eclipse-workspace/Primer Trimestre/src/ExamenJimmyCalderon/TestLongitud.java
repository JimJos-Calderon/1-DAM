package ExamenJimmyCalderon;

import java.util.Scanner;

public class TestLongitud {
    public static void main(String[] args) {
        Longitud primera= new Longitud();
        primera.setPies(5);
        primera.setPulgadas(10);
        System.out.println("Los datos son: "+primera.toString());
        System.out.println("Convertido a centimetros es: "+primera.medidas(10, 5)+"cm");
        
        
        Longitud segunda=new Longitud(0, 0);
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce Pies: ");
        segunda.setPies(sc.nextDouble());
        System.out.println("Introduce Pulgadas: ");
        segunda.setPulgadas(sc.nextDouble());

        System.out.println("Los datos son: "+segunda.toString());
        System.out.println("Convertido a centimetros es: "+segunda.medidas(segunda.getPulgadas(), segunda.getPies()));

    }
    
}
