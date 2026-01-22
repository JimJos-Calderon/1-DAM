package listas;

import java.util.ArrayList;
import java.util.Scanner;

public class TestAlumnoList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Alumno> clase = new ArrayList<Alumno>();
        System.out.println("Cuantos alumnos van a ser ?");
        int numero = Integer.parseInt(sc.nextLine());
        String nombre;
        double nota;

        for (int i = 0; i < numero; i++) {
            Alumno jicho = new Alumno();
            System.out.println("Alumno " + i);
            System.out.println("Nombre: ");
            nombre = sc.nextLine();
            jicho.setNombre(nombre);
            System.out.println("Nota media: ");
            nota = Double.parseDouble(sc.nextLine());
            jicho.setNotaMedia(nota);

            clase.add(jicho);
        }
        // Muestra los datos de los alumnos /////////////////////////////////
        System.out.println("Los datos introducidos son los siguientes:");
        double suma = 0;
        for (int i = 0; i < clase.size(); i++) {
            Alumno jicha= clase.get(i);
            System.out.println("Alumno " + i);
            System.out.println(jicha.toString());
            System.out.println("----------------------------");
            suma +=jicha.getNotaMedia();
        } // for i

        System.out.println("La media global de la clase es " + suma / clase.size());
    }

}
