package Universidad;

public class Estudiante extends Persona {
    public String carrera;
    public String semestre;

    public Estudiante(String nombre, String direccion, String carrera, String semestre) {
        super(nombre, direccion);
        this.carrera = carrera;
        this.semestre = semestre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    @Override
    public String toString() {
        return "Estudiante [nombre=" + nombre + ", carrera=" + carrera + ", direccion=" + direccion + ", semestre="
                + semestre + "]";
    }
    @Override
    public String vaAClases() {
        return super.vaAClases()+" y las recibo";
    }

}
