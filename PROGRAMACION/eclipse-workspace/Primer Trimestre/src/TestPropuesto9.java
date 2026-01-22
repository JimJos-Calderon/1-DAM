import java.util.Scanner;

public class TestPropuesto9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime lectura de Kilometros: ");
        double k = sc.nextDouble();
        System.out.println("Dime lectura de litros: ");
        double l = sc.nextDouble();
        System.out.println("Dime lectura de velocidad");
        double v = sc.nextDouble();
        System.out.println("Dime precio litro: ");
        double p = sc.nextDouble();

        // Propuesto9 Centralita = new Propuesto9(137, 8.23, 63.4, 1.673);
        Propuesto9 Centralita = new Propuesto9(k, l, v, p);
        System.out.println(Centralita.toString());
        System.out.println("El tiempo empleado en el viaje es: \n" + Centralita.dimeTiempo() + " horas");
        System.out.println("El consumo medio es: \n" + Centralita.consumoMedio() + " en litros a los cien KMs");
        System.out.println("El consumo del viaje es: \n" + Centralita.consumoEuros() + " en Euros cada 10 KM");

        // vamos a settear de nnuevo la centralita pidiendo los datos

        Scanner sc = new Scanner(System.in);
        System.out.println("Dime lectura de Kilometros: ");
        double k = sc.nextDouble();
        Centralita.setKms(k);

        System.out.println("Dime lectura de litros: ");
        double l = sc.nextDouble();
        Centralita.setLitros(l);

        System.out.println("Dime lectura de velocidad");
        double v = sc.nextDouble();
        Centralita.setVmed(v);

        System.out.println("Dime precio litro: ");
        double p = sc.nextDouble();
        Centralita.setPgas(p);

        System.out.println("En aquellos tiempos hicieron una segunda lectura ");
        System.out.println(Centralita.toString());
        System.out.println("El tiempo empleado en el viaje es: \n" + Centralita.dimeTiempo() + " horas");
        System.out.println("El consumo medio es: \n" + Centralita.consumoMedio() + " en litros a los cien KMs");
        System.out.println("El consumo del viaje es: \n" + Centralita.consumoEuros() + " en Euros cada 10 KM");

    }

}// fin class
