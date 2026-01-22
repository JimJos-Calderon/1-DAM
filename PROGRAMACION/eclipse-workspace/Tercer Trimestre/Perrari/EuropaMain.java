package Perrari;

public class EuropaMain {
    public static void main(String[] args) {

        /* creo partes y luego instancio coche */
        Motor mot = new Motor(1200);
        Chasis cha = new Chasis(tipoChasis.MONOCASO);
        Carroceria car = new Carroceria(tipoCarroceria.TUBULAR, "blue");
        Llanta llantita = new Llanta("Michelin", 23, 12, 7);
        Llanta[] llan = new Llanta[4];
        for (int i = 0; i < llan.length; i++) {
            llan[i]=llantita;
        }

        Coche ritolere = new Coche(mot, cha, car, llan);
        ritolere.imprimir();
    }
}
