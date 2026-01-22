package ExamenSegundoTrimestreJimmyCalderon;

import java.util.Scanner;

/* Ejercicio 2A 1,5 p
Un grupo de inteligencia militar desea codificar los mensajes
secretos de tal forma que no puedan ser interpretados con una
lectura directa, para lo cual han establecido las siguientes reglas:
a) Todo mensaje debe estar sus letras en mayúsculas.
b) Reemplazar cada letra por la que sigue dos posiciones después
según abecedario, excepto Y que se deberá reemplazar con la letra A
y Z por B.
c) Reemplazar cada dígito encontrado por el número que le sigue dos
posiciones después excepto el 8 que deberá ser reemplazado por el 0
y el 9 por el 1.
Pida una cadena al usuario (conteniendo letras mayusculas y minusculas y
digitos) y muestrela codificada con las anteriores reglas.
 */
public class Ejercicio2A {

    public static String codificarMensaje(String mensaje) {
        mensaje = mensaje.toUpperCase();
        StringBuilder resultado = new StringBuilder();

        for (char c : mensaje.toCharArray()) {
            if (c >= 'A' && c <= 'X') { 
                resultado.append((char) (c + 2));
            } else if (c == 'Y') { 
                resultado.append('A');
            } else if (c == 'Z') { 
                resultado.append('B');
            } else if (c >= '0' && c <= '7') { 
                resultado.append((char) (c + 2));
            } else if (c == '8') { 
                resultado.append('0');
            } else if (c == '9') {
                resultado.append('1');
            } else {
                resultado.append(c); 
            }
        }

        return resultado.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("escribe el mensaje: ");
        String mensaje = sc.nextLine();
       
        String mensajepostcod = codificarMensaje(mensaje);
        System.out.println("Mensaje codificado: " + mensajepostcod);
    }
}




