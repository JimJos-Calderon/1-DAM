package Universidad;

public class ProfesorTitular extends Profesor {

    private String asignatura;

    public ProfesorTitular(String nombre, String direccion, String departamento, String categoria, String asignatura) {
        super(nombre, direccion, departamento, categoria);
        this.asignatura = asignatura;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    @Override
    public String vaAClases() {
        return super.vaAClases()+" , ademas soy profesor de  "+this.getAsignatura()+" en "+ this.getDepartamento();
    }

    @Override
    public String toString() {
        return "Es un profesor titular";
    }
    

}
