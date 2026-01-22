import java.util.Scanner;

public class Viaje {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar el número de alumnos
        System.out.print("Ingrese el número de alumnos: ");
        int numAlumnos = scanner.nextInt();

        double costoTotal;
        double costoPorAlumno;

        // Determinar costos según el número de alumnos
        if (numAlumnos >= 100) {
            costoPorAlumno = 65;
            costoTotal = numAlumnos * costoPorAlumno;
        } else if (numAlumnos >= 50) {
            costoPorAlumno = 70;
            costoTotal = numAlumnos * costoPorAlumno;
        } else if (numAlumnos >= 30) {
            costoPorAlumno = 95;
            costoTotal = numAlumnos * costoPorAlumno;
        } else {
            costoTotal = 4000;
            costoPorAlumno = costoTotal / numAlumnos;
        }

        // Mostrar resultados
        System.out.println("Costo total a pagar a la compañía de autobuses: " + costoTotal + " euros");
        System.out.println("Costo por alumno: " + costoPorAlumno + " euros");

        scanner.close();
    }
}