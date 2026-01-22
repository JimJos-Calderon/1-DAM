public class PersonaPr {
    //atributos
private String nombre;
private String apellidos;
private String dni;
private int ano;
private String pais;
private char genero;

// constructo por defecto
PersonaPr(){
    this.nombre="";
    this.apellidos="";
    this.dni="";
    this.ano=0;
    this.pais="";
    this.genero=' ';
    }// fin constructor
//constructor con todos los parametros
public PersonaPr(String nombre, String apellidos, String dni, int ano, String pais, char genero) {
    this.nombre = nombre;
    this.apellidos = apellidos;
    this.dni = dni;
    this.ano = ano;
    this.pais = pais;
    this.genero= genero;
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
public String getPais() {
    return pais;
}
public void setPais(String pais) {
    this.pais = pais;
}
public char getGenero() {
    return genero;
}
public void setGenero(char genero) {
    this.genero = genero;
}
//fin getters y setters
// To String
@Override
public String toString() {
    return "PersonaPr [nombre=" + nombre + ", apellidos=" + apellidos + ", dni=" + dni + ", ano=" + ano + ", pais="
            + pais + ", genero=" + genero + "]";
}//fin toString
}//Fin class
