package Bancos;

public class Cuenta {
    // atributos
    protected float saldo;
    protected int numeroConsignaciones = 0;
    protected int numeroRetiros = 0;
    protected float tasaAnual;
    protected float comisionMensual;

    // constructor
    public Cuenta(float saldo, int numeroConsignaciones, int numeroRetiros, float tasaAnual, float comisionMensual) {
        super();
        this.saldo = saldo;
        this.numeroConsignaciones = numeroConsignaciones;
        this.numeroRetiros = numeroRetiros;
        this.tasaAnual = tasaAnual;
        this.comisionMensual = comisionMensual;
    }

    // constructor
    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }

    // es ingresar
    public void consignar(float cantidad) {
        saldo += cantidad; // se actualiza el saldo con la cantidad consignada
        numeroConsignaciones++;
    }

    // retiradas de saldo
    public void retirar(float cantidad) {
        float nuevoSaldo = saldo - cantidad;
        if (nuevoSaldo >= 0) {
            saldo -= cantidad;
            numeroRetiros++;
        } else {
            System.out.println("La cantidad a retirar excede el saldo actual.");
        }
    }

    // calculo de interes
    public void calcularInteres() {
        float tasaMensual = tasaAnual / 12;
        float interesMensual = saldo * tasaMensual;
        saldo += interesMensual;
    }

    //calculo comision y despues aplicacion de nuestro interes 
    public void extractoMensual(){
        saldo-=comisionMensual;
        calcularInteres();
    }

    //getters setters
    

    //toString
    @Override
    public String toString() {
        return "Cuenta [saldo=" + saldo + ", numeroConsignaciones=" + numeroConsignaciones + ", numeroRetiros="
                + numeroRetiros + ", tasaAnual=" + tasaAnual + ", comisionMensual=" + comisionMensual + "]";
    }


    
}
