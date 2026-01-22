package tres;

public class ListaArmstrong5 {
    public static void main(String[] args) {
        int contador = 0;
        for (int k = 10000; k < 100000; k++) {
            if (esArmstrong5(k)) {
                System.out.println("El número " + k + " es Armstrong");
                contador++;
            }
        }
        System.out.println("Hay un total de " + contador + " números Armstrong de 5 cifras.");
    }
    public static boolean esArmstrong5(int numero) {
        // trocear el numero
        int unidad = numero % 10;
        int decena = (numero / 10) % 10;
        int centena = ((numero/10)/10)%10;
        int milena = ((numero/10)/10)/10;
        int decemil = ((((numero / 10) / 10) / 10) / 10) % 10;
    
        // System.out.println("Decena de milena "+ decemil);
        // System.out.println("milena " + milena);
        // System.out.println("centena " + centena);
        // System.out.println("decena " + decena);
        // System.out.println("unidad " + unidad);

        if (Math.pow(decemil, 5)+Math.pow(milena, 5) + Math.pow(centena, 5) + Math.pow(decena, 5) + Math.pow(unidad, 5) == numero)
            return true;// System.out.println("el numero "+numero+" es ARMSTRONG");
        else
            return false;// System.out.println("el numero "+numero+" NO es ARMSTRONG");
    }// METODO

}
