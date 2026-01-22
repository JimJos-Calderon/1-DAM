package LectoEscrituraFicheros;

import java.io.File;
import java.io.IOException;

public class LeerDirecCreando {
    public static void main(String[] args) {

        /* Crear un directorio nuevo en un ruta concreta */
        String rutaBase = "C:\\Users\\Usuario\\Documents\\CEBEM\\PROGRAMACIÓN\\eclipse-workspace\\Tercer Trimestre";
        /* 1. crear el directorio dentro del path existente */
        File carpeta = new File(rutaBase, " miCarpeta");
        if (!carpeta.exists()) {
            if (carpeta.mkdir()) {
                System.out.println("Directorio creado correctamente en: " + carpeta.getAbsolutePath());
            } else {
                System.out.println("No s epudo crear el directorio");
            }
        } else {
            System.out.println("El directorio ya existe");
        }
        /* 2. Crear un fichero dentro del nuevo directorio */

        File fichero = new File(carpeta, "ejemplo.txt");
        try {
            if (fichero.createNewFile()) {
                System.out.println("Fichero creado correctamente: " + fichero.getAbsolutePath());
            } else {
                System.out.println("El fichero ya existe.");
            }
        } catch (IOException e) {
            System.err.println("Error al crear el fichero: " + e.getMessage());
        }

        /* 3. Listar el contenido del nuevo directorio */
        System.out.println("Contenido del directorio " +
                carpeta.getAbsolutePath() + " :");
        File[] archivos = carpeta.listFiles();
        if (archivos != null) {
            for (File archivo : archivos) {
                System.out.println(archivo.getName());
            }
        }
    }
}
