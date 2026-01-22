public class CooPrimos {

    // Método para calcular el MCD usando el algoritmo de Euclides
    public static int MaxComDiv(int a, int b) {
        int resto = a % b;
        while (resto != 0) {
            a = b;
            b = resto;
            resto = a % b;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println("Pares de números coprimos entre 1 y 100:");

        for (int i = 1; i <= 100; i++) {
            for (int j = i + 1; j <= 100; j++) { 
                if (MaxComDiv(i, j) == 1) {
                    System.out.println("(" + i + ", " + j + ")");
                }
            }
        }
    }
}
