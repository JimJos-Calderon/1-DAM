package Boletines;
// Diseñar un programa que muestre el producto de los 10 primeros
// numero impares.
public class ejercicio11 {
public static void main(String[] args) {
    int n=1;
    for (int i=0;i<10;i++){
        System.out.println(2*i+1);
        n=n*(2*i+1);
        System.out.println(n);
    }
    System.out.println("el producto de los 10 primeros impares es: "+n);

}
}
