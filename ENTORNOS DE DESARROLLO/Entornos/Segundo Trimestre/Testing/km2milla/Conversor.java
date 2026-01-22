import java.util.Scanner;

public class Conversor {

    public static void main(String[] args) {
        Conversor programa = new Conversor();
        programa.iniciar();
    }

    private void iniciar() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Inserta el n' km:");
        float km = lector.nextFloat();
        float millas = km2millas(km);
        System.out.println("El numero de millas son:" + millas);
        lector.close();
    }

    public float km2millas(float km) {
        final float VALOR_MILLA = 0.621f;
        return km * VALOR_MILLA;
    
    }
    
}