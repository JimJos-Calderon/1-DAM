package Arrays;

import java.util.Arrays;

// Ejercicio 14
// Escribe un programa que pida 8 palabras y las almacene en un array. A
// continuación, las palabras correspondientes a colores se deben almacenar al
// comienzo y las que no son colores a continuación. Puedes utilizar tantos arrays
// auxiliares como quieras. Los colores que conoce el programa deben estar en
// otro array y son los siguientes: verde, rojo, azul, amarillo, naranja, rosa, negro,
// blanco y morado
public class Ejercicio14 {
    public static String[] coloresFirst(String[] array) {

        Object[] colors = Arrays.stream(array).filter(pal -> isInColores(pal)).toArray();
        Object[] palabrs = Arrays.stream(array).filter(pal -> !isInColores(pal)).toArray();
        Arrays.sort(colors);
        Arrays.sort(palabrs);
        String resultado[] = new String[array.length];
        System.arraycopy(colors, 0, resultado, 0, colors.length);
        System.arraycopy(palabrs, 0, resultado, colors.length, palabrs.length);

        return resultado;

    }

    // public static boolean isInColores(String pal) {
    // boolean esta = false;
    // for (String item : colores)
    // if (item.equals(pal)) {
    // esta = true;
    // break;
    // }
    // return esta;
    // }

    public static boolean isInColores(String palabra) {
        return Arrays.asList(colores).contains(palabra);
    }

    public static String randomeroVariado() {
        int array = (int) (Math.random() * 2);
        int pos = (int) (Math.random() * 9);
        if (array == 0) {
            return colores[pos];
        } else
            return otras[pos];
    }

    static String[] colores = { "verde", "rojo", "azul", "amarillo", "naranja", "rosa", "negro", "blanco", "morado" };
    static String[] otras = { "Pikachu", "Charmander", "Squirtle", "Evolución", "Pokebola", "Entrenador", "Gym",
            "Legendario" };

    public static void main(String[] args) {
        String[] palabras = new String[8];

        for (int i = 0; i < palabras.length; i++)
            palabras[i] = randomeroVariado();

        System.out.println(Arrays.toString(palabras));

        System.out.println("ordenas colores primero");
        System.out.println(Arrays.toString(coloresFirst(palabras)));

    }

}
