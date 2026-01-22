import java.util.Scanner;
public class testPropuesto12 {
public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    System.out.println("Dime patatas para iniciar: ");
    double patatas=sc.nextDouble();
    System.out.println("Lo mismo de chocos: ");
    double chocos=sc.nextDouble();
    
    Propuesto12 isra= new Propuesto12(patatas, chocos);
    System.out.println(isra.toString());
    isra.muestraComensales();
    System.out.println(isra.toString());

    //falta add al almacen 
    System.out.println("Dime patatas para rellenar almacen: ");
    patatas=sc.nextDouble();
    System.out.println("Lo mismo de chocos para almacen: ");
    chocos=sc.nextDouble();
    isra.addPatatas(patatas);
    isra.addChocos(chocos);
   System.out.println(isra.toString());
    
}
}
