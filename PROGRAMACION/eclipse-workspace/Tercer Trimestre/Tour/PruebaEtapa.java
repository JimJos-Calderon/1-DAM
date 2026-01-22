package Tour;

public class PruebaEtapa {
    public static void main(String[] args) {

        Etapa etapa = new Etapa(8, "Vigo-Vigo");
        /* ETAPA */
        System.out.println(etapa);
        /* CORRER */
        System.out.println("--------------------------------META--------------------------------------");
        etapa.disputarEtapa();
        /* ORDENAR PARTICIPANTES Y EQUIPOS */
        etapa.ordenarParticipantes();
        etapa.ordenarEquipos();
        /* LISTAR CLASIFICACIONES */
        etapa.listarParticipantes();
        etapa.listarEquipos();


    }

}