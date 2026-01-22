package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_4A;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Equipo implements Comparable {
    private String nombre;
    private double totalTiempo; /* Atributo que define el tiempo total obtenido por el equipo */
    private String pais;
    ArrayList<Ciclista> listaCiclistas; /* Atributo que define un vector de objetos ciclista */

    /* Constructor */
    public Equipo(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        totalTiempo = 0;
        /* Se crea el vector de ciclistas que conforman el equipo */
        listaCiclistas = new ArrayList<Ciclista>();
    }

    /* Getters y Setters */

    public ArrayList<Ciclista> getListaCiclistas() {
        return listaCiclistas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public double getTotalTiempo() {
        return totalTiempo;
    }

    /* metodos */
    void annadirCiclista(Ciclista ciclista) {
        listaCiclistas.add(ciclista);
    }
    /* Ordenamos por tiempo */

    public void ordenarTiempo() {
        Collections.sort(listaCiclistas);
    }

    /* quitar???? modificar???? */
    void listarEquipo() {
        for (Ciclista c : getListaCiclistas()) {
            System.out.println(c);
        }
    }

    void buscarCiclista() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nombre del ciclista: ");
        String nombreCiclista = sc.next();
        /* Se recorre el Array de ciclista */
        for (int i = 0; i < listaCiclistas.size(); i++) {
            /* Se obtiene un elemento del vector */
            Ciclista c = (Ciclista) listaCiclistas.get(i);
            /* Si el nombre ingresado se encuentra */
            if (c.getNombre().equals(nombreCiclista)) {
                System.out.println("Encontrado---->");
                System.out.println(c.getNombre());
            }
        }
    }

    /* Metodo que calcula el tiempo total de un equipo acumulado */
    void calcularTotalTiempo() {
        for (Ciclista c : getListaCiclistas()) {
            totalTiempo += c.getTiempoAcumulado();
        }
    }

    @Override
    public String toString() {
        return "Equipo [nombre=" + nombre + ", totalTiempo=" + totalTiempo + ", pais=" + pais + "]";
    }

    @Override
    public int compareTo(Object o) {
        Equipo e = (Equipo) o;
        return (int) (this.getTotalTiempo() - e.getTotalTiempo());
    }

    public void setTotalTiempo(double totalTiempo) {
        this.totalTiempo = totalTiempo;
    }

}
