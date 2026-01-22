package Bancos;
import java.util.Scanner;

public class BancosApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Cuenta de ahorros");
        System.out.print("Ingrese saldo inicial: $");
        float saldoInicialAhorros = input.nextFloat();

        System.out.print("Ingrese tasa de interés: ");
        float tasaAhorros = input.nextFloat();

        CuentaAhorros cuenta1 = new CuentaAhorros(saldoInicialAhorros, tasaAhorros);

        System.out.print("Ingresar cantidad a consignar: $");
        float cantidadDepositar = input.nextFloat();
        cuenta1.consignar(cantidadDepositar);

        System.out.print("Ingresar cantidad a retirar: $");
        float cantidadRetirar = input.nextFloat();
        cuenta1.retirar(cantidadRetirar); // Asegúrate de que el método se llame "retirar" en tu clase.

        System.out.println("calcula el EXTRACTO del MES AHORRO");
        cuenta1.extractoMensual();
        System.out.println(cuenta1.toString());

        // falta testear la cuenta corriente
        System.out.println("Cuenta corriente");
        System.out.print("Ingrese saldo inicial: $");
        float saldoInicialCorriente = input.nextFloat();

        System.out.print("Ingrese tasa de interés: ");
        float tasaCorriente = input.nextFloat();

        CuentaCorriente cuenta2 = new CuentaCorriente(saldoInicialCorriente, tasaCorriente);

        System.out.print("Ingresar cantidad a consignar: $");
        float ingreso = input.nextFloat();
        cuenta2.consignar(ingreso);

        System.out.print("Ingresar cantidad a retirar: $");
        float devuelto = input.nextFloat();
        cuenta2.retirar(devuelto); // Asegúrate de que el método se llame "retirar" en tu clase.

        System.out.println("calcula el EXTRACTO del MES para CORRIENTE");
        cuenta2.extractoMensual();
        System.out.println(cuenta2.toString());
    }

}
