package listas;

import java.util.Objects;
//implements Comparable <Gato>
public class Gato {
    private String nombre;
    private String color;
    private String raza;

    public Gato(String nombre, String color, String raza) {
        this.nombre = nombre;
        this.color = color;
        this.raza = raza;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Gato otroGato = (Gato) obj;
        return nombre.equals(otroGato.nombre);
    }

    // @Override
    // public int compareTo(Gato otroGato) {
    // return this.nombre.compareTo(otroGato.nombre);
    // }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, color, raza);
    }

    @Override
    public String toString() {
        return "Gato [nombre=" + nombre + ", color=" + color + ", raza=" + raza + "]";
    }

}
