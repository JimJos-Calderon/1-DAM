package objetos;

public class Envoltorio {
    public static void main(String[] args) {
        // Atributos que son tipos primitivos de cada dato, cada uno con si valor
        // inicial
        byte a = 7;
        int b = 100;
        float c = 29.9f;
        double d = 271.8;
        char e = 'M';

        // Atributos que son envoltorios(wrappers). Cada envoltorio esta
        // asociado a su correspondiente tipo primitivo de dato
        Byte objetoByte;
        Integer objetoInteger;
        Float objetoFloat;
        Double objetoDouble;
        Character objetoChar;

        // paso de tipo primitivo a su correspondiente objeto

        objetoByte = a; // Autoboxing de byte a Byte
        objetoInteger = b;// Autoboxing de int a Integer
        objetoFloat = c;// Autoboxing de float a Float
        objetoDouble = d;// Autoboxing de double a Double
        // character no tiene un constructor como los otros envoltorios
        objetoChar = e;

        // mostramos por consola
        System.out.println("Objeto Byte = " + objetoByte.toString());
        System.out.println("Objeto Integer = " + objetoInteger.toString());
        System.out.println("Objeto Float = " + objetoFloat.toString());
        System.out.println("Objeto Double = " + objetoDouble.toString());
        System.out.println("Objeto Character = " + objetoChar.toString());

        // vamos aprobar metodos
        boolean esMinuscula = Character.isLowerCase(e);
        System.out.println(esMinuscula);
        // determina si el caracter esta en mayuscula
        boolean esMayuscula = Character.isUpperCase(e);
        System.out.println(esMayuscula);
        boolean esLetra = Character.isLetter(e);
        System.out.println(esLetra);
        boolean esDigito = Character.isDigit(e);
        System.out.println(esDigito);
        char charMinuscula = Character.toLowerCase(e);
        System.out.println(charMinuscula);

        String numero = "63457";
        System.out.println(Integer.parseInt(numero) + 1000);

        // paso inverso de objeto a PRIMITIVO
        byte primiByte = objetoByte;
        int primiInt = objetoInteger;
        float primiFloat = objetoFloat;
        double primiDouble = objetoDouble;
        char primiChar = objetoChar;

        System.out.println("Tipo byte = " + primiByte);
        System.out.println("Tipo int = " + primiInt);
        System.out.println("Tipo float = " + primiFloat);
        System.out.println("Tipo double = " + primiDouble);
        System.out.println("Tipo char = " + primiChar);

    }
}
