package tres;

public class resuelto2 {
    public static void main(String[] args) {
        System.out.println("vamos a sacar cinco filas: ");
        for (int i = 0; i < 5; i++) {// tres filas
            for (int k = 0; k <= 4 - i; k++) {// pone espacios cada vez menos
                System.out.print(" ");
            }

            for (int j = 0; j < 2 * i + 1; j++) {//pone * cada vez mas
                System.out.print("*");
            }
            System.out.println("");
        }

    }

}
