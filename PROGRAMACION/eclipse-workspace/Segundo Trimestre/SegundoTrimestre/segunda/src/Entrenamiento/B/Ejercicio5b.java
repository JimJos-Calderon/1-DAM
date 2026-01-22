package Entrenamiento.B;

import java.util.Scanner;

public class Ejercicio5b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingresa un mensaje: ");
        String mensaje = sc.nextLine();
        
        String[] palabras = mensaje.split(" ");
        int cantidadPalabras = palabras.length;
        
        StringBuilder mensajeInvertido = new StringBuilder();
        for (int i = cantidadPalabras - 1; i >= 0; i--) {
            mensajeInvertido.append(palabras[i]).append(" ");
        }
        
        System.out.println("Cantidad de palabras: " + cantidadPalabras);
        System.out.println("Cadena invertida: " + mensajeInvertido.toString().trim());
        
        sc.close();
    }
}