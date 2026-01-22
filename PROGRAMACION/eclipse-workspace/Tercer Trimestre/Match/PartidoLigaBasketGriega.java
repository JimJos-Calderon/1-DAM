package Match;

public class PartidoLigaBasketGriega implements PartidoBasket {

    /* atributos */
    String equipoLocal;
    String equipoVisitante;
    int cestasLocal;
    int cestasVisitante;

    @Override
    public void setEquipoLocal(String nombreEquipo) {
        this.equipoLocal = nombreEquipo;
    }

    @Override
    public void setEquipoVisitante(String nombreEquipo) {
        this.equipoVisitante = nombreEquipo;
    }

    @Override
    public void setCestasEquipoLocal(int marcador) {
        this.cestasLocal = marcador;
    }

    @Override
    public void setCestasEquipoVisitante(int marcador) {
        this.cestasVisitante = marcador;
    }
void imprimirMarcador() {
        System.out.println("Equipo local: " + this.equipoLocal + ": " + this.cestasLocal + " - Equipo Visitante: "
                + this.equipoVisitante + ": " + this.cestasVisitante);
    }
}
