package ExamenJimmyCalderon;

public class Ejercicio1A {
    public static boolean primo(int n) {

        boolean primo = true;
        int i = 2;

        while (i < n && primo) {
            if (n % i == 0) {
                primo = false;
            }
            i++;
        }
        return primo;
    }
    public static void main(String[] args) {
        System.out.println("Pares de primos gemelos entre 0 y 1000:");

        for (int i = 2; i <= 5000; i++) {
            if (primo(i) && primo(i + 2)) {
                System.out.println("Los pares primos son: "+ i + ", " + i + 2 );
            }
        }
    }
    
}
