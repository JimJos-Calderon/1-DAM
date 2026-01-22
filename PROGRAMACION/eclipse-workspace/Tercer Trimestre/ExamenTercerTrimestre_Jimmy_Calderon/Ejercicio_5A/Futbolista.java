package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_5A;
public class Futbolista extends SeleccionFutbol {
    private int dorsal;
    private String demarcacion;

    public Futbolista(int id, String nombre, String apellidos, int edad, int dorsal, String demarcacion) {
        super(id, nombre, apellidos, edad);
        this.dorsal = dorsal;
        this.demarcacion = demarcacion;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public String getDemarcacion() {
        return demarcacion;
    }

    public void setDemarcacion(String demarcacion) {
        this.demarcacion = demarcacion;
    }

    @Override
    public void entrenamiento() {
        System.out.println("Realiza un entrenamiento (Clase Futbolista)");
    }

    @Override
    public void partidoFutbol(){
        System.out.println("Juega un Partido (Clase Futbolista)");
    }

    public void entrevista(){
        System.out.println("Da una entrevista");
    }
    @Override
    public String aumentar(double cuanto) {
       int multa=1000;
       System.out.println("la multa por llegar tarde es de: " +multa);
        return super.aumentar(cuanto);
    }

    @Override
    public String disminuir(double cuanto) {
        int menosMulta=500;
        System.out.println("La multa por buen rendimiento se reduce en: "+menosMulta);
        return super.disminuir(cuanto);
    }
     
}
