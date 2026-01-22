package Mamiferos;

public class Ballena extends Mamifero {
    private double peso;

    

    public Ballena(String nombre,double peso) {
        super(nombre);
        this.peso = peso;
    }



    public void amamantarCrias() {
        System.out.println("La ballena amamanta a sus crias en los mares.");
    }



    @Override
    public String toString() {
        return super.toString()+ "\n Ballena [peso=" + peso + "]";
    }

    
}
