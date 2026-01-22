package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_5A;

public abstract class SeleccionFutbol implements Sanciones {
    protected int id;
    protected String nombre;
    protected String apellidos;
    protected int edad;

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

    public void viajar() {
        System.out.println("Viajar (Clase Padre)");
    }

    public void concentrarse() {
        System.out.println("Concentrarse (Clase Padre)");
    }

    public abstract void entrenamiento();

    public abstract void partidoFutbol();

    @Override
    public String toString() {
        return "SeleccionFutbol [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + ", edad=" + edad + "]";
    }
    @Override
    public String aumentar(double cuanto) {
        
        return "la multa es de 1000" ;
    }
    @Override
    public String disminuir(double cuanto) {
         
        return "La multa diminuye por buen comportamiento";
    }
}
