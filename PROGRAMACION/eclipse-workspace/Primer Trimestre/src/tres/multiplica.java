package tres;

public class multiplica {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println("soy la fila: " + i);
            for (int j = 1; j <= i; j++) {
                System.out.print("j= " + j + " ");
            } // bucle interno de la j
            System.out.println(" ");
        } // bucle externo de la i
    }

}
