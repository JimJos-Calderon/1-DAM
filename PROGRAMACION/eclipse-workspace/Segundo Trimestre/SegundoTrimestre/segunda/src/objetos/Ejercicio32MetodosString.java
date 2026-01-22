package objetos;

public class Ejercicio32MetodosString {
    // Se desea construir un programa que dado un String con valor inicial de:
    // "Programacion Orientada a Objetos", realice las siguientes operaciones:
    public static void main(String[] args) {
        String cadena = "Programación Orientada a Objetos";
        
        // 1. Obtener la longitud de dicho String.
        int longitud = cadena.length();
        System.out.println("La cadena tiene " + longitud + " caracteres");

        // 2. Eliminar los espacios en blanco del String obtenido en el paso anterior.
        String cadena2=cadena.trim();
        System.out.println("Aplicando el metodo trim: "+cadena2);

        //2. Alt
        String cadena2alt= cadena.replace(" ", "");
        System.out.println("Aplicando replace: "+cadena2alt);

        //3. Pasra todo los caracteres del String (obtenidos en el paso anterior)
        //a mayusculas
        String cadena3=cadena2alt.toUpperCase();
        System.out.println("Aplicando toUpperCase: "+cadena3);

        //4.  Concatenar al String (obtenido en el paso anterior) el String 1234
        String cadena4=cadena3.concat("12345");
        System.out.println("Aplicando concat: "+cadena4);

        //5. Extraer del String (obtenido en el paso anterior),
        // un Substring desde la posición 10 al 15
        String cadena5=cadena4.substring(10,15);
        System.out.println("Aplicamos substring: "+ cadena5);

        //6. Reemplazar en el String(obtenido en el paso anterior) el carácter
        //"O" por "o"
        String cadena6=cadena5.replace("O", "o");
        System.out.println("Aplicando replace: "+cadena6);

        //7. Comparar el String(obtenido en el paso anterior) con el String "Programación"
        int comparacion=cadena6.compareTo("Programación");
        System.out.println(comparacion);

    }

}
