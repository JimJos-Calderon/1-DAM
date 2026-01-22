package Libros;

public class Libro {

    /*
     * Definir una clase Libro para manejar la información asociada a un
     * libro. La información de interés para un libro es: el título, el autor
     * y el precio. Los métodos de interés son:
     */

    protected String titulo;
    protected String autor;
    protected float precio;

    /* Constuctor */

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    /* ToString */
    @Override
    public String toString() {
        return "Libro [titulo=" + titulo + ", autor=" + autor + ", precio=" + precio + "]";
    }

    /* Getters and Setters */
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

}
