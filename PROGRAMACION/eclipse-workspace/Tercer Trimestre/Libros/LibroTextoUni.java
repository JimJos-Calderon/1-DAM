package Libros;

public class LibroTextoUni extends LibroTexto {
    /* Atributos */
    private String facultad;

    /* Constructor */
    public LibroTextoUni(String titulo, String autor, String curso, String facultad) {
        super(titulo, autor, curso);
        this.facultad = facultad;
    }

    /* Getters and Setters */
    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    /* toString */
    @Override
    public String toString() {
        return "LibroTextoUni [facultad=" + facultad + ", curso=" + curso + ", titulo=" + titulo + ", autor=" + autor
                + ", precio=" + precio + "]";
    }

}
