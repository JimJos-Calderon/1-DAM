import java.util.Scanner;

public class ejercicio1a {
    public static void main(String[] args) {
        
            Scanner scanner = new Scanner(System.in);
            int[] array = new int[10];
            
            // Leer los 10 elementos del arreglo
            System.out.println("Ingrese 10 numeros enteros:");
            for (int i = 0; i < 10; i++) {
                array[i] = scanner.nextInt();
            }
            
           
            System.out.println("Ingrese la posicion");
            int posicion = scanner.nextInt();
            
            // Desplazar los elementos a la izquierda para eliminar el elemento en la posición dada
            for (int i = posicion; i < 9; i++) {
                array[i] = array[i + 1];
            }
            
            // Crear un nuevo arreglo con 9 elementos
            int[] nuevoArreglo = new int[9];
            for (int i = 0; i < 9; i++) {
                nuevoArreglo[i] = array[i];
            }
            
            // Mostrar el arreglo resultante
            System.out.println("Arreglo después de eliminar el elemento:");
            for (int i = 0; i < 9; i++) {
                System.out.print(nuevoArreglo[i] + " ");
            }
            
            scanner.close();
        }
    }
