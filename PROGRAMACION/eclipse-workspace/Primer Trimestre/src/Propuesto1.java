import java.util.Scanner;

public class Propuesto1 {

    public static double dolaresToEuros(double dol) {
        double aux = 0;
        aux = (dol * 0.92) / 1;
        return aux;
    }

    public static double eurosToDolares(double eur) {

        double aux = 0;
        aux = (1 * eur) / 0.92;
        return aux;
    }

    public static int pillaEntero() {
        Scanner scanner = new Scanner(System.in);
        int numero = 0;
        boolean entradaValida = false;
        while (!entradaValida) {
            System.out.println("Por favor, ingrese un número entero: ");
            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();
                entradaValida = true;
            } else {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                scanner.next();// Descarta la entrada inválida
            }
        } // fin while
        System.out.println("El número entero ingresado es: " + numero);

        return numero;

    }// fin pillaEntrada

    public static double pillaDoble() {
        Scanner scanner = new Scanner(System.in);
        double numeros = 0;
        boolean entradaValida = false;
        while (!entradaValida) {
            System.out.println("Por favor, ingrese un número entero: ");
            if (scanner.hasNextDouble()) {
                numeros = scanner.nextDouble();
                entradaValida = true;
            } else {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                scanner.next();// Descarta la entrada inválida
            }
        } // fin while
        System.out.println("El número entero ingresado es: " + numeros);

        return  numeros;

    }// fin pilladoble
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean corta = false;
        do {
            int opc = 0;
            double cantidad = 0;

            System.out.println("Pulsa 1 para convertir $ a €");
            System.out.println("Pulsa 2 para convertir € a $");
            System.out.println("------------------------------");
            opc = pillaEntero();

            switch (opc) {
                case 1:
                    System.out.println("Introduce cantidad de dolares");
                    cantidad = pillaDoble();
                    System.out.println("Cantidad convertida a Euros: " + dolaresToEuros(cantidad));

                    break;

                case 2:
                    System.out.println("Introduce cantidad de euros");
                    cantidad = pillaDoble();
                    System.out.println("Cantidad convertida a Dolares" + eurosToDolares(cantidad));
                    break;

                default:
                    System.out.println("Opcion no valida");

            }// fin Switch

            System.out.println("Desea otra conversion 1 para seguir otro numero para cortar ");
            int dime = pillaEntero();
            if (dime != 1)
                corta = true;
        } while (!corta);

        sc.close();
       
        // System.out.println("100 dol a eur es: " + dolaresToEuros(100));
        // System.out.println("75 eur a dol es: " + eurosToDolares(75));

    }// fin main

}// fin class
