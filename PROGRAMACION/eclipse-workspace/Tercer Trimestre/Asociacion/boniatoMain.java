package Asociacion;

public class boniatoMain {
    public static void main(String[] args) {

        Departamento departamento = new Departamento("pontevedra");

        System.out.println("El censo del Departamento de " + departamento.getNombre() + " es = "
                + departamento.calcularCensoPoblacionDepartamento());
       
                System.out.println("Municipios con poblacion mayor a 50.000");
        departamento.buscarMunicipioConPoblacionMayor(50000);

        System.out.println("Busqueda del municipio de Cangas");
        departamento.buscarMunicipio("Cangas");
    }
}
