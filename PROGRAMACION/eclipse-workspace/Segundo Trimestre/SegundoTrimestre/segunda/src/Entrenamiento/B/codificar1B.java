package Entrenamiento.B;

import java.util.Scanner;

public class codificar1B {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Inserta el mensaje: ");
        String mensaje = sc.nextLine();

        mensaje = mensaje.toUpperCase();
        StringBuilder resultado = new StringBuilder(mensaje);

        for (char caracter : mensaje.toCharArray()) {
            if (caracter >= 'A' && caracter <= 'X') { // Letras A-X
                resultado.append((char) (caracter + 2));
            } else if (caracter == 'Y') { // Reemplazo específico de Y
                resultado.append('A');
            } else if (caracter == 'Z') { // Reemplazo específico de Z
                resultado.append('B');
            } else if (caracter >= '0' && caracter <= '7') { // Dígitos 0-7
                resultado.append((char) (caracter + 2));
            } else if (caracter == '8') {
                resultado.append('0');
            } else if (caracter == '9') { 
                resultado.append('1');
            } else {
                resultado.append(caracter); 
            }
        }

        System.out.println("Mensaje codificado: " + resultado.toString());

    }

}
