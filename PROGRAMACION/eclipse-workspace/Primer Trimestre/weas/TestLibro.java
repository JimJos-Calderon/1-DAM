public class TestLibro {
    public static void main(String[] args) {
        Libro Naruto=new Libro("Naruto", "Kishimoto", 5, 5);

        System.out.println(Naruto.toString());
        
        Libro Dandadan=new Libro();
        Dandadan.setAutor("Tatsu");
        Dandadan.setTitulo("Dandadan");
        Dandadan.setEjemplares(2);
        Dandadan.setPrestamo(0);

        System.out.println(Dandadan.toString());
        
        System.out.println(Dandadan.toString());
        System.out.println(Dandadan.prestaLibros());
        
        System.out.println(Dandadan.toString());
        System.out.println(Dandadan.prestaLibros());
        
        System.out.println(Dandadan.toString());
        System.out.println(Dandadan.prestaLibros());

        System.out.println(Dandadan.devuelveLibro());
        System.out.println(Dandadan.toString());
        System.out.println(Dandadan.devuelveLibro());
        System.out.println(Dandadan.toString());
        System.out.println(Dandadan.devuelveLibro());
        System.out.println(Dandadan.toString());
        System.out.println(Dandadan.devuelveLibro());
        System.out.println(Dandadan.toString());


        // System.out.println(Dandadan.devuelveLibro());
        // Dandadan.devuelveLibro();
        // System.out.println(Dandadan.devuelveLibro());
    }

}
