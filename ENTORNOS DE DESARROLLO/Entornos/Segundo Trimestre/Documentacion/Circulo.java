/*
 * Copyright (c) 2025, JimJos. All right reverse
 */
/**
 * Modela un circulo en el espacio de 2D
 * 
 * @author JimJos
 * @version 1.0
 * @see https://es.wikipedia.org/wiki/C%C3%ADrculo
 */
public class Circulo {
    /**
     * Define el radio del circulo en cm
     */
    float r;
    /**
     * Define el diametro del circulo en cm
     * 
     * @deprecated Usa mejor el método getDiametro
     */
    float d;

    /**
     * Define las coordenadas de posicion del circulo
     */
    float x, y;

    /**
     * Establece el color de relleno del circulo, los valores posibles son red, blue
     * y green
     */
    String color;

    /**
     * Define el constructor por defecto del circulo. Establece los valores
     * iniciales
     */
    public Circulo() {
        this.r = 10;
        this.x = this.y = 0;
        this.color = "blue";
    }

    /**
     * Calcula el valor de la superficie del circulo en M2
     * 
     * @return Devuelve la superficie en m2
     */
    public float getArea() {
        return this.r * this.r * 3.14f;
    }

    /**
     * Calcula el valor del perimetro en m
     * 
     * @return Devuelve el valor en metros
     */
    public float getPerimetro() {
        return 2 * 3.14f * this.r;
    }

    public float getDiametro() {
        return this.r * 2;
    }
    /**
     * Calcula si un punto está dentro del circulo
     * @param x coordenada x del punto a calcular
     * @param y coordenada y del punto a calcular
     * @return un booleano true si el punto esta dentro del circulo 
     */
    public boolean estaDentro(float x, float y) {
        // TODO falta por implementar
        return true;
    }

}
