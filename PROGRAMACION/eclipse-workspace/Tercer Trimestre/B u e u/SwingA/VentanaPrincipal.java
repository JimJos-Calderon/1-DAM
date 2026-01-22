package SwingA;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

//interfaz crear IVA




public class VentanaPrincipal extends JFrame implements ActionListener {
// Un contenedor de elementos gráficos
	private Container contenedor;

	private JLabel pies, pulgadas, cm;
// Campos de texto a ingresar
	private JTextField campoPies, campoPulgadas;
// Botón para realizar los cálculos numéricos
	private JButton calcular;

	/* Constructor de la clase Ventanapiramide */
	public VentanaPrincipal() {
		inicio();
		setTitle("Pasar de Pies y Pulgadas a Cm");
		setSize(320, 240);
		setLocationRelativeTo(null);
		setResizable(false);
	}

	private void inicio() {
		contenedor = getContentPane();
		contenedor.setLayout(null);
		pies = new JLabel();
		pies.setText("Pies");

		pies.setBounds(20, 20, 135, 23);
		campoPies = new JTextField();

		campoPies.setBounds(120, 20, 135, 23);

		pulgadas = new JLabel();
		pulgadas.setText("Pulgadas ");
		// Establece la posición de la etiqueta de la libras
		pulgadas.setBounds(20, 50, 135, 23);
		campoPulgadas = new JTextField();
		/* Establece la posición del campo de texto de las libras */
		campoPulgadas.setBounds(120, 50, 135, 23);
		// Establece el botón para calcular kg
		calcular = new JButton();
		calcular.setText("Calcular");
		calcular.setBounds(120, 110, 135, 23); /* Establece la posición del botón calcular */
		calcular.addActionListener(this);
		// Establece la etiqueta y el valor del kg
		cm = new JLabel();
		cm.setText("Cm");
		// Establece la posición de la etiqueta de kg
		cm.setBounds(20, 140, 135, 23);

		contenedor.add(pies);
		contenedor.add(pulgadas);
		contenedor.add(campoPies);
		contenedor.add(campoPulgadas);
		contenedor.add(calcular);
		contenedor.add(cm);
	}

public void actionPerformed(ActionEvent evento) {
	double pies=0.0;
	double pulgadas=0;
	if (evento.getSource() == calcular) { 
        boolean error = false;
        try {

             pies =  Double.parseDouble(campoPies.getText());
             pulgadas =  Double.parseDouble(campoPulgadas.getText());
           
            Medida medida = new Medida(pies, pulgadas); 
            
            if(pulgadas>11) {
      		  JOptionPane.showMessageDialog(null, "Campo pulgadas no puede superar 11",
                        "Error", JOptionPane.ERROR_MESSAGE);
      		  return;
            }
          
            cm.setText("Cm: " + String.format("%.2f", medida.CmTotal()));

        } catch (Exception e) {
            error = true; // Si ocurre una excepción
            
        } finally {
        	
            if (error) { /* Si ocurre una excepción, se muestra un mensaje de error */
                JOptionPane.showMessageDialog(null, "Campo nulo o error en formato de número",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }

}
	}
}
}
