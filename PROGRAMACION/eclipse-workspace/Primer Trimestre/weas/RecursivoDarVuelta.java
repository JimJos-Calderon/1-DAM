import java.util.Scanner;

public class RecursivoDarVuelta {
    public static int inversionamientoReursivo(int num, int mov) {

        if (num == 0)

            return mov;

        else
            return inversionamientoReursivo(num/10,mov*10+num%10);

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num;

        System.out.println("Dame un numero entero: ");
        num = sc.nextInt();

        System.out.println(inversionamientoReursivo(num, 0));

    }
}
