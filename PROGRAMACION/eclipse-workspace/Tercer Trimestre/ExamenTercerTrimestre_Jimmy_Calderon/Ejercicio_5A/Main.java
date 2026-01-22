package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_5A;

import java.util.ArrayList;

public class Main {

    // ArrayList de objetos SeleccionFutbol. Idenpendientemente de la clase hija a
    // la que pertenezca el objeto
    public static ArrayList<SeleccionFutbol> integrantes = new ArrayList<SeleccionFutbol>();

    public static void main(String[] args) {

        SeleccionFutbol delBosque = new Entrenador(1, "Vicente", "Del Bosque", 60, 28489);
        SeleccionFutbol iniesta = new Futbolista(2, "Andres", "Iniesta", 29, 6, "Interior Derecho");
        SeleccionFutbol raulMartinez = new Masajista(3, "Raúl", "Martinez", 41, "Licenciado en Fisioterapia", 18);
       
        integrantes.add(delBosque);
        integrantes.add(iniesta);
        integrantes.add(raulMartinez);

        // CONCENTRACION
        System.out.println("\nTodos los integrantes comienzan una concentracion. (Todos ejecutan el mismo método)");
        for (SeleccionFutbol integrante : integrantes) {
            System.out.print(integrante.getNombre() + " " + integrante.getApellidos() + " -> ");
            integrante.concentrarse();
        }

        // VIAJE
        System.out.println("\nTodos los integrantes viajan para jugar un partido. (Todos ejecutan el mismo método)");
        for (SeleccionFutbol integrante : integrantes) {
            System.out.print(integrante.getNombre() + " " + integrante.getApellidos() + " -> ");
            integrante.viajar();
        }
        // ENTRENO
        System.out.println("\nTodos los integrantes entrenan. (Todos ejecutan el mismo método)");
        for (SeleccionFutbol integrante : integrantes) {
            System.out.print(integrante.getNombre() + " " + integrante.getApellidos() + " -> ");
            integrante.aumentar(100);
            integrante.disminuir(500);
            integrante.entrenamiento();
        }
        // HAY PARTIDO
        System.out.println("\nTodos los integrantes van al partido. (Todos ejecutan el mismo método)");
        for (SeleccionFutbol integrante : integrantes) {
            System.out.print(integrante.getNombre() + " " + integrante.getApellidos() + " -> ");
            integrante.partidoFutbol();
        }
        // METODOS PROPIOS
        System.out.println("\nTodos los integrantes van al partido. (Todos ejecutan el mismo método)");
        for (SeleccionFutbol integrante : integrantes) {
            System.out.print(integrante.getNombre() + " " + integrante.getApellidos() + " -> ");
            if (integrante instanceof Entrenador) {
                System.out.println(integrante);
                ((Entrenador) integrante).planificarEntrenamiento();
                ((Entrenador) integrante).prepararTactica();
            }
            if (integrante instanceof Futbolista) {
                System.out.println(integrante);
                Futbolista f = (Futbolista) integrante;
                f.entrevista();
            }
            if (integrante instanceof Masajista) {
                System.out.println(integrante);
                ((Masajista) integrante).darMasaje();
            }
        }

    }
}