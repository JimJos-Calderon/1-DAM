public class TestPersona {
    public static void main(String[] args) {
        Persona p1 = new Persona("Pedro", "Pérez", "1020234554", 1997);
        System.out.println(p1.toString());
        
        Persona p2 = new Persona("Luis", "León", "1023431232", 1999);
        System.out.println(p2.toString());
        
        Persona anonymous = new Persona();
        System.out.println(anonymous.toString());

    }// fin main
}// fin class
