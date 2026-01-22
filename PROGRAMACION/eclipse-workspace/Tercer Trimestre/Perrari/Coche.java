package Perrari;

public class Coche {
    Motor motor;
    Chasis chasis;
    Llanta[] llantas;
    Carroceria carroceria;

    public Motor creaMotor(int volumen) {
        return new Motor(volumen);
    }

    public Chasis creaChasis(tipoChasis claseChasis) {
        return new Chasis(claseChasis);
    }

    public Carroceria creaCarroceria(String color, tipoCarroceria claseCarroceria) {
        return new Carroceria(claseCarroceria, color);
    }

    public Llanta[] crearLlantas(String marca, int diametro, int altura,int anchura){
        Llanta[] llan = new Llanta[4];
        for (int i = 0; i < llan.length; i++) {
            llan[i] = new Llanta(marca, diametro, altura, anchura);
        }
        return llan;
    }

    public Coche(Motor mot, Chasis cha, Carroceria car, Llanta[] llan){
        this.motor=mot;
        this.chasis=cha;
        this.carroceria=car;
        this.llantas=llan;

    }

    public Coche(int volumen, tipoChasis claseChasis, String color, tipoCarroceria claseCarroceria, String marca,
            int diametro, int altura, int anchura) {
        motor = new Motor(volumen);
        chasis = new Chasis(claseChasis);
        llantas = new Llanta[4];
        for (int i = 0; i < llantas.length; i++) {
            llantas[i] = new Llanta(marca, diametro, altura, anchura);
        }
        carroceria = new Carroceria(claseCarroceria, color);

    }

    void imprimir() {
        System.out.println("Datos del Carro");
        System.out.println("Motor - Cilindros = " + motor.getVolumen());
        System.out.println("Chasis - Tipo = " + chasis.getTipo());
        System.out.println("Carroceria - Tipo = " + carroceria.getTipo() + " Color = " + carroceria.getColor());
        System.out.println("Llantas - Cantidad = " + llantas.length);
        for (int i = 0; i < llantas.length; i++) {
            llantas[i].imprimir();
        }
    }

}
