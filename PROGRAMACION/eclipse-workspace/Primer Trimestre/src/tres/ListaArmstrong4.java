package tres;

public class ListaArmstrong4 {
    // lista de todos los numeros armstrong entre 1000 y 9999 (4 cifras)
    public static void main(String[] args) {
        int contador = 0;
        for (int k = 1000; k < 10000; k++) {
            if (esArmstrong4(k)) {
                System.out.println("el numero " + k + " es Armstrong");
                contador++;
            }
        }
    }

    public static boolean esArmstrong4(int numero) {
        // trocear el numero
        int unidad = numero % 10;
        int decena = (numero / 10) % 10;
        int centena = ((numero / 10) / 10) % 10;
        int milena = ((numero / 10) / 10) / 10;

        // System.out.println("milena " + milena);
        // System.out.println("centena " + centena);
        // System.out.println("decena " + decena);
        // System.out.println("unidad " + unidad);

        if (Math.pow(milena, 4) + Math.pow(centena, 4) + Math.pow(decena, 4) + Math.pow(unidad, 4) == numero)
            return true;// System.out.println("el numero "+numero+" es ARMSTRONG");
        else
            return false;// System.out.println("el numero "+numero+" NO es ARMSTRONG");
    }// METODO

}
