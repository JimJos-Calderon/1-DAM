package Liga2;

public class Entrenador extends SeleccionFutbol {
    /*
     * 1.- NO NECESITO VOLVER A IMPLEMENTAR
     * 2.- DOS METODOS IMPLEMENTADOS SE HEREDAN ----> concentrar y viajar
     * 3.- tengo que escribir os dos que no se implementaron
     */
    private int idFederacion;

    public Entrenador(int id, String nombre, String apellidos, int edad, int idFed) {
        super(id, nombre, apellidos, edad);
        this.idFederacion = idFed;
    }

    public int getIdFederacion() {
        return idFederacion;
    }

    public void setIdFederacion(int idFederacion) {
        this.idFederacion = idFederacion;
    }

    @Override
    public void entrenar() {
        System.out.println("Dirige un entrenamiento (Clase Entrenador)");

    }

    @Override
    public void jugarPartido() {
        System.out.println("Dirige un Partido (Clase Entrenador)");
    }

    /* METODO PROPIO */

    public void planificarEntrenamiento() {
        System.out.println("Planificar un Entrenamiento");
    }

    /* CAMBIA EL METODO PRIMA */
    @Override
    public double primaPorGanar() {
        double calculoEnPadre=super.primaPorGanar();
        return calculoEnPadre*2.45+3000d;
    }
    
    
    /* Cambia el toString */
    @Override
    public String toString() {
        return super.toString() +"\nEntrenador [idFederacion=" + idFederacion +   "]";
    }

    
}
