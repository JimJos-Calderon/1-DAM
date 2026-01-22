public class Propuesto11 {
    // 11. El restaurante mejicano de Israel cuya especialidad son las papas con
    // chocos nos pide
    // diseñar un método con el que se pueda saber cuántos clientes pueden atender
    // con la materia prima que tienen en el
    // almacén. El método recibe la cantidad de papas y chocos en kilos y devuelve
    // el número de clientes que puede atender
    // el restaurante teniendo en cuenta que por cada tres personas, Israel utiliza
    // un kilo de papas y medio de chocos.

    // atributos

    // private double papas;
    // private double chocos;

    public static int dimeClientes(double p, double c) {

        int num = 0;

        while (p >= 1 && c >= 0.5) {

            num += 3;

            p -= 1;

            c -= 0.5;

        }

        return num;

    }

    public static void main(String[] args) {

        System.out.println(+dimeClientes(3, 3));
    }

}
