public class Textos {

    public static void main(String[] args) {
        Textos programa = new Textos();
        programa.iniciar();
    }

    public void iniciar() {
        String texto = "cebem";
        System.out.println(obtenerPrimerCaracter(texto));

    }

    public char obtenerPrimerCaracter(String cadena) {
        // if (cadena == null || cadena.isEmpty() == true) {
        //     return 0;
        // }
        if (cadenaVacia(cadena))    return 0;
        return cadena.charAt(0);
    }
    

    public boolean cadenaVacia(String cadena) {
        // if (cadena == null || cadena == "") {
        //     return true;
        // } else
        //     return false;
        return cadena==null || cadena=="";
    }

    public char obtenerUltimoCaracter(String cadena) {
        // TODO hazlo tu
        if(cadenaVacia(cadena)) return 0;
        return cadena.charAt(cadena.length()-1);
    }

    public String borrarCaracteresPares(String cadena) {
        // TODO hazlo tu
        return "bla bla bla";
    }

    // "hola soy angel" --> ["hola", "soy", "angel"]
    public String[] separaTexto(String cadena, String separador) {
        // TODO hazlo tu
        return new String['a'];
    }
}
