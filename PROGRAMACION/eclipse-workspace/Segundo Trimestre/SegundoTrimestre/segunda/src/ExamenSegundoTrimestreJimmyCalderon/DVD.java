package ExamenSegundoTrimestreJimmyCalderon;

import java.io.Serializable;

// Clase DVD para representar cada DVD en la colección
public class DVD implements Serializable {
    private String titulo;
    private String director;
    private int anio;
    private String genero;

    public DVD(String titulo, String director, int anio, String genero) {
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + ", Director: " + director +
                ", Año: " + anio + ", Género: " + genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    
}
