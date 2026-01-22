package SwingB;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;


public class VentanaPrincipal extends JFrame implements ActionListener {
// Un contenedor de elementos gráficos
	private Container contenedor;

	private JLabel piedras, libras, Kg;
// Campos de texto a ingresar
	private JTextField campoPesoPiedras, campoPesoLibras;
// Botón para realizar los cálculos numéricos
	private JButton calcular;

	/* Constructor de la clase Ventanapiramide */
	public VentanaPrincipal() {
		inicio();
		setTitle("Pasar de Piedras y Libras a Kg");
		setSize(320, 240);
		setLocationRelativeTo(null);
		setResizable(false);
	}

	private void inicio() {
		contenedor = getContentPane();
		contenedor.setLayout(null);
		piedras = new JLabel();
		piedras.setText("Piedras");

		piedras.setBounds(20, 20, 135, 23);
		campoPesoPiedras = new JTextField();

		campoPesoPiedras.setBounds(120, 20, 135, 23);

		libras = new JLabel();
		libras.setText("Libras ");
		// Establece la posición de la etiqueta de la libras
		libras.setBounds(20, 50, 135, 23);
		campoPesoLibras = new JTextField();
		/* Establece la posición del campo de texto de las libras */
		campoPesoLibras.setBounds(120, 50, 135, 23);
		// Establece el botón para calcular kg
		calcular = new JButton();
		calcular.setText("Calcular");
		calcular.setBounds(120, 110, 135, 23); /* Establece la posición del botón calcular */
		calcular.addActionListener(this);
		// Establece la etiqueta y el valor del kg
		Kg = new JLabel();
		Kg.setText("Kg");
		// Establece la posición de la etiqueta de kg
		Kg.setBounds(20, 140, 135, 23);

		contenedor.add(piedras);
		contenedor.add(libras);
		contenedor.add(campoPesoPiedras);
		contenedor.add(campoPesoLibras);
		contenedor.add(calcular);
		contenedor.add(Kg);
	}

public void actionPerformed(ActionEvent evento) {
	int piedras=0;
	int libras=0;
	if (evento.getSource() == calcular) { 
        boolean error = false;
        try {

             piedras =  Integer.parseInt(campoPesoPiedras.getText());
             libras =   Integer.parseInt(campoPesoLibras.getText());
           
            Peso peso = new Peso(piedras, libras); 
            
            if(libras>13) {
      		  JOptionPane.showMessageDialog(null, "Campo Libras no puede superar 13",
                        "Error", JOptionPane.ERROR_MESSAGE);
      		  return;
            }
          
            Kg.setText("Kg: " + String.format("%.2f", peso.kgTotal()));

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
