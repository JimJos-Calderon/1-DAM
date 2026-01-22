import java.util.Scanner;
// La política de cobro de una compañía telefónica es:
// Cuando se realiza una llamada, el cobro es por el tiempo que esta
// dura, de tal forma que los primeros cinco minutos cuestan 1 euro,
// los siguientes tres, 80 céntimos, los siguientes dos minutos a 70
// céntimos y a partir del décimo minuto, 50 céntimos. (CADA MINUTO)
// Además, se carga un impuesto de 3% cuando es domingo, y si es otro
// día, en turno de mañana 15% y en turno de tarde 10%.
// Realiza un programa para determinar cuánto debe pagar por cada
// concepto una persona que realiza una llamada.

public class PoliticaCobro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Duración de la llamada (minutos): ");
        int minutos = scanner.nextInt();

        System.out.print("Día (1 para domingo, 0 para otro día): ");
        int esDomingo = scanner.nextInt();

        int turno = 0;
        if (esDomingo == 0) {
            System.out.print("Turno (1 para mañana, 2 para tarde): ");
            turno = scanner.nextInt();
        }

        // Calcular el costo de la llamada
        double costo = 0;
        if (minutos > 0) {
            if (minutos <= 5) {
                costo = minutos * 1.0;
            } else if (minutos <= 8) {
                costo = 5 * 1.0 + (minutos - 5) * 0.8;
            } else if (minutos <= 10) {
                costo = 5 * 1.0 + 3 * 0.8 + (minutos - 8) * 0.7;
            } else {
                costo = 5 * 1.0 + 3 * 0.8 + 2 * 0.7 + (minutos - 10) * 0.5;
            }
        }

        // Calcular impuestos
        double impuesto = 0;
        if (esDomingo == 1) {
            impuesto = costo * 0.03;
        } else if (turno == 1) {
            impuesto = costo * 0.15;
        } else if (turno == 2) {
            impuesto = costo * 0.10;
        }

        // Mostrar resultados
        System.out.println("Costo de la llamada: " + costo + " euros");
        System.out.println("Impuesto: " + impuesto + " euros");
        System.out.println("Total a pagar: " + (costo + impuesto) + " euros");

        scanner.close();
    }
}