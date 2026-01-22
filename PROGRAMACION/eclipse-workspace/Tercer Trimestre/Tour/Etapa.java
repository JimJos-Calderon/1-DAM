package Tour;

import java.util.ArrayList;
import java.util.Collections;

public class Etapa {
    /* Atributos */
    private int numero;
    /* origen de partida y destino de llegada */
    private String nombre;
    /* Listado de equipos */
    private ArrayList<Equipo> listaEquipos = new ArrayList<>();;

    /* Listado de TODOS los ciclistas */
    private ArrayList<Ciclista> participantes = new ArrayList<Ciclista>();

    /* Inicializar listaequipos y participantes */
    void inicializaEtapa() {
        Equipo equipo420 = new Equipo("420", "Jamaica");
        Ciclista uno = new Velocista(69, "JimJos",1d,12.5);
        Ciclista dos = new Escalador(70, "Josue",0.8,5.5);
        Ciclista tre = new Contrarelojista(71, "Jimmy",23.7);

        equipo420.annadirCiclista(uno);
        equipo420.annadirCiclista(dos);
        equipo420.annadirCiclista(tre);

        // uno.setTiempoAcumulado(420);
        // dos.setTiempoAcumulado(421);
        // tre.setTiempoAcumulado(422);

        /* Creacion del segundo equipo */
        Equipo equipo2 = new Equipo("Quick-Step", "Bélgica");

        /* Creacion de tres ciclistas nuevos */
        Ciclista cuatro = new Velocista(72, "Remco Evenepoel",4.4,3.3);
        Ciclista cinco = new Escalador(73, "Julian Alaphilippe",3.2,2.1);
        Ciclista seis = new Contrarelojista(74, "Kasper Asgreen",25.1);

        /* Añadir cilistas al equipo */
        equipo2.annadirCiclista(cuatro);
        equipo2.annadirCiclista(cinco);
        equipo2.annadirCiclista(seis);

        // Equipo 3: Movistar Team (España)
        Equipo equipo3 = new Equipo("Movistar", "España");

        Ciclista siete = new Velocista(85, "Alejandro Valverde",1.1,2.2);
        Ciclista ocho = new Escalador(86, "Enric Mas",1.1,4.1);
        Ciclista nueve = new Contrarelojista(87, "Pedro Acosta",26.1);

        equipo3.annadirCiclista(siete);
        equipo3.annadirCiclista(ocho);
        equipo3.annadirCiclista(nueve);

        // Equipo 4: Jumbo-Visma (Países Bajos)
        Equipo equipo4 = new Equipo("Jumbo-Visma", "Países Bajos");

        Ciclista diez = new Velocista(88, "Primož Roglič",5.5,5.4);
        Ciclista once = new Escalador(89, "Jonas Vingegaard",6.5,1.1);
        Ciclista doce = new Contrarelojista(90, "Wout van Aert",30.1);

        equipo4.annadirCiclista(diez);
        equipo4.annadirCiclista(once);
        equipo4.annadirCiclista(doce);

        // añadir a listaEquipos

        
        listaEquipos.add(equipo420);
        listaEquipos.add(equipo2);
        listaEquipos.add(equipo3);
        listaEquipos.add(equipo4);

        // verEquipos
        for (int i = 0; i < listaEquipos.size(); i++) {
            Equipo e = listaEquipos.get(i);
            System.out.println(e);
        }

        // añadir a participantes
        
        for (int i = 0; i < listaEquipos.size(); i++) {
            Equipo e = listaEquipos.get(i);
            for (int j = 0; j < e.getListaCiclistas().size(); j++) {
                Ciclista c = e.getListaCiclistas().get(j);
                participantes.add(c);
            }
        }

        /* Ver participantes */
        for (Ciclista ciclo : participantes) {
            System.out.println(ciclo);
        }
    }

    public Etapa(int num, String nome) {
        this.numero = num;
        this.nombre = nome;
        inicializaEtapa();
    }

    public void disputarEtapa() {
        for (Ciclista ciclo : participantes) {
            ciclo.correr();
        }

        for (Equipo equipo : listaEquipos)
            equipo.calcularTotalTiempo();

    }

    public void ordenarEquipos(){
        Collections.sort(listaEquipos);
    }

    public void ordenarParticipantes() {
        Collections.sort(participantes);
    }

    public void listarParticipantes() {
        System.out.println("CLASIFICACION GENERAL INDIVIDUAL");
        int aux=1;
        for (Ciclista ciclista : participantes) {
            ciclista.setPosGeneral(aux);
            aux++;
            System.out.println(ciclista);
        }
    }

    public void listarEquipos(){
        System.out.println("CLASIFICACION GENERAL DE ESTA ETAPA");
        for(Equipo equipo:listaEquipos)
        System.out.println(equipo);
    }

    @Override
    public String toString() {
        return "Etapa [numero=" + numero + ", nombre=" + nombre + "]";
    }

    // public void ponerPosicionamiento(){
    //     int aux=1 ;
    //     for (Ciclista cicli: participantes) {
    //         aux++;
    //         cicli.setPosGeneral(aux);
    //         System.out.println(cicli);
    //     }
        
    // }
    
}