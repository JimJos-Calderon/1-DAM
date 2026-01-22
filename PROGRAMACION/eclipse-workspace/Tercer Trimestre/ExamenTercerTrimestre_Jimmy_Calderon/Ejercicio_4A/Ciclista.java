package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_4A;

import java.util.Random;

public class Ciclista implements Comparable {
    /* Atributo que define el identificador de un ciclista */
    private int id;
    // Atributo que define el nombre del ciclista
    private String nombre;
    /* Atributo que define el tiempo acumulado de un ciclista */
    protected double tiempoAcumulado = 0d;
    /* ATIBUTO POSICION DEL CICLISTA EN LA COMPETICION */
    protected int posGeneral = 0;

    /* Constructor */
    public Ciclista(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    /* Getter & Setters */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTiempoAcumulado() {
        return tiempoAcumulado;
    }

    public void setTiempoAcumulado(double tiempoAcumulado) {
        this.tiempoAcumulado = tiempoAcumulado;
    }

    /* METODO PARA ASIGNAR TIEMPO A UN CICLISTA */
    public void correr() {
        Random random = new Random();
        double t = random.nextDouble(50, 70);
        this.setTiempoAcumulado(t);
    }

    /* METODO PARA COMPARAR */
    @Override
    public int compareTo(Object o) {
        Ciclista c = (Ciclista) o;
        return (int) (Double.compare(getTiempoAcumulado(), c.getTiempoAcumulado()));
    }

    protected String imprimirTipo() {
        return "Ciclista Generico";
    }

    /*
     * Método que devuelve el puesto que ocupa un ciclista en la general de la
     * competencia
     */
    protected int getPosGeneral() {
        return this.posGeneral;
    }

    /*
     * Método que establece el puesto que ocupa un ciclista en la
     * posición general
     */
    protected void setPosGeneral(int pos) {
        this.posGeneral = pos;
    }

    /* ToString */

    @Override
    public String toString() {
        return "Ciclista [id=" + id + ", nombre=" + nombre + ", tiempoAcumulado=" + tiempoAcumulado + ", posGeneral="
                + posGeneral + "]";
    }

    protected void calcularTiempoParcial() {
        Random random = new Random();
        double t = random.nextDouble(10, 20);
        this.tiempoAcumulado+=t;

    }

}
