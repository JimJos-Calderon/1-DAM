package objetos;

import java.util.StringTokenizer;

public class Resuelto5 {
    // 5. Tenemos una cadena notas con los nombres y las notas de 5 de los alumnos
    // de clase. El contenido de la cadena es el siguiente: "Juan Carlos\n 8.5\n
    // Andres\n 4.9\n Pedro\n 3.8\ Juan\n 6.3"
    // Realiza un programa que muestre por pantalla para cada alumno lo siguiente:
    // El alumno X ha sacado la nota Y.
    public static void main(String[] args) {

        StringTokenizer notas;
        notas =new StringTokenizer("Juan_Carlos\n 8.5\nAndres\n4.9\nPedro\n3.8\nJuan\n6.3");
        while (notas.hasMoreTokens())
        System.out.println("El alumno "+notas.nextToken()+" ha sacado un "+notas.nextToken());





    }

}
