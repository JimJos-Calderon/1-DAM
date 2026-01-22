package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_1A;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class TesteoJugador {
    public static void main(String[] args) {
        ArrayList<Delantero> listaDelanteros = new ArrayList<>();

        Jugador jugador1 = new Jugador("Jimmy", "Jimmy", 1, 2, 0, 0);
        Jugador jugador2 = new Jugador("Josue", "Josue", 1, 2, 0, 0);

        Delantero delantero1 = new Delantero("Messi", "goat", 100, 1000, 0, 0, 1000, 9);
        Delantero delantero2 = new Delantero("Cristiano", "Segundo", 100, 999, 0, 0, 999, 10);
        Delantero delantero3 = new Delantero("Maradona", "Tercero", 100, 998, 0, 0, 998, 11);

        listaDelanteros.add(delantero1);
        listaDelanteros.add(delantero2);
        listaDelanteros.add(delantero3);

        for (Delantero delantero : listaDelanteros) {
            delantero.imprimir();
        }

        /* el fichero se guardo en mi carpeta raiz donde tengo todo lo del tercer trimestre */
        FileWriter archivo = null;
        PrintWriter impresor = null;
        try {
            System.out.println("Creando fichero");
            archivo = new FileWriter("delanteros.txt");
            impresor = new PrintWriter(archivo);
            for (Delantero delantero : listaDelanteros) {
                impresor.println(delantero.toString());
            }

            System.out.println("fichero creado");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (archivo != null) {
                    archivo.close();
                    System.out.println("Cerrando fichero");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

    }

}
