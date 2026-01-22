package LectoEscrituraFicheros;

import java.io.File;

public class LeerDirectorio {
    public static void main(String[] args) {
        File directorio = new File("C:\\Users\\Usuario\\Documents\\CEBEM\\PROGRAMACIÓN\\eclipse-workspace\\Tercer Trimestre\\LectoEscrituraFicheros");

        String[] archivos = directorio.list();
        for (int i = 0; i < archivos.length; i++) {
            System.out.println("Archivo: " + archivos[i]);
        }
    }

}
