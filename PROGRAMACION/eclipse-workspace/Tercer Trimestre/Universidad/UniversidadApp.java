package Universidad;

import java.util.ArrayList;

public class UniversidadApp {
    public static void main(String[] args) {
        Persona persona = new Persona("Jimmy", "1");
        Persona estudiante = new Estudiante("Josue", "4", "DAM", "1");
        Persona profresor = new Profesor("Michael", "3", "DAM", "DAM");
        Persona profesortitular= new ProfesorTitular("Carlos", "2", "DAW", "DAW ", "BBDD");

        ArrayList<Persona> lista = new ArrayList<>();

        lista.add(persona);
        lista.add(estudiante);
        lista.add(profresor);
        lista.add(profesortitular);
        for (Persona personas : lista) {
            if (personas instanceof ProfesorTitular) {
                System.out.println(personas);
                
            }
            else 
                System.out.println("No es un objeto profesor titular");
            
        }


        System.out.println("------------------------------ OTRO---------------------------");
        Profesor profesor1= new ProfesorTitular("a", "b", "c", "d", "e");
        Profesor profesor2= (Profesor) profesor1;
        Persona personajillo=(Persona) profesor1;
        System.out.println(profesor1.toString());
        System.out.println(profesor2.toString());
        System.out.println(personajillo.toString());

        /*MINI EJEMPLO DE DESCENDENTE */
        Persona per= new ProfesorTitular("bac", "alfa", "geom", "ocho", "ain");
        System.out.println(per);
        /*  y lo fuerzo a descentente */
        ProfesorTitular tit;
        /* habitualmente antes de hacer este casteo 
         * se suele comprobar con el operador instanceof que es correcto
         * lo que queremos castear
         */
        tit= (ProfesorTitular)per;

    }

}
