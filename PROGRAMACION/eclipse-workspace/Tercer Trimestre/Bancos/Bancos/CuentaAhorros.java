package Bancos;
public class CuentaAhorros extends Cuenta {

    // atributos, los 5 de sus superclase
    // atributo que identifica si una cuenta esta activa
    // lo esta si su saldo es superior a 10000
    private boolean activa;

    // constructor
    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);

        activa = (saldo < 10000) ? false : true;

    }

    // constructor completo
    public CuentaAhorros(float saldo, int numeroConsignaciones, int numeroRetiros, float tasaAnual,
            float comisionMensual, boolean activa) {
        super(saldo, numeroConsignaciones, numeroRetiros, tasaAnual, comisionMensual);
        this.activa = activa;
    }

    // metodos SOBREESCRITOS??
    @Override
    public void retirar(float cantidad) {
        if (activa) { // si la cuenta esta activa, se puede retirar dinero
            super.retirar(cantidad); // invoca al metodo retirar de la clase padre
        }
    }

    @Override
    public void consignar(float cantidad) {
        if (activa) {
            super.consignar(cantidad);
        }
    }

    @Override
    public void extractoMensual() {
        /* Si la cantidad de retiro es superior a cuatro,
         * se genera una comision mensual
         */
        if (numeroRetiros > 4) {
            comisionMensual += (numeroRetiros - 4) * 1000;
        }
        super.extractoMensual(); // Invoca al metodo de la clase padre
        /* Si el saldo actualizado de la cuenta es menor a 10000,
         * la cuenta no  se activa
         */
        if (saldo<10000) {
            activa=false;
        }
    }

    @Override
    public String toString() {
        return "CuentaAhorros [saldo=" + saldo + ", numeroConsignaciones=" + numeroConsignaciones + ", numeroRetiros="
                + numeroRetiros + ", tasaAnual=" + tasaAnual + ", comisionMensual=" + comisionMensual + ", activa="
                + activa + "]";
    }

    
    // metodos nuevos??--> no hhay pero podria haberlos
    

}
