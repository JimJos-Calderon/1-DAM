package tres;
import java.util.Scanner;
public class Propuesto9Pepe {


public static boolean esPrimo(int n) {
 int i=2;//nuestro divisor
 boolean primo=true;//resultado final
 while(i<n && primo) {
// System.out.println("Comprobacion de:"+i);
if (n%i==0){
//cositas (aun puede ser primo)
primo=false;
}

i++;

}//fin while
 return primo;
}
public static int InvierteDigitos(int n) {
int inver = 0;
int descontador=4;
do {
inver+= n % 10*Math.pow(10, descontador-1);
System.out.println("digito invertido " + inver);
//System.out.println("resto a manipular: " + (n % 10));
n = n / 10;
descontador--;
} while (n > 0);

return inver;

}

 public static void main(String[] args) {

 int n=0; //numero que pido para comprobar 


 Scanner sc = new Scanner (System.in);
System.out.println("introduce un numero entero positivo ");
n=sc.nextInt();

System.out.println("el numero "+n+" es primo??: "+esPrimo(n));

System.out.println("llamada a Invierte digitos");
int reves=InvierteDigitos(n);
System.out.println("el numero "+reves+"es primo??:"+esPrimo(reves));
 }//main
}//fin class


