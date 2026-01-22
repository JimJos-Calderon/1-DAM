package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_5A;

public class Entrenador extends SeleccionFutbol {
    private int idFederacion;

    public Entrenador(int id, String nombre, String apellidos, int edad, int idFederacion) {
        super(id, nombre, apellidos, edad);
        this.idFederacion = idFederacion;
    }

    public int getIdFederacion() {
        return idFederacion;
    }

    public void setIdFederacion(int idFederacion) {
        this.idFederacion = idFederacion;
    }

    @Override
    public void entrenamiento() {
        System.out.println("Dirige un entrenamiento (Clase Entrenador)");
    }

    @Override
    public void partidoFutbol() {
        System.out.println("Dirige un partido (Clase Entrenador)");
    }

    public void planificarEntrenamiento() {
        System.out.println("Planificar un Entrenamiento");
    }

    public void prepararTactica() {
        System.out.println("Prepara tactica del partido");
    }

    @Override
    public String aumentar(double cuanto) {
       int multa=1000;
       System.out.println("la multa por llegar tarde es de: " +multa);
        return super.aumentar(cuanto);
    }
    

    @Override
    public String disminuir(double cuanto) {
        return super.disminuir(cuanto);
    }

    
    
}
