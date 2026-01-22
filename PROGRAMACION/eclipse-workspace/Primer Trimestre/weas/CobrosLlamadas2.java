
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

public class CobrosLlamadas2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double tiempoLlamada = 0;
        double pagos = 0;
        double dia = 0;
        double postDia = 0;

        System.out.println("Dame el tiempo de la llamada: ");
        tiempoLlamada = sc.nextDouble();

        if (tiempoLlamada <= 5) {

            pagos = tiempoLlamada * 1;

        } else if (tiempoLlamada <= 8) {

            pagos = ((tiempoLlamada - 5) * 0.8) + 5;

        } else if (tiempoLlamada <= 10) {

            pagos = ((tiempoLlamada - 8) * 0.7) + 5 + (3 * 0.8);

        } else {

            pagos = ((tiempoLlamada - 10) * 0.5) + (2 * 0.7) + 5 + (3 * 0.8);

        }

        System.out.println("Domingo = 1 / Otro día = 2");

        dia = sc.nextDouble();

        if (dia == 1) {

            postDia = pagos * 1.03;

        }

        if (dia == 2) {

            System.out.println("Si es por la mañana introduce 1 / Si es por la tarde introduce 2");
            dia = sc.nextDouble();

            if (dia == 1) {

                postDia = pagos * 1.15;

            } else
                postDia = pagos * 1.10;

        }

        System.out.println("Cantidad a pagar prorrateada: " + postDia);

    }
}
