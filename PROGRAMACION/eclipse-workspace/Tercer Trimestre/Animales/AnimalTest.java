package Animales;

import java.util.ArrayList;

public class AnimalTest {
    public static void main(String[] args) {
        ArrayList<Animal> listado = new ArrayList<>();

        Perro perro = new Perro();
        Gato gato = new Gato();
        Lobo lobo = new Lobo();
        Leon leon = new Leon();

        listado.add(perro);
        listado.add(gato);
        listado.add(lobo);
        listado.add(leon);

        // for(Animal list: listado){
        // System.out.println(list.getAlimentos()+" "+list.getHabitat()+"
        // "+list.getSonido()+" "+list.getAlimentos());
        // }
        for (Animal list : listado) {
            System.out.println(list.toString());
        }
    }

}
