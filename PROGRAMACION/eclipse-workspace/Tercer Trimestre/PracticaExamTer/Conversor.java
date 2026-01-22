package PracticaExamTer;
 
public class Conversor {
 
    public double pieACm = 30.48;
    public  double pulgaACm = 2.54;
    
     
    public double convertirACentimetros(int pies, int pulgadas) {
        return (pies * pieACm) + (pulgadas * pulgaACm);
    }


    public Conversor(double pieACm, double pulgaACm) {
        this.pieACm = pieACm;
        this.pulgaACm = pulgaACm;
    }


    public double getPieACm() {
        return pieACm;
    }


    public void setPieACm(double pieACm) {
        this.pieACm = pieACm;
    }


    public double getPulgaACm() {
        return pulgaACm;
    }


    public void setPulgaACm(double pulgaACm) {
        this.pulgaACm = pulgaACm;
    }
    
    
    
}
