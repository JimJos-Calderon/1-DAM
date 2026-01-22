import java.util.Scanner;

public class costoviaje {
    public static void main(String[] args) {
        int alumnos = 0;
        int precio = 0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantos alumnos son: ");
        alumnos = sc.nextInt();

        if (alumnos >= 100) {
            precio = alumnos * 65;
        } else if (alumnos >= 50) {
            precio = alumnos * 70;
        } else if (alumnos >= 30) {
            precio = alumnos * 95;
        } else
            precio = 4000;
        System.out.println("El costo de viaje es: " + precio);

    }

}
