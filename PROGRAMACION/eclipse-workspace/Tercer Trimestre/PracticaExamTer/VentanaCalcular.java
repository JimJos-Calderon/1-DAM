package PracticaExamTer;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class VentanaCalcular extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel pies, pulgadas, total;
    private JTextField campoPies, campoPulgadas;
    private JButton calcular;

    public VentanaCalcular() {
        inicio();
        setTitle("Conversor");
        setSize(320, 210);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        pies = new JLabel();
        pies.setText("Pies:");
        pies.setBounds(20, 20, 135, 23);

        campoPies = new JTextField();
        campoPies.setBounds(100, 20, 135, 23);

        pulgadas = new JLabel();
        pulgadas.setText("Pulgadas:");
        pulgadas.setBounds(20, 50, 135, 23);

        campoPulgadas = new JTextField();
        campoPulgadas.setBounds(100, 50, 135, 23);

        calcular = new JButton();
        calcular.setText("Calcular");
        calcular.setBounds(100, 80, 135, 23);
        calcular.addActionListener(this);

        total = new JLabel();
        total.setText("Total en cm:");
        total.setBounds(20, 110, 200, 23);

        contenedor.add(pies);
        contenedor.add(campoPies);
        contenedor.add(pulgadas);
        contenedor.add(campoPulgadas);
        contenedor.add(calcular);
        contenedor.add(total);
    }

    public void actionPerformed(ActionEvent event) {
        boolean error = false;
        int pies = 0;
        int pulgadas = 0;
        try {
            pies = Integer.parseInt(campoPies.getText());
            pulgadas = Integer.parseInt(campoPulgadas.getText());

            // Si pulgadas >= 12, convertirlas a pies
            if (pulgadas > 11) {

                // Mostrar advertencia y actualizar campos
                JOptionPane.showMessageDialog(null,
                        "no puedes poner mas de 11 pulgadas",
                        "Aviso", JOptionPane.WARNING_MESSAGE);

                campoPies.setText(String.valueOf(pies));
                campoPulgadas.setText(String.valueOf(pulgadas));
            }

            // Crear conversor y calcular
            Conversor conversor = new Conversor(30.48, 2.54);
            double centimetros = conversor.convertirACentimetros(pies, pulgadas);
            total.setText("Total en cm: " + String.format("%.2f", centimetros));

        } catch (Exception e) {
            error = true;
            JOptionPane.showMessageDialog(null, "Error: Ingresa números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}