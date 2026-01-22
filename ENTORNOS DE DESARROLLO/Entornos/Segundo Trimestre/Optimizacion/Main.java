public class Main {

    public static int MostrarASumaNumeros1AlX(int max) {

        int suma = 0;
        for (int i = 1; i <= max; i++) {
            suma += i;
        }
        return suma;
    }// metodo
    public static int MostrarBSumaNumeros1AlX(int max) {

       return max*(max+1)/2;
    }// metodo

    public static void main(String[] args) {
        System.out.println(MostrarASumaNumeros1AlX(100));
    }

}
