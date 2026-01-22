package TiendaMascotas;

import java.util.ArrayList;

import TiendaMascotas.PerroGrande.razas;

public class MascotasTest {
    public static void main(String[] args) {
        ArrayList<Mascota> jauria = new ArrayList<>();

        /* Vamos a construir un objeto de cada clase */
        Mascota mascota = new Mascota("mascota", 1, "verde");
        Perro perro = new Perro("perro", 3, "marron", 3.5, false);
        Gato gato = new Gato("gato", 16, "White", 1.5, 3.2);

        PerroGrande perrogrande = new PerroGrande("PerroGrande", 4, "rosa", 5.6, true, razas.doberman);
        PerroMediano perromediano = new PerroMediano("PerroMediano", 5, "Amarillo", 12, false,
                PerroMediano.razas.galgo);
        PerroPequenno perropequenho = new PerroPequenno("PerroPequeño", 6, "marron", 4, false,
                PerroPequenno.razas.caniche);

        GatoSinPelo gatosinPelo = new GatoSinPelo("GatoSinPelo", 1, "gris", 2, 2, GatoSinPelo.razas.donskoy);
        GatoPeloCorto gatopeloCorto = new GatoPeloCorto("GatoPeloCorto", 12, "naranja", 1, 2,
                GatoPeloCorto.raza.devonRex);
        GatoPeloLargo gatopeloLargo = new GatoPeloLargo("GatoPeloLargo", 15, "negro", 2, 1, GatoPeloLargo.raza.angora);

        jauria.add(mascota);
        jauria.add(perro);
        jauria.add(gato);
        jauria.add(perrogrande);
        jauria.add(perromediano);
        jauria.add(perropequenho);
        jauria.add(gatosinPelo);
        jauria.add(gatopeloCorto);
        jauria.add(gatopeloLargo);

        System.out.println("COLECCION DE TIENDA\n");
        for (Mascota misko : jauria) {
            System.out.println(misko);
            System.out.println(misko.sonido());
        }
    }

}
