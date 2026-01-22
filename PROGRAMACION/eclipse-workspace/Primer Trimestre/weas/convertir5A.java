import java.util.Scanner;

public class Convertir5A {

    public static double metroAYarda(double metros) {
        return metros * 1.093613298337708;
    }

    public static double pieAMetro(double pies) {
        return pies * 0.3048;
    }

    public static double pulgadaAPie(double pulgadas) {
        return pulgadas * 0.083333;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Conversion de metros a yardas
        System.out.print("Ingrese la cantidad en metros para convertir a yardas: ");
        double metros = scanner.nextDouble();
        System.out.println(metros + " metros son " + metroAYarda(metros) + " yardas.");

        // Conversion de pies a metros
        System.out.print("Ingrese la cantidad en pies para convertir a metros: ");
        double pies = scanner.nextDouble();
        System.out.println(pies + " pies son " + pieAMetro(pies) + " metros.");

        // Conversion de pulgadas a pies
        System.out.print("Ingrese la cantidad en pulgadas para convertir a pies: ");
        double pulgadas = scanner.nextDouble();
        System.out.println(pulgadas + " pulgadas son " + pulgadaAPie(pulgadas) + " pies.");

        scanner.close();
    }
}
