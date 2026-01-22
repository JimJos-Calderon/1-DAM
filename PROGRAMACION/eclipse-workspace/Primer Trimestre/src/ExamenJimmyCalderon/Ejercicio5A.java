package ExamenJimmyCalderon;

import java.util.Scanner;

public class Ejercicio5A {
    public static int darVuelta(int num, int vuelta) {

        if (num == 0) {
            return vuelta;
        } else
            return darVuelta(num / 10, vuelta * 10 + num % 10);

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num;

        System.out.println("Dame un numero entero: ");
        num = sc.nextInt();

        System.out.println(darVuelta(num, 0));

    }

}
