package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_4A;

public class TesteoEtapas {
    public static void main(String[] args) {

        Etapa etapa1 = new Etapa(8, "Vigo1-Vigo1");
        Etapa etapa2 = new Etapa(8, "Vigo2-Vigo2");
        Etapa etapa3 = new Etapa(8, "Vigo3-Vigo3");
        /* ETAPA */
        // System.out.println(etapa1);
        /* CORRER */
        System.out.println("-------------------------------Etapa1--------------------------------------");
        etapa1.disputarEtapa();
        /* ORDENAR PARTICIPANTES Y EQUIPOS */
        etapa1.ordenarParticipantes();
        etapa1.ordenarEquipos();
        /* LISTAR CLASIFICACIONES */
        etapa1.listarParticipantes();
        etapa1.listarEquipos();

        System.out.println("-------------------------------Etapa2--------------------------------------");
        etapa2.disputarEtapa();
        /* ORDENAR PARTICIPANTES Y EQUIPOS */
        etapa2.ordenarParticipantes();
        etapa2.ordenarEquipos();
        /* LISTAR CLASIFICACIONES */
        etapa2.listarParticipantes();
        etapa2.listarEquipos();

        System.out.println("-------------------------------Etapa3--------------------------------------");
        etapa3.disputarEtapa();
        /* ORDENAR PARTICIPANTES Y EQUIPOS */
        etapa3.ordenarParticipantes();
        etapa3.ordenarEquipos();
        /* LISTAR CLASIFICACIONES */
        etapa3.listarParticipantes();
        etapa3.listarEquipos();
    }

}