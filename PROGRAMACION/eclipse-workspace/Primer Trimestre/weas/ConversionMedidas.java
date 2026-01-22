import java.util.Scanner;

public class ConversionMedidas {

    public static double metroAPie(double metros) {
        return metros * 3.28084;
    }

    public static double yardaAMetro(double yardas) {
        return yardas * 0.9144;
    }

    public static double pieAYarda(double pies) {
        return pies * 0.33333;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad en metros para convertir a pies: ");
        double metros = sc.nextDouble();
        System.out.println(metros + " metros son " + metroAPie(metros) + " pies.");

        System.out.print("Ingrese la cantidad en yardas para convertir a metros: ");
        double yardas = sc.nextDouble();
        System.out.println(yardas + " yardas son " + yardaAMetro(yardas) + " metros.");

        System.out.print("Ingrese la cantidad en pies para convertir a yardas: ");
        double pies = sc.nextDouble();
        System.out.println(pies + " pies son " + pieAYarda(pies) + " yardas.");

        sc.close();
    }
}