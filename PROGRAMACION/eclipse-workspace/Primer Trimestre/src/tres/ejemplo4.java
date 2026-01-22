package tres;

public class ejemplo4 {
    public static void main(String[] args) throws InterruptedException {
        int numero=1;
        while (numero<=10) {//bucle que cuenta hasta 10
            System.out.println("el numero vale: "+numero);
            numero++;
            Thread.sleep(3000);
            }
        System.out.println("Fin");
    }//main

}//fin class
