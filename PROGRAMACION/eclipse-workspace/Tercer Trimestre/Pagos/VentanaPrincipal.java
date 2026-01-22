package Pagos;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor; // Un contenedor de elementos gráficos
    ListaEmpleados empleados; // Un vector de empleados
    private JMenuBar barraMenu; // Una barra de menú principal
    private JMenu menuOpciones; /* Un menú de la barra de menú principal */
    private JMenuItem itemMenu1; // Un ítem de menú
    private JMenuItem itemMenu2; // Un ítem de menú
    private JMenuItem itemMenu3; // Un ítem de menú

    public VentanaPrincipal() {
        empleados = new ListaEmpleados(); // Se crea la lista de empleados
        inicio();
        setTitle("Nómina"); // Establece el título de la ventana
        setSize(280, 380); // Establece el tamaño de la ventana
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);
        barraMenu = new JMenuBar();
        menuOpciones = new JMenu("Menú");
        itemMenu1 = new JMenuItem("Agregar empleado");
        itemMenu2 = new JMenuItem("Calcular nómina");
        itemMenu3 = new JMenuItem("Guardar archivo");
        menuOpciones.add(itemMenu1);
        menuOpciones.add(itemMenu2);
        menuOpciones.add(new JSeparator());
        menuOpciones.add(itemMenu3);
        barraMenu.add(menuOpciones);
        setJMenuBar(barraMenu); // Se agrega el menú a la ventana

        itemMenu1.addActionListener(this);
        itemMenu2.addActionListener(this);
        itemMenu3.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == itemMenu1) {
            VentanaAgregarEmpleado ventanaAgregar = new VentanaAgregarEmpleado(empleados);
            ventanaAgregar.setVisible(true); // Se hace visible la ventana
        }
        if (evento.getSource() == itemMenu2) {
            // Se crea la ventana de nómina
            VentanaNomina ventanaNómina = new VentanaNomina(empleados);
            ventanaNómina.setVisible(true); // Se hace visible la ventana
        }
        if (evento.getSource() == itemMenu3) {
            JFileChooser fc = new JFileChooser();
            fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            // Es un selector de directorio
            int respuesta = fc.showOpenDialog(this);
            if (respuesta == JFileChooser.APPROVE_OPTION) {
                File directorioElegido = fc.getSelectedFile();
                String nombre = directorioElegido.getName();
                try {
                    // Convierte los datos de los empleados en texto
                    String contenido = empleados.convertirTexto();
                    // Se asigna el nombre del archivo de texto
                    File file = new File(nombre + "\\" + "nomina.txt");
                    file.createNewFile(); // Se crea el archivo de texto
                    FileWriter fw = new FileWriter(file);
                    BufferedWriter bw = new BufferedWriter(fw);
                    bw.write(contenido);
                    bw.close(); // Se cierra el archivo
                    String texto = "El archivo de la nómina Nómina.txt se ha creado en " + nombre;
                    // Mensaje de confirmación532 Ejercicios de programación orientada a objetos con
                    // Java y UML
                    JOptionPane.showMessageDialog(this, texto,
                            "Mensaje",
                            JOptionPane.INFORMATION_MESSAGE, null);
                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        }
    }
}