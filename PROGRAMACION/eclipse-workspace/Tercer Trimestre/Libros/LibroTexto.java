package Libros;

public class LibroTexto extends Libro {
    /* atributos nuevos */
    protected String curso;

    /* Constructor */
    public LibroTexto(String titulo, String autor, String curso) {
        super(titulo, autor);
        this.curso = curso;
    }

    /* Setters Getters */
    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    /* ToString */
    @Override
    public String toString() {
        return "LibroTexto [curso=" + curso + ", titulo=" + titulo + ", autor=" + autor + ", precio=" + precio + "]";
    }

    

}
