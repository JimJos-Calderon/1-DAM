public class TestCuenta {
    public static void main(String[] args) {
        
        CuentaCorriente Primeracuenta=new CuentaCorriente();
        Primeracuenta.setTitular("Josue");
        Primeracuenta.setSaldo(0);
        System.out.println(Primeracuenta.toString());
        Primeracuenta.deposito(1000);
        System.out.println("El saldo es:"+Primeracuenta.verSaldo());
        Primeracuenta.retiro(1100);
        System.out.println("El saldo es:"+Primeracuenta.verSaldo());
        

        CuentaCorriente Segundauenta=new CuentaCorriente(0, "Jimmy");
        System.out.println(Segundauenta.toString());
        Segundauenta.deposito(5000);
        System.out.println("El saldo es:"+Segundauenta.verSaldo());
        Segundauenta.retiro(4000);
        System.out.println("El saldo es:"+Segundauenta.verSaldo());
        
        System.out.println("Han sido creadas: "+CuentaCorriente.getContador()+" cuentas.");
        
        
    }
}
