public class TestPropuestoSatelite5 {

    public static void main(String[] args) {
        PropuestoSatelite5 planeta1 = new PropuestoSatelite5();
        planeta1.setMeridiano(4.0);
        planeta1.setParalelo(15.0);
        planeta1.setDistancia_tierra(123.0);
        System.out.println("Planeta 1 tiene los siguientes datos: " + planeta1);
        
        PropuestoSatelite5 planeta2 = new PropuestoSatelite5();
        planeta2.setPosicion(2.2, 3.3, 4.4);
        System.out.println("El planeta 2 tiene los siguientes datos: " + planeta2.toString());

    }

}// fin
