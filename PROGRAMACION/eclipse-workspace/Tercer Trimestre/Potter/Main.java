package Potter;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Biblioteca Nacional");
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel Garcia Marquez ", 1967, "Sudamericana", "858.67");
        biblioteca.addLibro(libro1);
        Libro libro2 = new Libro("Harry Potter y la cámara secreta", "J.K. Rowling", 1998, "Salamandra",
                "ISBN 978-84-9800-001-7");
        biblioteca.addLibro(libro2);

        Libro libro3 = new Libro("Harry Potter y el prisionero de Azkaban", "J.K. Rowling", 1999, "Salamandra",
                "ISBN 978-84-9800-002-4");
        biblioteca.addLibro(libro3);

        Libro libro4 = new Libro("Harry Potter y el cáliz de fuego", "J.K. Rowling", 2000, "Salamandra",
                "ISBN 978-84-9800-003-1");
        biblioteca.addLibro(libro4);
        biblioteca.listarLibros();
    }
}
