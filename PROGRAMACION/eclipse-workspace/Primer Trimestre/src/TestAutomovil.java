import java.util.Scanner;

public class TestAutomovil {
public static void main(String[] args) {
    Automovil camaro=new Automovil("Chevrolet", "Camaro", 4000, Automovil.tipoCombustible.GASOLINA, Automovil.tipoAutomovil.CIUDAD, 3, 4, 100, Automovil.color.ROJO, 200);
System.out.println(camaro.toString());

camaro.acelerar(500);
camaro.acelerar(20);
System.out.println(camaro.toString());

camaro.desacelerar(1000);
camaro.desacelerar(50);
System.out.println(camaro.toString());

camaro.frenar();
System.out.println(camaro.toString());

camaro.setVelocidadActual(120);

Scanner sc=new Scanner (System.in);
System.out.println("Dime kilometros del trayecto: ");
double kilometros=sc.nextDouble();

System.out.println(" a la velocidad actual tardaras "+camaro.calcularTiempo(kilometros));
sc.close();

}//fin main
}
