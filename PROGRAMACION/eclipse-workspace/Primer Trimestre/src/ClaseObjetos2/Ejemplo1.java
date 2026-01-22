package ClaseObjetos2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejemplo1 {
	
	 public static void main(String[] args) {
	        
	        String linea = null;
	        InputStreamReader isr = new InputStreamReader(System.in);
	        BufferedReader buff = new BufferedReader (isr);
	        
	        try {
	            linea = buff.readLine();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        System.out.println("Línea leída: "+linea);
	        
	        System.out.println("Otra excepción:");
	        
	        int a=10, b=0, c = 0;
	        try {
	            c=a/b;
	        }
	        catch (ArithmeticException e) {
	            System.err.println("Habrías tenido este error: "+ e.getMessage());
	            return;
	        }
	        System.err.println("Resultado: "+c);
	    }
	    
	}
