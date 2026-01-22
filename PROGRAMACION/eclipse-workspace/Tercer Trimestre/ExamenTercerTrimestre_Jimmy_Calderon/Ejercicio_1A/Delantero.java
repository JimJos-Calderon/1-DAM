package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_1A;

public class Delantero extends Jugador {
    private int golesMetidos;
    private int penaltisFallados;

    public Delantero(String n, String d, int p, int g, int a, int r, int golesMetidos, int penaltisFallados) {
        super(n, d, p, g, a, r);
        this.golesMetidos = golesMetidos;
        this.penaltisFallados = penaltisFallados;
    }

    public Delantero() {
        this("sin nombre", "sin demarcacion", 0, 0, 0, 0, 0, 0);
    }

    public int getGolesMetidos() {
        return golesMetidos;
    }

    public void setGolesMetidos(int golesMetidos) {
        this.golesMetidos = golesMetidos;
    }

    public int getPenaltisFallados() {
        return penaltisFallados;
    }

    public void setPenaltisFallados(int penaltisFallados) {
        this.penaltisFallados = penaltisFallados;
    }

    @Override
    public void imprimir() {
                 super.imprimir();
        System.out.println("Goles Metidos: " + golesMetidos);   
        System.out.println("Penaltis Fallados: " + penaltisFallados);
    }

    @Override
    public String toString() {
         
        return super.toString()+
                " Delantero [golesMetidos=" + golesMetidos + ", penaltisFallados=" + penaltisFallados + "]";
    }

    

    

}
