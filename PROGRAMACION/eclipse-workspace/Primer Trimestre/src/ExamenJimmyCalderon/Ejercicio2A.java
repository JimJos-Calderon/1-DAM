package ExamenJimmyCalderon;

import java.util.Scanner;

import tres.propuesto12;

public class Ejercicio2A {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double precio = 0;
        int producto = 0;
        int cantidad = 0;
        int metpag = 0;
        int cupon = 0;
        double totalcon = 0;
        double descuento = 0;
        double totalsin = 0;
        double auxProd = 0;
        double auxCant = 0;
        double auxMet = 0;
        double auxPag = 0;
        double auxCup = 0;

        System.out.println("Introduce el precio del producto: ");
        precio = sc.nextDouble();

        System.out.println("Introduce el numero del producto que llevas: ");
        System.out.println("1 laptop, 2 smartphone, 3 tablet, 4 accesorio.");
        producto = sc.nextInt();
        System.out.println("Introduce la cantidad: ");
        cantidad = sc.nextInt();
        System.out.println("Introduce el numero del metodo de pago: ");
        System.out.println("1 Efectivo, 2 Debito, 3 Credito");
        metpag = sc.nextInt();
        System.out.println("Introduce el numero del cupon que tengas:");
        System.out.println("1. PROMO10, 2 FLASH5, 3 OTRO");
        cupon = sc.nextInt();
        if (producto == 1) {
            auxProd = (precio * 5) / 100;
        } else if (producto == 2) {
            auxProd = (precio * 3) / 100;
        } else if (producto == 3) {
            auxProd = (precio * 2) / 100;
        } else if (producto == 4) {
            auxProd = (precio * 1) / 100;
        }

        if (cantidad == 2 || cantidad <= 4) {
            auxCant = (precio * 2) / 100;

        } else if (cantidad == 5 || cantidad <= 9) {
            auxCant = (precio * 5) / 100;
        } else if (cantidad >= 10) {
            auxCant = (precio * 8) / 100;
        }

        if (metpag == 1) {
            auxMet = (precio * 2) / 100;

        } else if (metpag == 2) {
            auxMet = (precio * 1) / 100;

        } else if (metpag == 3) {
            auxMet = 0;
        }
        if (cupon == 1) {
            auxCup = (precio * 10) / 100;
        } else if (cupon == 2) {
            auxCup = (precio * 5) / 100;
        } else if (cupon == 3) {
            auxCup = 0;
        }

        totalsin = precio * cantidad;
        System.out.println("El coste sin descuentos es: " + totalsin);
        descuento = auxCant + auxCup + auxMet + auxPag + auxProd;
        System.out.println("el descuento es de: " + descuento);
        totalcon = totalsin - descuento;
        System.out.println("el precio total es de: " + totalcon);

    }
}