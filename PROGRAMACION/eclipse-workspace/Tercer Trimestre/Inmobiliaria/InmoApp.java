package Inmobiliaria;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class InmoApp {
    public static void main(String[] args) {

        ArrayList<Inmueble> inmo = new ArrayList<>();

        CasaRural casaRural = new CasaRural(1, 50, "Calle1", 7, 4, 
        2,  13, 
        10);
        CasaConjuntoCerrado casaConjuntoCerrado = new CasaConjuntoCerrado(4, 100, "Calle 4",
                4, 2, 1,
                4, false, false);
        CasaIndependiente casaIndependiente = new CasaIndependiente(3, 10, "Casa3",
                5, 3, 2);
        Apartaestudio apartaEstudio = new Apartaestudio(4, 10, "Calle  4", 4, 4);
        ApartamentoFamiliar apartementoFamiliar = new ApartamentoFamiliar(5, 10, "Calle 5", 5,
                5, 5);
        LocalComercial localComercial = new LocalComercial(6, 10, "calle 6", "Eliptica");
        Oficina oficina = new Oficina(7, 10, "Calle 7", false);

        inmo.add(casaRural);
        inmo.add(casaConjuntoCerrado);
        inmo.add(casaIndependiente);
        inmo.add(apartaEstudio);
        inmo.add(apartementoFamiliar);
        inmo.add(localComercial);
        inmo.add(oficina);

        double sumaTotal = 0d;
        double comisionTotal = 0d;
        double precioPromedio = 0d;
        
        for (Inmueble i : inmo) {
            System.out.println(i.toString() + "Comisión: " + i.comision());
            sumaTotal += i.getPrecioVenta();
            comisionTotal += i.comision();
            precioPromedio = sumaTotal / inmo.size();
        }
        System.out.println("==============================");
        System.out.println("==============================");
        System.out.println("Precio total de venta: " + sumaTotal);
        System.out.println("Precio promedio del valor por metro cuadrado: " + precioPromedio);
        System.out.println("Precio total de comision: " + comisionTotal);
        System.out.println("==============================");
        System.out.println("==============================");

        FileWriter archivo = null;
        PrintWriter impresor = null;
        try {
            System.out.println("Creando fichero");
            archivo = new FileWriter("inmobiliaria_Calderon_Andrade.dat");
            impresor = new PrintWriter(archivo);
            for (Inmueble i : inmo) {
                impresor.println(i.toString() + "Comisión: " + i.comision());
            }
            impresor.println("\n =============================="
                    + "\nPrecio total de venta: " + sumaTotal
                    + "\nPrecio total de comision: " + comisionTotal + "\n ==============================");
            System.out.println("fichero creado");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (archivo != null) {
                    archivo.close();
                    System.out.println("Cerrando fichero");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

    }
}
