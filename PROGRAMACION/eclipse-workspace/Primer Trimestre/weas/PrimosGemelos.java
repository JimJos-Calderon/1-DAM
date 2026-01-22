public class PrimosGemelos {

    // Método para verificar si un número es primo usando el nuevo método
    public static boolean primo(int n) {

        // Variables
        boolean primo = true;
        int i = 2;

        // Inicio bucle
        while (i < n && primo) { // Si i es menor que n y que primo

            if (n % i == 0) { // Si el resto de n entre i es igual a 0
                primo = false; // Convierte primo a false
            }
            i++; // Le suma 1 a i
        }
        return primo;
    }

    
    public static void main(String[] args) {
        System.out.println("Pares de primos gemelos entre 0 y 1000:");

        
        for (int i = 2; i <= 1000; i++) {
            if (primo(i) && primo(i + 2)) {
                System.out.println("(" + i + ", " + (i + 2) + ")");
            }
        }
    }
}