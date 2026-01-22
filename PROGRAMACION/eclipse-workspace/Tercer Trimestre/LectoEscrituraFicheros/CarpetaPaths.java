package LectoEscrituraFicheros;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CarpetaPaths {
    public static void main(String[] args) {

        String rutaActual = System.getProperty("user.dir");
        System.out.println("Directorio actual: " + rutaActual);

        Path rutaBase = Paths.get(System.getProperty("user.dir"));

        /* 1. crar el directorio dentro del path existente */
        Path nuevoDirectorio = rutaBase.resolve("miDirectorio");
        try {
            if (!Files.exists(nuevoDirectorio)) {
                Files.createDirectories(nuevoDirectorio);
                System.out.println("Directorio creado:  " + nuevoDirectorio.toAbsolutePath());
            } else {
                System.out.println("El directorio ya existe");
            }
            Path nuevoFichero = nuevoDirectorio.resolve("ejemplo33.txt");
            if (!Files.exists(nuevoFichero)) {
                Files.createFile(nuevoFichero);
                System.out.println("Archivo creado: " + nuevoFichero.toAbsolutePath());
            } else {
                System.out.println("El archivo ya esixte");
            }
            System.out.println("Contenido de " + nuevoDirectorio.toAbsolutePath() + " :");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(nuevoDirectorio)) {
                for (Path entry : stream) {
                    System.out.println(entry.getFileName());
                }
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        System.out.println("Dime el contenido de todos mis paquetes dentro de tercera: ");
        Path base = Paths
                .get("C:\\Users\\Usuario\\Documents\\CEBEM\\PROGRAMACIÓN\\eclipse-workspace\\Tercer Trimestre");
        System.out.println("Contenido de " + base.toAbsolutePath() + " :");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(base)) {
            for (Path entry : stream) {
                System.out.println(entry.getFileName());
            }
        } catch (IOException e) {
            System.err.println("Error de packages: " + e.getMessage());
        }
    }

}
