package Match;

public class Main {
    public static void main(String[] args) {

        PartidoFutbolLigaEsp partido = new PartidoFutbolLigaEsp();
        System.out.println("Duracion del partido= " + PartidoFutbolLigaEsp.duracionPartidoFutbol);

        partido.setEquipoLocal("Real Madrid");
        partido.setEquipoVisitante("Barcelona");
        partido.setGolesEquipoLocal(3);
        partido.setGolesEquipoVisitante(3);
        partido.imprimirMarcador();

        System.out.println("--------------------------------------------------------------------------");

        PartidoLigaBasketGriega rotok = new PartidoLigaBasketGriega();
        System.out.println("Duracion del partido= " + PartidoLigaBasketGriega.duracionPartidoBaloncesto);

        rotok.setEquipoLocal("Kanastoides");
        rotok.setEquipoVisitante("Taponaitis");
        rotok.setCestasEquipoLocal(53);
        rotok.setCestasEquipoVisitante(53);
        rotok.imprimirMarcador();

    }

}
