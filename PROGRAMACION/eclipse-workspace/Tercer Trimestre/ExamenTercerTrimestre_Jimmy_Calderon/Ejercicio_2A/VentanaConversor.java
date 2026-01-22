package ExamenTercerTrimestre_Jimmy_Calderon.Ejercicio_2A;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class VentanaConversor extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel dinero, total;
    private JTextField campoDinero;
    private JButton aDolares, aEuros;

    public VentanaConversor() {
        inicio();
        setTitle("Conversor");
        setSize(320, 210);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        dinero = new JLabel();
        dinero.setText("Dinero:");
        dinero.setBounds(20, 20, 135, 23);

        campoDinero = new JTextField();
        campoDinero.setBounds(100, 20, 135, 23);

        aDolares = new JButton();
        aDolares.setText("A dolares");
        aDolares.setBounds(50, 80, 100, 23);
        aDolares.addActionListener(this);
        aEuros = new JButton();
        aEuros.setText("A euros");
        aEuros.setBounds(150, 80, 100, 23);
        aEuros.addActionListener(this);

        total = new JLabel();
        total.setText("Cambio:");
        total.setBounds(20, 110, 200, 23);

        contenedor.add(dinero);
        contenedor.add(campoDinero);
        contenedor.add(aDolares);
        contenedor.add(aEuros);
        contenedor.add(total);
    }

     
    
    public void actionPerformed(ActionEvent event) {
        boolean error = false;
        int dinero = 0;

        try {
            dinero = Integer.parseInt(campoDinero.getText());
            campoDinero.setText(String.valueOf(dinero));

            Conversor conversor = new Conversor(0.9345794392523364, 1.07);

            if (event.getSource() == aDolares) {
                double resultado = conversor.convertirADolares(dinero);
                total.setText("Total en dolares: " + String.format("%.2f", resultado));
            } else if (event.getSource() == aEuros) {
                double resultado = conversor.convertirAEuros(dinero);
                total.setText("Total en euros: " + String.format("%.2f", resultado));
            }

        } catch (Exception e) {
            error = true;
            JOptionPane.showMessageDialog(null, "Error: Ingresa números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
 

}
