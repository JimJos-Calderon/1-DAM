package tres;

public class tablas {
public static void main(String[] args) {
    for (int i=1; i<=10; i++){
        System.out.println("tabla de multiplicar del: "+ i);
        for (int  j=1;j<=10;j++){
            System.out.println(i+" por "+j+" es "+i*j);
        }//interno j 
        System.err.println("--------------------");
    }//bucle i 
}
}//fin
