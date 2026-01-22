package Mamiferos;

public class Murcielago extends Mamifero implements Volador {
    private boolean colgado = true;

    public Murcielago(String nombre, boolean cuelgue) {
        super(nombre);
        this.colgado = cuelgue;
    }

    @Override
    public void amamantarCrias() {
        System.out.println("amamantan de uno en uno");
    }

    @Override
    public String toString(){
        return super.toString()+"\n Murcielago[colgado="+colgado+"]";}

    @Override
    public String volar(String como) {
       return "Los Murcielagos vuelan "+como;
    }

}
