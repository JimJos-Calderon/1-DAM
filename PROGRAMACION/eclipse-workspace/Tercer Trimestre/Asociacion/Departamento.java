package Asociacion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class Departamento {
    String nombre;

    private ArrayList<Municipio> municipios;

    // asociación --> antes de construir ya tengo que tener la COLECCION
    public Departamento(String nombre, ArrayList<Municipio> municipios) {
        this.nombre = nombre;
        this.municipios = municipios;
    }

    public Departamento(String nombre) {
        this.nombre = nombre;
        this.municipios = cargarMocos();
    }

    public ArrayList<Municipio> cargarMocos() {
        List<Municipio> municipios = new ArrayList<>();

        municipios.add(new Municipio("A Cañiza", 5180, 13.5, 352));
        municipios.add(new Municipio("A Estrada", 20437, 13.0, 289));
        municipios.add(new Municipio("A Guarda", 10046, 15.2, 28));
        municipios.add(new Municipio("A Illa de Arousa", 4922, 15.0, 9));
        municipios.add(new Municipio("Agolada", 2503, 12.8, 546));
        municipios.add(new Municipio("Arbo", 2734, 14.0, 160));
        municipios.add(new Municipio("Baiona", 12109, 15.1, 35));
        municipios.add(new Municipio("Barro", 3642, 13.5, 150));
        municipios.add(new Municipio("Bueu", 12085, 14.8, 10));
        municipios.add(new Municipio("Caldas de Reis", 9852, 14.2, 25));
        municipios.add(new Municipio("Cambados", 13871, 14.9, 8));
        municipios.add(new Municipio("Campo Lameiro", 1826, 13.2, 400));
        municipios.add(new Municipio("Cangas", 26486, 15.2, 9));
        municipios.add(new Municipio("A Capela", 1316, 13.0, 300));
        municipios.add(new Municipio("Catoira", 3374, 14.0, 50));
        municipios.add(new Municipio("Cerdedo-Cotobade", 6053, 13.5, 450));
        municipios.add(new Municipio("Covelo", 2587, 12.5, 600));
        municipios.add(new Municipio("Crecente", 2031, 14.0, 180));
        municipios.add(new Municipio("Cuntis", 4843, 13.8, 100));
        municipios.add(new Municipio("Dozón", 1118, 12.5, 650));
        municipios.add(new Municipio("Forcarei", 3475, 12.8, 600));
        municipios.add(new Municipio("Fornelos de Montes", 1667, 12.7, 700));
        municipios.add(new Municipio("Gondomar", 14721, 14.5, 15));
        municipios.add(new Municipio("O Grove", 11045, 15.0, 10));
        municipios.add(new Municipio("Lalín", 20445, 12.5, 541));
        municipios.add(new Municipio("A Lama", 2587, 12.3, 700));
        municipios.add(new Municipio("Marín", 24197, 14.2, 15));
        municipios.add(new Municipio("Meaño", 5402, 14.5, 50));
        municipios.add(new Municipio("Meis", 4843, 14.3, 100));
        municipios.add(new Municipio("Moaña", 19476, 15.0, 5));
        municipios.add(new Municipio("Mondariz", 4542, 13.5, 120));
        municipios.add(new Municipio("Mondariz-Balneario", 667, 13.5, 120));
        municipios.add(new Municipio("Moraña", 4201, 13.8, 200));
        municipios.add(new Municipio("Mos", 15353, 14.0, 80));
        municipios.add(new Municipio("As Neves", 3952, 14.0, 150));
        municipios.add(new Municipio("Nigrán", 17821, 14.8, 25));
        municipios.add(new Municipio("Oia", 3124, 14.5, 100));
        municipios.add(new Municipio("Pazos de Borbén", 2987, 13.5, 300));
        municipios.add(new Municipio("Poio", 17081, 14.5, 25));
        municipios.add(new Municipio("Ponte Caldelas", 5632, 13.8, 200));
        municipios.add(new Municipio("Ponteareas", 23172, 14.0, 45));
        municipios.add(new Municipio("Pontecesures", 3087, 14.0, 20));
        municipios.add(new Municipio("Pontevedra", 83029, 14.5, 20));
        municipios.add(new Municipio("O Porriño", 20290, 14.2, 50));
        municipios.add(new Municipio("Portas", 2954, 14.0, 80));
        municipios.add(new Municipio("Redondela", 29214, 14.3, 17));
        municipios.add(new Municipio("Ribadumia", 5167, 14.5, 50));
        municipios.add(new Municipio("Rodeiro", 2587, 12.0, 700));
        municipios.add(new Municipio("O Rosal", 6321, 15.0, 30));
        municipios.add(new Municipio("Salceda de Caselas", 9254, 14.0, 60));
        municipios.add(new Municipio("Salvaterra de Miño", 9987, 14.2, 40));
        municipios.add(new Municipio("Sanxenxo", 17613, 14.8, 10));
        municipios.add(new Municipio("Silleda", 8962, 12.8, 500));
        municipios.add(new Municipio("Soutomaior", 7472, 13.8, 150));
        municipios.add(new Municipio("Tomiño", 13841, 15.0, 35));
        municipios.add(new Municipio("Tui", 17019, 14.0, 44));
        municipios.add(new Municipio("Valga", 5932, 13.8, 80));
        municipios.add(new Municipio("Vigo", 293837, 15.0, 28));
        municipios.add(new Municipio("Vila de Cruces", 5412, 12.5, 550));
        municipios.add(new Municipio("Vilaboa", 3421, 13.5, 120));
        return (ArrayList<Municipio>) municipios;
    }

    // preparar un mock de datos --> tener algunos municipios ya preparados

    public String getNombre() {
        return nombre;
    }

    private void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void agregarMunicipio(Municipio municipio) {
        municipios.add(municipio);
    }

    public void eliminarMunicipio(String nombre) {
        Municipio municipio;
        for (int i = 0; i < municipios.size(); i++) {
            municipio = (Municipio) municipios.get(i);

            if (nombre.equals(municipio.getNombre())) {
                municipios.remove(municipio);
                break;
            }
        }
    }

    public void buscarMunicipio(String nombre) {
        Municipio municipio;
        boolean encontrado = false;
        for (int i = 0; i < municipios.size(); i++) {

            municipio = (Municipio) municipios.get(i);

            if (nombre.equals(municipio.getNombre())) {
                municipio.imprimir();
                encontrado = true;
                break;
            }

        }

        if (!encontrado) {
            System.out.println("Municipio no encontrado.");
        }

    }

    // public void buscarMunicipioConPoblaciónMayor(int poblacion) {
    // Municipio municipio;
    // boolean encontroMunicipios = false;
    // for (int i = 0; i < municipios.size(); i++) {
    // municipio = (Municipio) municipios.get(i);

    // if (municipio.getPoblación() >= poblacion) {
    // System.out.println(municipio.getNombre());
    // encontroMunicipios = true;
    // }
    // }

    // if (!encontroMunicipios) {
    // System.out.println("No existen municipios con esta población");
    // }
    // }

    public void listarPoblacionesConMasPob(int poblacion) {
        List<Municipio> encontrados = municipios.stream()
                .filter(m -> m.getPoblacion() >= poblacion)
                .collect(Collectors.toList());

        if (encontrados.isEmpty()) {
            System.out.println("No existen municipios con esta población");
        } else {
            encontrados.forEach(m -> System.out.println(m.getNombre()));
        }
    }

    public int calcularCensoPoblacionDepartamento() {
        Municipio municipio;
        int totalCenso = 0;
        for (int i = 0; i < municipios.size(); i++) {
            municipio = (Municipio) municipios.get(i);
            totalCenso += municipio.getPoblacion();
        }
        return totalCenso;
    }
    public void buscarMunicipioConPoblacionMayor(int poblacion) {
    boolean encontroMunicipios = false;
    
    for (Municipio municipio : municipios) {
        if (municipio.getPoblacion() > poblacion) {
            municipio.imprimir();
            System.out.println("----------------------");
            encontroMunicipios = true;
        }
    }

    if (!encontroMunicipios) {
        System.out.println("No existen municipios con población mayor a " + poblacion);
    }
}

    public void listaTodo() {
        for (Iterator iterator = municipios.iterator(); iterator.hasNext();) {
            Municipio municipio = (Municipio) iterator.next();
            System.out.println("nombre = " + municipio.getNombre() + municipio.getPoblacion());
        }
    }
}