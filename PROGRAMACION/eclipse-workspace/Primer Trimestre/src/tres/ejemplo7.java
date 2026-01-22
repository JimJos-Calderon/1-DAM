package tres;

public class ejemplo7 {
    public static void main(String[] args) throws InterruptedException {
        int i=0;
        while (i<10){// este programa muestra los números del 10 al 10
            i++;// sin mostrar el 5
            if (i==5){
                continue;//salta esta pasada concreta del bucle
            }
            System.out.println("El numero vale: "+i);
        Thread.sleep(500);
        }
        
    }

}
