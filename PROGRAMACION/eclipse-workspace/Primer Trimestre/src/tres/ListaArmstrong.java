package tres;

public class ListaArmstrong {
    // lista de todos los numeros armstrong entre 100 y 999 (3 cifras)
    public static void main(String[] args) {
        int contador = 0;
        for (int k = 100; k < 1000; k++) {
            if (esArmstrong(k)) {
                System.out.println("El numero " + k + " es Armstrong ");
                contador++;
            }

        }

        System.out.println("hay un total de " + contador + " numeros");

    }// main

    // metodo para comprobar
    public static boolean esArmstrong(int numero) {
        // trocear el numero
        int unidad = numero % 10;
        int decena = (numero / 10) % 10;
        int centena = (numero / 10) / 10;

        if (Math.pow(centena, 3) + Math.pow(decena, 3) + Math.pow(unidad, 3) == numero)
            return true;// System.out.println("el numero "+numero+" es ARMSTRONG");
        else
            return false;// System.out.println("el numero "+numero+" NO es ARMSTRONG");
    }// metodo
}// fin
