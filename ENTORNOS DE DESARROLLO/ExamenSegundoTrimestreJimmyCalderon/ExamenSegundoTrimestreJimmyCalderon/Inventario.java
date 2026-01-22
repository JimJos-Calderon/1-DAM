import java.util.Arrays;

// añadi public a todos los metodos
// antes de cada metodo puse lo que hice

public class Inventario {
    String productos[] = { "Manzana", "Pera", "Plátano", "Pera", "Uva", "Plátano" };

    /*
     * Este método busca si un producto está en la lista de productos, con opción de
     * distinguir mayúsculas y minúsculas
     */

    // para otimizar el codigo lo que hice fue borrar la variable noEsta ya que no
    // se utiliza
    // ademas intente abrebiar el codigo para que sea mas facil de leer
    public boolean busca(String productoBuscar, boolean caseSensitive) {
        for (String producto : productos) {
            if (caseSensitive ? producto.equals(productoBuscar) : producto.equalsIgnoreCase(productoBuscar)) {
                return true;
            }
        }
        return false;
    }

    /*
     * Devuelve el producto con el nombre más corto (si hay varios de igual tamaño
     * devuelve el primero que se encuentra)
     */

    // aqui lo que hice fue cambiar el bucle for por un bucle for each

    public String masCorto() {
        if (productos.length == 0) {
            return null; // Si no hay productos, retornamos null
        }
        String masCorto = productos[0];
        for (String producto : productos) {
            if (producto.length() < masCorto.length()) {
                masCorto = producto;
            }
        }
        return masCorto;
    }

    /* Este cuenta cuántos productos tienen entre un mínimo y un máximo de letras */

    // aqui lo que hice fue quitar la variables que no se utilizan y cambie el float
    // de contador por un int
    public int cuentaProductosConCantidadLetras(int minimoLetras, int maximoLetras) {
        int contador = 0;
        for (String producto : productos) {
            if (producto.length() >= minimoLetras && producto.length() <= maximoLetras) {
                contador++;
            }
        }
        return contador;
    }

    /* Calcula la media de caracteres de todos los productos */
    public float mediaCaracteres() {
        if (productos.length == 0)
            return 0; // Evita división por cero

        float suma = 0;
        for (String producto : productos) {
            suma += producto.length();
        }
        return suma / productos.length;
    }

    /*
     * Por cada producto, devuelve el número de caracteres de cada nombre dividido
     * por la media de caracteres totales
     */

    // aqui lo que hice fue calcular la media utilizando el metodo anterior para que
    // no se tenga que calcular en cada pasada del bucle
    public float[] numerosCaracteresEntreMediaTotal() {
        float media = mediaCaracteres(); // Calculamos la media una sola vez
        float[] resultado = new float[productos.length];
        for (int i = 0; i < productos.length; i++) {
            resultado[i] = productos[i].length() / media;
        }
        return resultado;
    }

    /* Método para contar las vocales en todos los productos */
    public int contarVocales() {
        int totalVocales = 0;
        for (String producto : productos) {
            for (int i = 0; i < producto.length(); i++) {
                char c = producto.toLowerCase().charAt(i);
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    totalVocales++;
                }
            }
        }
        return totalVocales;
    }

    /* Método para verificar si hay productos duplicados */
    // aqui lo unico que hice fue que el bucle for interno empiece desde i+1 para
    // que la comparacion sea distinta
    public boolean tieneDuplicados() {
        for (int i = 0; i < productos.length; i++) {
            for (int j = i + 1; j < productos.length; j++) {
                if (i != j && productos[i].equals(productos[j])) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        new Inventario();
    }

    public Inventario() {
        System.out.println("Productos: " + Arrays.toString(productos));
        System.out.println("Contiene el producto Pera: " + busca("Pera", false));
        System.out.println("Hay " + cuentaProductosConCantidadLetras(5, 7) + " productos con al menos 5 letras");
        System.out.println("El producto con el nombre más largo es: " + masCorto());
        System.out.println("Número total de vocales en los productos: " + contarVocales());
        System.out.println("¿Hay productos duplicados? " + tieneDuplicados());
    }
}