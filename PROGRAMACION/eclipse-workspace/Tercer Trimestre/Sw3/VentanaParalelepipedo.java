package Sw3;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class VentanaParalelepipedo extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel largo, ancho, altura, volumen, superficie;
    private JTextField campoLargo, campoAncho, campoAltura;
    private JButton calcular;

    public VentanaParalelepipedo() {
        inicio();
        setTitle("Paralelepipedo");
        setSize(320, 240);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        largo = new JLabel();
        largo.setText("Largo (cms):");
        largo.setBounds(20, 20, 135, 23);
        campoLargo = new JTextField();
        campoLargo.setBounds(120, 20, 135, 23);

        ancho = new JLabel();
        ancho.setText("Ancho (cms):");
        ancho.setBounds(20, 50, 135, 23);
        campoAncho = new JTextField();
        campoAncho.setBounds(120, 50, 135, 23);

        altura = new JLabel();
        altura.setText("Altura (cms):");
        altura.setBounds(20, 80, 135, 23);
        campoAltura = new JTextField();
        campoAltura.setBounds(120, 80, 135, 23);

        calcular = new JButton();
        calcular.setText("Calcular");
        calcular.setBounds(120, 110, 135, 23);
        calcular.addActionListener(this);

        volumen = new JLabel();
        volumen.setText("Volumen (cm3):");
        volumen.setBounds(20, 140, 200, 23);

        superficie = new JLabel();
        superficie.setText("Superficie (cm2):");
        superficie.setBounds(20, 170, 200, 23);

        contenedor.add(largo);
        contenedor.add(campoLargo);
        contenedor.add(ancho);
        contenedor.add(campoAncho);
        contenedor.add(altura);
        contenedor.add(campoAltura);
        contenedor.add(calcular);
        contenedor.add(volumen);
        contenedor.add(superficie);
    }

    public void actionPerformed(ActionEvent event) {
        boolean error = false;
        double largo = 0;
        double ancho = 0;
        double altura = 0;
        
        try {
            largo = Double.parseDouble(campoLargo.getText());
            ancho = Double.parseDouble(campoAncho.getText());
            altura = Double.parseDouble(campoAltura.getText());
            
            Paralelepipedo paralelepipedo = new Paralelepipedo(largo, ancho, altura);
            
            volumen.setText("Volumen (cm3): " + String.format("%.2f", paralelepipedo.calcularVolumen()));
            superficie.setText("Superficie (cm2): " + String.format("%.2f", paralelepipedo.calcularSuperficie()));
        } catch (Exception e) {
            error = true;
        } finally {
            if (error) {
                JOptionPane.showMessageDialog(null, "Campo nulo o error en formato de número",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}