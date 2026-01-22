package tres;

public class propuesto7bis {
    public static void main(String[] args) {

        int mayor = 800;
        int menor = 800;
        for (int j = 0; j < 1000; j++) {
            // Random rnd = new Random();
            // // nextInxt genera entre 0 y 99 ambos inclusive
            // //el numero que sumo es el que marca el principio del intervalo
            // int valor = 700 + rnd.nextInt(201);

            int creado = (int) (700+Math.random()*201);
            System.out.println("Se ha generado: " + creado);
            if (creado >= mayor) {
                mayor = creado;
            }
            if (creado <= menor) {
                menor = creado;

            }
        } // for
        System.out.println("el mayor es: " + mayor);
        System.out.println("el menor es: " + menor);
    }// main

}// fin
