public class TestPersonaPr {
    public static void main(String[] args) {
        PersonaPr pro1 = new PersonaPr("Pedro", "Pérez", "1020234554", 1997, "Finlandia", 'P');
        System.out.println(pro1.toString());
       
        Persona anonymous = new Persona();
        System.out.println(anonymous.toString());
    }//Fin Main
}// Fin Class
