

import java.util.Scanner;

public class sinresolver {

    public static char getLetras() {
        // Genera una letra aleatoria entre 'a' y 'z'
        return (char) (Math.random() * 26 + 'a');
    }

    public static void main(String[] args) {
        int veces = 0;
        char letra = ' ';
        int contador = 0;
        char segundaletra = ' ';
        int otrocontador = 0;

        Scanner sc = new Scanner(System.in);

        // Solicita la cantidad de letras a generar
        System.out.println("¿Cuántas letras quieres generar hoy? ");
        veces = sc.nextInt();

        // Solicita la primera letra que se desea contar
        System.out.println("Dime qué letra quieres que cuente: ");
        letra = sc.next().charAt(0);

        // Solicita la segunda letra que se desea contar
        System.out.println("Dime cuál es la segunda letra que quieres contar: ");
        segundaletra = sc.next().charAt(0);

        // Bucle para generar las letras
        for (int i = 0; i < veces; i++) {
            char aux = getLetras(); // Genera una letra aleatoria
            System.out.println("He generado: " + aux);

            // Comparar la letra generada con la primera letra dada por el usuario
            if (aux == letra) {
                contador++;
            }

            // Comparar la letra generada con la segunda letra dada por el usuario
            if (aux == segundaletra) {
                otrocontador++;
            }
        }

        // Imprimir los resultados finales
        System.out.println("La letra '" + letra + "' aparece " + contador + " veces.");
        System.out.println("La letra '" + segundaletra + "' aparece " + otrocontador + " veces.");

        sc.close();
    }
}
