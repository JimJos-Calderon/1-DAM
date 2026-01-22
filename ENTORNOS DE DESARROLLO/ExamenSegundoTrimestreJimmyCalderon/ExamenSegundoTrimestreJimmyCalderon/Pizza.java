import java.util.ArrayList;

/**
 * Copyright (c) 2025, Jimmy, All rights reserved.
 */

 /**
  * @author Jimmy Josue Calderon Andrade
  * @version 1.0
  */


class Ingrediente {
    private String nombre;
    private float precio;


    public Ingrediente(String nombre, float precio) {
        this.nombre = nombre;
        this.precio = precio;
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public float getPrecio() {
        return precio;
    }


    public void setPrecio(float precio) {
        this.precio = precio;
    }
}


/**
 * Clase Pizza
 * 
 */
public class Pizza {
    final static float PRECIO_BASE = 8; // Precio base de la pizza sin ingredientes
    private ArrayList<Ingrediente> ingredientes = new ArrayList<>();

/**
 * este metodo sirve para obtener la cantidad de ingredientes
 * @return cantidad de ingredientes
 */
    public int getCantidadIngredientes() {
        return ingredientes.size();
    }

/**
 * este metodo sirve para que nos diga cual es el costo de la pizza
 * @return devuelve el coste de la pizza
 */
    public float getCostePizza() {
        float coste = PRECIO_BASE;
        for (Ingrediente ingrediente : ingredientes) {
            coste += ingrediente.getPrecio();
        }
        return coste;
    }

    /**
     * con este metodo podemos añadir ingredientes a la pizza
     * @param ingrediente pasamos como parametro el ingrediente que se ncesite
     */

    public void addIngrediente(Ingrediente ingrediente) {
        ingredientes.add(ingrediente);
    }

    /**
     * con este metodo podemos quitar un ingrediente 
     * @param ingrediente pasamos como parametro el ingrediente que se va a quitar
     */
    public void quitarIngrediente(Ingrediente ingrediente) {
        ingredientes.remove(ingrediente);
    }

    /** 
     * con este metodo se quitan todos los ingredientes utilizando .clear()
     */
    public void quitarTodosLosIngredientes() {
        ingredientes.clear();
    }

    /**
     * @deprecated 
     * este metodo esta deprecado
     * este medoto obtiene los ingredientes en formato de texto
     * @return devuelve los ingredientes en formato de texto
     */
    @Deprecated
    public String obtenerIngredientesFormatoTexto() {
        StringBuilder resultado = new StringBuilder();
        for (Ingrediente ingrediente : ingredientes) {
            resultado.append(ingrediente.getNombre()).append("\n");
        }
        return resultado.toString();
    }

    /**
     * Aqui obtenemos los ingredientes como cadena de texto
     */
    @Override
    public String toString() {
        return obtenerIngredientesFormatoTexto();
    }
}