package Liga2;

public abstract class SeleccionFutbol implements IntegranteSeleccionFutbol {
    protected int id;
    protected String nombre;
    protected String apellidos;
    protected int edad;

    public SeleccionFutbol() {
    }

    public SeleccionFutbol(int id, String nombre, String apellidos, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }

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

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    /* METODOS??? */
    /*
     * Como la clase es abstracta no necesito implementar (escribrir) los cuatro
     * metodos de la interfaz.
     * Pero si quiero puedo poner 2
     */
    public void concentrarse() {
        System.out.println("Concentrarse (Clase Padre)");
    }

    public void viajar() {
        System.out.println("Viajar (Clase Padre)");
    }

    /* Metodo por herencia */
    public double primaPorGanar(){
        return Math.random()*1000;
    }

    @Override
    public String toString() {
        return "\nSeleccionFutbol [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + ", edad=" + edad + "]";
    }


    
    /*
     * public void entrenar() {
     * System.out.println("Entrenar (Clase Padre)");
     * }
     * 
     * public void jugarPartido() {
     * System.out.println("Asiste al Partido de Fútbol (Clase Padre)");
     * }
     */
}
