package repaso;

public class MaxMin {
    public static void main(String[] args) {
        int[] array = { 1, 2, 3, 3, 4, 4, 5, 2 };
        System.out.println("Elementos del array");
        // imprime los elementos del array
        for (int i = 0; i < array.length; i++) {
            System.out.println("Elemento [" + i + "] =" + array[i]);
        }
        int max, min;
        max = min = array[0];
        // recorrido para buscar
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
            if (array[i] < min) {
                min = array[i];
            }
        }
        System.out.println("El maximo del array es: "+max);
        System.out.println("El minimo del array es: "+ min);

    }

}
