package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_4A;

public class Prueba {
    public static void main(String[] args) {

        Equipo equipo420 = new Equipo("420", "Jamaica");
        Ciclista uno = new Ciclista(69, "JimJos");
        Ciclista dos = new Ciclista(70, "Josue");
        Ciclista tre = new Ciclista(71, "Jimmy");

        equipo420.annadirCiclista(uno);
        equipo420.annadirCiclista(dos);
        equipo420.annadirCiclista(tre);

        // uno.setTiempoAcumulado(420);
        // dos.setTiempoAcumulado(421);
        // tre.setTiempoAcumulado(422);

        /* Creacion del segundo equipo */
        Equipo equipo2 = new Equipo("Quick-Step", "Bélgica");

        /* Creacion de tres ciclistas nuevos */
        Ciclista cuatro = new Ciclista(72, "Remco Evenepoel");
        Ciclista cinco = new Ciclista(73, "Julian Alaphilippe");
        Ciclista seis = new Ciclista(74, "Kasper Asgreen");

        

        /* Añadir cilistas al equipo */
        equipo2.annadirCiclista(cuatro);
        equipo2.annadirCiclista(cinco);
        equipo2.annadirCiclista(seis);

        /* Los ciclistas van a correr */
        for (Ciclista c : equipo420.listaCiclistas)
            c.correr();
        for (Ciclista c : equipo2.listaCiclistas) {
            c.correr();
        }

        /* Listado antes de ordennar */
        System.out.println("--------------------------------Lista Sin Ordenar-------------------------------");
        equipo420.listarEquipo();
        equipo2.listarEquipo();

        System.out.println("---------------------------------Lista Ordenada---------------------------------");
        equipo420.ordenarTiempo();
        equipo420.listarEquipo();

        equipo2.ordenarTiempo();
        equipo2.listarEquipo();

        /* ESTO SUMA EL TIEMPO DEL EQUIPO */
        equipo420.calcularTotalTiempo();
        equipo2.calcularTotalTiempo();

        /*
         * COMO ORDENAMOS ESTA LISTA -->deberia ir por tiempo--> CLASIFICACION GENERAL
         * como manejo todos los ciclistas???
         */

        /* SALE EL TOTAL DEL EQUIPO */
        System.out.println("Tiempo total del Equipo 420");
        System.out.println(equipo420);
        System.out.println("Tiempo total del Equipo 2");
        System.out.println(equipo2);

    }
}
