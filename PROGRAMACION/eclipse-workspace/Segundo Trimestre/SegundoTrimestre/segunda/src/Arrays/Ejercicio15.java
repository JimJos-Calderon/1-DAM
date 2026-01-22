package Arrays;
// Ejercicio 15

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Un restaurante nos ha encargado una aplicación para colocar a los clientes en
// sus mesas. En una mesa se pueden sentar de 0 (mesa vacía) a 4 comensales
// (mesa llena). Cuando llega un cliente se le pregunta cuántos son. De momento
// el programa no está preparado para colocar a grupos mayores a 4, por tanto, si
// un cliente dice por ejemplo que son un grupo de 6, el programa dará el mensaje
// “Lo siento, no admitimos grupos de 6, haga grupos de 4 personas
// como máximo e intente de nuevo”. Para el grupo que llega, se busca
// siempre la primera mesa libre (con 0 personas). Si no quedan mesas libres, se
// busca donde haya un hueco para todo el grupo, por ejemplo si el grupo es de
// dos personas, se podrá colocar donde haya una o dos personas. Inicialmente,
// las mesas se cargan con valores aleatorios entre 0 y 4. Cada vez que se sientan
// nuevos clientes se debe mostrar el estado de las mesas. Los grupos no se
// pueden romper aunque haya huecos sueltos suficientes. El funcionamiento del
// programa se ilustra a continuación:

public class Ejercicio15 {
    static final int MESAS = 10;
    static Map<Integer, Integer> control = new HashMap<>();

    public static void inicializaControl() {
        for (int j = 0; j < MESAS; j++)
            control.put(j + 1, 0);
    }

    public static void verControl() {
        for (Map.Entry<Integer, Integer> par : control.entrySet())
            System.out.println("Mesa: " + par.getKey() + " Comensales: " + par.getValue());
    }

    public static void sentarComensales(int num) {
        System.out.println("buscando sitio para " + num + " comensales");
        for (Map.Entry<Integer, Integer> par : control.entrySet()) {
            if (par.getValue() == 0) {
                int mesa = par.getKey();
                System.out.println("Sentar en mesa: " + mesa);
                control.put(mesa, num);
                break;
            } else
                System.out.println("No hay sitio");
            System.out.println("Mesa: " + par.getKey() + " Comensales: " + par.getValue());
        }
    }

//TODO faltaria implementar la salida de mesas para volver a sentar 
    
    public static void main(String[] args) {

        inicializaControl();
        verControl();
        boolean salir = false;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Cuantos: ");
            int numero = Integer.parseInt(sc.nextLine());
            sentarComensales(numero);
            verControl();
            System.out.println("Pulsa s para seguir");
            String respuesta = sc.nextLine();
            if (!respuesta.equals("s"))
                salir = true;
        } while (!salir);


        sc.close();
    }
}
