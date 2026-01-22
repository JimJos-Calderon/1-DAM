package tres;

public class propuesto11 {
public static void main(String[] args) {
    int cuenta=0;
    for(int j=0;j<100;j++){
        if(j%2==0){
            System.out.println(j);
            cuenta++;
        }
    }
    System.out.println("hemos encontrado "+cuenta+ " numeros pares.");
    System.out.println("otra forma: ");
    for (int k=0;k<50; k++){
        System.out.println("par: "+((2*k)+1));
    }
}
}
