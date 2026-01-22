package objetos;

public class Ejercicio32Metodos {
    // 1 Un método que reciba como parámetro un String y calcule
    // cuantas mayusculas tiene

    public static int calculaMayusculas(String cad) {
        int contar = 0;

        char[] letras = cad.toCharArray(); // cadena.charAt(i)
        for (Character c : letras) {
            if (c >= 65 && c <= 90) { // c.upperCase
                contar++;
            }
        }
        return contar;
    }
    // Un método que reciba como parámetro un String y una letra, y
    // determine cuántas veces está la letra en el String (la letra puede
    // estar en mayúscula o minúscula).

    public static int cuentaLetra(String cad, char letra) {
        int contar = 0;
        for (int i = 0; i < cad.length(); i++) {
            if (cad.charAt(i) == letra) {
                contar++;
            }

        }
        return contar;
    }

    public static void sinEspacios(String cad) {
        System.out.println("la cadena es: " + cad.replace(" ", ""));

    }

    public static String invertirCadena(String cadena) {
        String reves = "";
        for (int k = cadena.length() - 1; k >= 0; k--)
            reves += cadena.charAt(k);
        return reves;
    }

    public static String invertirString(String cadena){
        StringBuilder stringBuilder=new StringBuilder(cadena);
        return stringBuilder.reverse().toString();
    }
    
    public static void main(String[] args) {
        String cadena = "Programación Orientada a Objetos";
        System.out.println("La cadena tiene un total de: " + calculaMayusculas(cadena) + " mayusculasx");
        System.out.println("La cadena tiene un toda de caracter 'a': " + cuentaLetra(cadena, 'a'));
        System.out.println("La cadena tiene un toda de caracter 'z': " + cuentaLetra(cadena, 'z'));

        sinEspacios(cadena);

        System.out.println("La cadena  invertida es: " + invertirCadena(cadena));
        System.out.println("La cadena  invertida con StringBuilder es: " + invertirString(cadena));

    }

}
