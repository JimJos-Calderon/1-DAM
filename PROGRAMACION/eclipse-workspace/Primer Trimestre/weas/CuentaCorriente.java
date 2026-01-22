public class CuentaCorriente {
    private double saldo;
    private String titular;
    private static int contador = 0;

    public CuentaCorriente() {
        this.saldo = 0;
        this.titular = "";
        contador++;
    }

    public CuentaCorriente(double saldo, String titular) {
        this.saldo = saldo;
        this.titular = titular;
        contador++;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        CuentaCorriente.contador = contador;
    }

    @Override
    public String toString() {
        return "CuentaCorriente [saldo=" + saldo + ", titular=" + titular + "]";
    }

    public double verSaldo() {
        return saldo;
    }

    public void deposito(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        } else
            System.out.println("Haz un deposito mayor que 0.");
    }

    public void retiro(double cantidad) {
        if (cantidad > 0) {
            saldo -= cantidad;
        }else 
        System.out.println("El retiro no es posible.");
    }



}
