package Sw2;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 * Esta clase denominada VentanaPrincipal define una interfaz gráfica
 * que permitirá crear un array de notas. Luego, se puede calcular el
 * promedio de notas, la desviación, la nota mayor y la nota menor del array.
 * 
 * @version 1.2/2020
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    // Un contenedor de elementos gráficos
    private Container contenedor;

    // Etiquetas estáticas de cada nota
    private JLabel nota1, nota2, nota3, nota4, nota5, promedio, desviacion, mayor, menor;

    // Campos de ingreso de cada nota
    private JTextField campoNota1, campoNota2, campoNota3, campoNota4, campoNota5;

    // Botones para realizar cálculos y para borrar las notas
    private JButton calcular, limpiar;

    /**
     * Constructor de la clase VentanaPrincipal
     */
    public VentanaPrincipal() {
        inicio();
        setTitle("Notas"); // Establece el título de la ventana
        setSize(280, 380); // Establece el tamaño de la ventana
        setLocationRelativeTo(null); // Centrar ventana en pantalla
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false); // No redimensionable
    }

    /**
     * Método que crea la ventana con sus diferentes componentes gráficos
     */
    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        // Nota 1
        nota1 = new JLabel("Nota 1:");
        nota1.setBounds(20, 20, 135, 23);
        campoNota1 = new JTextField();
        campoNota1.setBounds(105, 20, 135, 23);

        // Nota 2
        nota2 = new JLabel("Nota 2:");
        nota2.setBounds(20, 50, 135, 23);
        campoNota2 = new JTextField();
        campoNota2.setBounds(105, 50, 135, 23);

        // Nota 3
        nota3 = new JLabel("Nota 3:");
        nota3.setBounds(20, 80, 135, 23);
        campoNota3 = new JTextField();
        campoNota3.setBounds(105, 80, 135, 23);

        // Nota 4
        nota4 = new JLabel("Nota 4:");
        nota4.setBounds(20, 110, 135, 23);
        campoNota4 = new JTextField();
        campoNota4.setBounds(105, 110, 135, 23);

        // Nota 5
        nota5 = new JLabel("Nota 5:");
        nota5.setBounds(20, 140, 135, 23);
        campoNota5 = new JTextField();
        campoNota5.setBounds(105, 140, 135, 23);

        // Botón Calcular
        calcular = new JButton("Calcular");
        calcular.setBounds(20, 170, 100, 23);
        calcular.addActionListener(this);

        // Botón Limpiar
        limpiar = new JButton("Limpiar");
        limpiar.setBounds(125, 170, 100, 23);
        limpiar.addActionListener(this);

        // Etiquetas de resultados
        promedio = new JLabel("Promedio = ");
        promedio.setBounds(20, 210, 200, 23);

        desviacion = new JLabel("Desviación = ");
        desviacion.setBounds(20, 240, 200, 23);

        mayor = new JLabel("Nota mayor = ");
        mayor.setBounds(20, 270, 200, 23);

        menor = new JLabel("Nota menor = ");
        menor.setBounds(20, 300, 200, 23);

        // Agregar componentes al contenedor
        contenedor.add(nota1);
        contenedor.add(campoNota1);
        contenedor.add(nota2);
        contenedor.add(campoNota2);
        contenedor.add(nota3);
        contenedor.add(campoNota3);
        contenedor.add(nota4);
        contenedor.add(campoNota4);
        contenedor.add(nota5);
        contenedor.add(campoNota5);
        contenedor.add(calcular);
        contenedor.add(limpiar);
        contenedor.add(promedio);
        contenedor.add(desviacion);
        contenedor.add(mayor);
        contenedor.add(menor);
    }

    /**
     * Método que gestiona los eventos generados en la ventana principal
     */
    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == calcular) {
            Notas notas = new Notas();

            try {
                // Obtener y añadir notas al ArrayList
                notas.listaNotas.add(Double.parseDouble(campoNota1.getText()));
                notas.listaNotas.add(Double.parseDouble(campoNota2.getText()));
                notas.listaNotas.add(Double.parseDouble(campoNota3.getText()));
                notas.listaNotas.add(Double.parseDouble(campoNota4.getText()));
                notas.listaNotas.add(Double.parseDouble(campoNota5.getText()));

                double prom = notas.calcularPromedio();
                double desv = notas.calcularDesviacion();
                // Mostrar resultados
                promedio.setText("Promedio = " + String.format("%.2f", prom));
                desviacion.setText("Desviación = " + String.format("%.2f", desv));
                mayor.setText("Nota mayor = " + String.format("%.2f", notas.calcularMayor()));
                menor.setText("Nota menor = " + String.format("%.2f", notas.calcularMenor()));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa solo números válidos.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } else if (evento.getSource() == limpiar) {
            campoNota1.setText("");
            campoNota2.setText("");
            campoNota3.setText("");
            campoNota4.setText("");
            campoNota5.setText("");
            promedio.setText("Promedio = ");
            desviacion.setText("Desviación = ");
            mayor.setText("Nota mayor = ");
            menor.setText("Nota menor = ");
        }
    }

    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}
