package tres;

public class ejemplo6 {
    public static void main(String[] args) throws InterruptedException {
        int numero = 1;
        for (numero = 1; numero <= 10; numero++) {
            System.out.println("El numero vale: " + numero);
            Thread.sleep(4000);
        }
    }
}
