package Mamiferos;

import java.io.Serializable;

public class Ornitorrinco extends Mamifero implements Oviparo {
    private int numCrias;

    public Ornitorrinco(String nombre, int numero) {
        super(nombre);
        this.numCrias = numero;
    }

    @Override
    public void amamantarCrias() {
        System.out.println(
                " La leche se produce en glándulas abdominales y se libera a través de surcos en el vientre de la madre, donde las crías la lamen");
    }

    @Override
    public void ponerHuevos() {
       System.out.println("Ponen huevos cantando  Oliveira dos cen anos");
    }

    @Override
    public String toString(){
        return super.toString()+"\nOrnitorrinco [numCrias="+ numCrias+ "]";
    }



    



}
