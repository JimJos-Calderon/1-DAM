package Mamiferos;

public class Test {
    public static void main(String[] args) {
        Ballena mobyDick = new Ballena("Vacia", 100.12);
        mobyDick.amamantarCrias();
        System.out.println(mobyDick);

        Ornitorrinco ornitorrinco1 = new Ornitorrinco("Perry", 420);
        ornitorrinco1.amamantarCrias();
        ornitorrinco1.ponerHuevos();
        System.out.println(ornitorrinco1);

        Murcielago murciegalo = new Murcielago("Murci", true);
        murciegalo.amamantarCrias();
        System.out.println(murciegalo.volar("moviendo las alas"));
        System.out.println(murciegalo);

    }

}
