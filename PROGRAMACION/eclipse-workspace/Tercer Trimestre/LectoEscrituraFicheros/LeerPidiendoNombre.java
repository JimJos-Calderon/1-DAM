package LectoEscrituraFicheros;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;

public class LeerPidiendoNombre {

    public static void main(String[] args) throws Exception {
        String nombreArchivo;
        FileInputStream archivo;
        InputStreamReader conversor;
        BufferedReader filtro;
        String linea;
        System.out.println("Nombre archivo (incluyendo extension): ");
        Scanner sc = new Scanner(System.in);
        nombreArchivo= sc.nextLine();

        
        try {
            archivo = new FileInputStream(nombreArchivo);
            conversor = new InputStreamReader(archivo);
            filtro = new BufferedReader(conversor);
            linea = filtro.readLine();
            while (linea != null) {
                System.out.println(linea.toUpperCase());
                linea = filtro.readLine();
            }
            filtro.close();
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo.");
        }
    }
}
