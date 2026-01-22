package Boletines;

// Dadas las edades y alturas de 5 alumnos, mostrar la edad y la estatura
// media, la cantidad de alumnos mayores de 18 años, y la cantidad de alumnos 
// que miden mas de 1,75
public class ejercicio15 {
    public static void main(String[] args) {
        int sumaEdad = 0;
        double sumaAltura = 0;
        int conEdad = 0;
        int conAltura = 0;

        // Array de edades (entre 15 y21)
        int[] edades = { 16, 17, 18, 19, 20 };
        // Array de alturas (entre 1.60 y 1.90 metros)
        double[] alturas = { 1.65, 1.70, 1.75, 1.80, 1.85 };
        // Array de nombres
        String[] nombres = { "Juan", "María", "Carlos", "Sofía", "Pedro" };

        // imprimir los datos
        for (int i = 0; i < edades.length; i++) {
            System.out
                    .println("Nombre: " + nombres[i] + ", Edad: " + edades[i] + ", Altura: " + alturas[i] + " metros");
            sumaEdad += edades[i];
            sumaAltura += alturas[i];
            if (edades[i] > 18) {
                conEdad++;
            }
            if (alturas[i] > 1.75) {
                conAltura++;
            }
        } // for
        System.out.println("Promedio edad " + (double) sumaEdad / edades.length);
        System.out.println("Promedio altura " + (double) sumaAltura / edades.length);
        System.out.println("Edad >18  " + conEdad);
        System.out.println("Altura >1.75  " + conAltura);
    }

}
