package tres;

public class resuelto6 {
    public static void main(String[] args) throws InterruptedException {
        int contador=0;
        for(int i=200; i<=300; i++){
            contador++;
            System.out.println("numero: "+i);
            System.out.println("Contador: "+contador);
            Thread.sleep(900);
        }
    


    }

}
