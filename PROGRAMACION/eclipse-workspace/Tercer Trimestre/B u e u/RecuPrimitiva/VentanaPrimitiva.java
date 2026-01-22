package RecuPrimitiva;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;


public class VentanaPrimitiva extends JFrame implements ActionListener{
	// Un contenedor de elementos gráficos
		private Container contenedor;

		private JLabel casilla1, casilla2, casilla3, casilla4, casilla5, complementario;
	// Campos de texto a ingresar
		private JTextField campoCasilla1, campoCasilla2,campoCasilla3,campoCasilla4,campoCasilla5,campoComplementario;
	// Botón para realizar los cálculos numéricos
		private JButton generar;

		/* Constructor de la clase Ventanapiramide */
		public VentanaPrimitiva() {
			inicio();
			setTitle("Primitiva");
			setSize(420, 340);
			setLocationRelativeTo(null);
			setResizable(false);
		}

		private void inicio() {
			contenedor = getContentPane();
			contenedor.setLayout(null);
			casilla1 = new JLabel();
			casilla1.setBounds(20, 20, 40, 40);
			campoCasilla1 = new JTextField();
			campoCasilla1.setBounds(80, 50, 40, 40);

			casilla2 = new JLabel();
			casilla2.setBounds(20, 50, 40, 40);
			campoCasilla2 = new JTextField();
			/* Establece la posición del campo de texto de las libras */
			campoCasilla2.setBounds(120, 50, 40, 40);
			
			casilla3 = new JLabel();
			casilla3.setBounds(20, 50, 40, 40);
			campoCasilla3 = new JTextField();
			/* Establece la posición del campo de texto de las libras */
			campoCasilla3.setBounds(160, 50, 40, 40);
			
			casilla4 = new JLabel();
			casilla4.setBounds(20, 50, 40, 40);
			campoCasilla4 = new JTextField();
			/* Establece la posición del campo de texto de las libras */
			campoCasilla4.setBounds(200, 50, 40, 40);
			
			casilla5 = new JLabel();
			casilla5.setBounds(20, 50, 40, 40);
			campoCasilla5 = new JTextField();
			campoCasilla5.setBounds(240, 50, 40, 40);
			
			complementario = new JLabel();
			complementario.setBounds(20, 50, 40, 40);
			campoComplementario = new JTextField();
			campoComplementario.setBounds(300, 50, 40, 40);
			complementario.setText("Complementario");
			complementario.setBounds(300, 20, 135, 23);


			generar = new JButton();
			generar.setText("Generar");
			generar.setBounds(120, 110, 135, 23); /* Establece la posición del botón calcular */
			generar.addActionListener(this);




			contenedor.add(casilla1);
			contenedor.add(casilla2);
			contenedor.add(casilla3);
			contenedor.add(casilla4);
			contenedor.add(casilla5);
			contenedor.add(complementario);
			contenedor.add(campoCasilla1);
			contenedor.add(campoCasilla2);
			contenedor.add(campoCasilla3);
			contenedor.add(campoCasilla4);
			contenedor.add(campoCasilla5);
			contenedor.add(campoComplementario);
			contenedor.add(generar);

		}

	public void actionPerformed(ActionEvent evento) {
		int casilla1;
		int casilla2;
		int casilla3;
		int casilla4;
		int casilla5;
		int complementaria;
		Random rand= new Random();
		if (evento.getSource() == generar) { 
	        boolean error = false;
	        try {

	        	casilla1 = rand.nextInt(9) + 1;//asi genero numeros del 1 al 9

	        	do {
	        	    casilla2 = rand.nextInt(9) + 1;
	        	} while (casilla2 == casilla1);

	        	do {
	        	    casilla3 = rand.nextInt(9) + 1;
	        	} while (casilla3 == casilla1 || casilla3 == casilla2);

	        	do {
	        	    casilla4 = rand.nextInt(9) + 1;
	        	} while (casilla4 == casilla1 || casilla4 == casilla2 || casilla4 == casilla3);

	        	do {
	        	    casilla5 = rand.nextInt(9) + 1;
	        	} while (casilla5 == casilla1 || casilla5 == casilla2 || casilla5 == casilla3 || casilla5 == casilla4);

	        	do {
	        	    complementaria = rand.nextInt(9) + 1;
	        	} while (complementaria == casilla1 || complementaria == casilla2 ||
	        	         complementaria == casilla3 || complementaria == casilla4 || complementaria == casilla5);
	        	
	        	
	        	campoCasilla1.setText(String.valueOf(casilla1));
	        	campoCasilla2.setText(String.valueOf(casilla2));
	        	campoCasilla3.setText(String.valueOf(casilla3));
	        	campoCasilla4.setText(String.valueOf(casilla4));
	        	campoCasilla5.setText(String.valueOf(casilla5));
	        	campoComplementario.setText(String.valueOf(complementaria));	            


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


