package repaso;

public class Arrays {
    public static void main(String[] args) {
        int[] array = { 1, 2, 3, 4, 4, 5, 6, 2 };
        System.out.println("Elementos del array");
        // imprime los elementos del array
        for (int i = 0; i < array.length; i++) {
            System.out.println("Elemento [" + i + "] =" + array[i]);
        }
        // recorrido para encontrar duplicados
        for (int i = 0; i < array.length; i++) {// primero ciclo que recorre el array
            for (int j = i + 1; j < array.length; j++) { // Segundo ciclo que recorre el array
                // Evalua si los elementos soniguales y estan en posiciones diferentes
                if ((array[i]==array[j]&& (i!=j))){
                    System.out.println("Elemento duplicado: "+ array[j]);
                }
            }//for interno
        }//for externo
    }

}
