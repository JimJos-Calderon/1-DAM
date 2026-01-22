package tres;

public class propuesto4 {
    // Realiza un programa utilizando bucles que muestre la siguiente figura por
    // pantalla:
    // *
    // ***
    // *****
    // ***
    // *
    public static void main(String[] args) {
        for (int i = 0; i < 4; i++) {// externo
            //metemos espacios
            for (int k = 0; k <= 3 - i; k++) {
                System.out.print(" ");
            }
            //metemos estrellas
            for (int j = 0; j < 2 * i + 1; j++) {// interno
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 2; i >= 0; i--) {// externo parte inferior
            //metemos espacios
            for (int k = 0; k <= 3 - i; k++) {
                System.out.print(" ");
            }
            //metemos estrellas
            for (int j = 0; j < 2 * i + 1; j++) {// interno
                System.out.print("*");
            }
            System.out.println();
        }
    }//main

}// fin
