package Match;

public interface PartidoFutbol extends MatchDeportivo {
    /* Constante para partido de futbol */
    static final int duracionPartidoFutbol = 90;

    void setGolesEquipoLocal(int marcador);

    void setGolesEquipoVisitante(int marcador);

}
