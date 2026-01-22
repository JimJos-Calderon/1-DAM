public class Persona {
    // atributos
    private String nombre;
    private String apellidos;
    private String dni;
    private int ano;
    
    // constructo por defecto
    Persona(){
        this.nombre="";
        this.apellidos="";
        this.dni="";
        this.ano=0;
        }// fin constructor
    //constructor con todos los parametros
    public Persona(String nombre, String apellidos, String dni, int ano) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.ano = ano;
    }// fin constructor con todos los parametros

    //metodos getters y setters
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
    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }
    //fin getters y setters
    // To String
    @Override
    public String toString() {
        return "Persona [nombre=" + nombre + ", apellidos=" + apellidos + ", dni=" + dni + ", ano=" + ano + "]";
    }//Fin to string
    





}// fin Class
