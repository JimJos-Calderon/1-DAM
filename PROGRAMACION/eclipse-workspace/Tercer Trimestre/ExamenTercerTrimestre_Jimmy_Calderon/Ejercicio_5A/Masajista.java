package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_5A;

public class Masajista extends SeleccionFutbol {

    private String titulacion;
    private int aniosExperiencia;

    public Masajista(int id, String nombre, String apellidos, int edad, String titulacion, int aniosExperiencia) {
        super(id, nombre, apellidos, edad);
        this.titulacion = titulacion;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getTitulacion() {
        return titulacion;
    }

    public void setTitulacion(String titulacion) {
        this.titulacion = titulacion;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }


    @Override
    public void entrenamiento(){
        System.out.println("Da asistencia en el entrenamiento (Clase Masajista)");
    }

    @Override
    public void partidoFutbol(){
        System.out.println("Dormita en el partido de Futbol (Clase Masajista)");
    }

    public void darMasaje(){
        System.out.println("Da un masaje");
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
