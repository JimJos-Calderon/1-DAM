package Potter;

public class Libro {
    String titulo;
    String autor;
    int annoPub;
    String editorial;
    String referenciaBiblio;

    public Libro(String titulo, String autor, int annoPub, String editorial, String referenciaBiblio) {
        this.titulo = titulo;
        this.autor = autor;
        this.annoPub = annoPub;
        this.editorial = editorial;
        this.referenciaBiblio = referenciaBiblio;
    }
void imprimir(){
    System.out.println("Titulo del libro = "+titulo);
    System.out.println("Autor = "+autor);
    System.out.println("Año de publicacion = "+annoPub);
    System.out.println("Editorial = "+ editorial);
    System.out.println("Referencia bibliografica = "+referenciaBiblio);
    System.out.println();
}
}
