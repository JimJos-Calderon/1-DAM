package Pagos;

import java.util.ArrayList;

public class ListaEmpleados {

    public ArrayList<Empleado> lista;
    public double totalNomina = 0;

    public ListaEmpleados() {
        lista = new ArrayList<Empleado>();
    }

    public void agregarEmpleado(Empleado a) {
        lista.add(a);
    }

    public double calcularTotalNomina() {
        for (int i = 0; i < lista.size(); i++) {
            // Obtiene un elemento de la lista de empleados
            Empleado e = (Empleado) lista.get(i);
            // Calcula el salario de un empleado y lo totaliza
            totalNomina = totalNomina + e.calcularNomina();
        }
        return totalNomina;
    }

    public String[][] obtenerMatriz() {
        String datos[][] = new String[lista.size()][3]; // Se crea la matriz
        for (int i = 0; i < lista.size(); i++) { // Recorre el vector de empleados
            // Obtiene un elemento de la lista de empleados
            Empleado e = (Empleado) lista.get(i);
            datos[i][0] = e.getNombre();

            datos[i][1] = e.getApellidos();

            datos[i][2] = Double.toString(e.calcularNomina());
            // Va acumulando el total de nómina mensual de la empresa
            totalNomina +=  e.calcularNomina();
        }
        return datos;
    }

    public String convertirTexto() {
        String texto = "";
        for (int i = 0; i < lista.size(); i++) { // Recorre el vector de empleados
            // Obtiene un elemento de la lista de empleados
            Empleado e = (Empleado) lista.get(i);
            // Concatena en una variable String los datos de un empleado
            texto = texto + "Nombre = " + e.getNombre() + "\n" +
                    "Apellidos = " + e.getApellidos() + "\n" + "Cargo = " +
                    e.getCargo() + "\n" + "Género = " + e.getGenero() + "\n" +
                    "Salario = $" + e.getSalarioDia() + "\n"
                    + "Días trabajados= " + e.getDiasTrabajados() + "\n"
                    + "Otros ingresos =$" + e.getOtrosIngresos() + "\n"
                    + "Pagos saludo = $" + e.getPagosSalud() + "\n"
                    + "Aportes pensiones = $" + e.getAportePensiones() + "\n---------\n";

        }
        // Concatena en una variable String el total de la nómina
        texto += "Total nómina = $" + String.format("%.2f",
                calcularTotalNomina());
        return texto;
    }
}