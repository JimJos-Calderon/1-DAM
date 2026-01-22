public class TestPropuesto9Tarea {
    public static void main(String[] args) {
    Propuesto9 Centralita=new Propuesto9(0, 0, 0, 0);
   Centralita.pillaDatos();
   Centralita.muestrameLosDatos();


   System.out.println("En aquellos tiempos hicieron una segunda lectura ");
   System.out.println(Centralita.toString());
   System.out.println("El tiempo empleado en el viaje es: \n" + Centralita.dimeTiempo() + " horas");
   System.out.println("El consumo medio es: \n" + Centralita.consumoMedio() + " en litros a los cien KMs");
   System.out.println("El consumo del viaje es: \n" + Centralita.consumoEuros() + " en Euros cada 10 KM");

    



    }
    



}
