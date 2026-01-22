package RecuFelino;

import java.util.ArrayList;

public class FelinosTest {

	public static void main(String[] args) {
		
		ArrayList<Felino> gatos= new ArrayList<>();
		
		Leopardo leo = new Leopardo("rosa", 10, "rosita", false, "sabana");
		Leopardo leo2 = new Leopardo("pink", 12, "morado", true, "sabana");
		Leopardo leo3= new Leopardo();
		
		gatos.add(leo);
		gatos.add(leo2);
		gatos.add(leo3);
		
		Felino.escribirArchivo(gatos.toString());
		
		Felino.leerArchivo();
	}
}
