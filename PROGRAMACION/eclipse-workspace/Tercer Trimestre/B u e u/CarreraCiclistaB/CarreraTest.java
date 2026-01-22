package CarreraCiclistaB;

import java.util.ArrayList;
import java.util.Collections;

public class CarreraTest {

	public static void main(String[] args) {
		
		//creamos equipos
		Equipo equipo1 = new Equipo("FOXHOUND","EEUU");
		Ciclista ciclis1 = new Ciclista(123979, "Big Boss");
		Ciclista ciclis2 = new Escalador(123980, "Solid Snake",0.8,5.5);
		Ciclista ciclis3 = new Velocista(123981, "Raiden",1d,12.5);
		Ciclista ciclis0= new Contrarelojista(123982, "Otacon", 12);
		
		Equipo equipo2 = new Equipo("LaElite","España");
		Ciclista ciclis4 = new Escalador(12, "David Evil",0.8,5.5);
		Ciclista ciclis5 = new Velocista(03, "Pepe", 1d,12.5);
		Ciclista ciclis6 = new Ciclista(01, "Folagor");
		Ciclista ciclis7= new Contrarelojista(45, "Skippy", 12);
		
		Equipo equipo3 = new Equipo("CheBoludo","Argentina");
		Ciclista ciclis8 = new Escalador(69, "Duki",0.8,5.5);
		Ciclista ciclis9 = new Velocista(10, "Messi", 1d,1.5);
		Ciclista ciclis10 = new Ciclista(19, "Nicki Nicole");
		Ciclista ciclis11= new Contrarelojista(45, "DiMaria", 12);
		
		//añado ciclistas
		equipo1.addCiclista(ciclis1);
		equipo1.addCiclista(ciclis2);
		equipo1.addCiclista(ciclis3);
		equipo1.addCiclista(ciclis0);
		
		equipo2.addCiclista(ciclis4);
		equipo2.addCiclista(ciclis5);
		equipo2.addCiclista(ciclis6);
		equipo2.addCiclista(ciclis7);
		
		equipo3.addCiclista(ciclis8);
		equipo3.addCiclista(ciclis9);
		equipo3.addCiclista(ciclis10);
		equipo3.addCiclista(ciclis11);
		
		

		//HACER MAS ETAPAS
		System.out.println("VAMOS A CORRER CABRONES\n");
		ArrayList<Etapa> carrera=new ArrayList<Etapa>();
		//crear etapa
		Etapa etapa1= new Etapa(1, "Gibraltar-Malaga");
		Etapa etapa2= new Etapa(2, "Malaga-Almeria");
		Etapa etapa3= new Etapa(3, "Almeria-Cartagena");
		
		etapa1.addEquipos(equipo1);
		etapa1.addEquipos(equipo2);
		etapa1.addEquipos(equipo3);
		
		etapa2.addEquipos(equipo1);
		etapa2.addEquipos(equipo2);
		etapa2.addEquipos(equipo3);
		
		etapa3.addEquipos(equipo1);
		etapa3.addEquipos(equipo2);
		etapa3.addEquipos(equipo3);
		
		
		carrera.add(etapa1);
		carrera.add(etapa2);
		carrera.add(etapa3);
		
		//AÑADIR PARTICIPANTES
		etapa1.addParticipantes(ciclis0);
		etapa1.addParticipantes(ciclis1);
		etapa1.addParticipantes(ciclis2);
		etapa1.addParticipantes(ciclis3);
		etapa1.addParticipantes(ciclis4);
		etapa1.addParticipantes(ciclis5);
		etapa1.addParticipantes(ciclis6);
		etapa1.addParticipantes(ciclis7);
		etapa1.addParticipantes(ciclis8);
		etapa1.addParticipantes(ciclis9);
		etapa1.addParticipantes(ciclis10);
		etapa1.addParticipantes(ciclis11);
		
		etapa2.addParticipantes(ciclis0);
		etapa2.addParticipantes(ciclis1);
		etapa2.addParticipantes(ciclis2);
		etapa2.addParticipantes(ciclis3);
		etapa2.addParticipantes(ciclis4);
		etapa2.addParticipantes(ciclis5);
		etapa2.addParticipantes(ciclis6);
		etapa2.addParticipantes(ciclis7);
		etapa2.addParticipantes(ciclis8);
		etapa2.addParticipantes(ciclis9);
		etapa2.addParticipantes(ciclis10);
		etapa2.addParticipantes(ciclis11);
		
		etapa3.addParticipantes(ciclis0);
		etapa3.addParticipantes(ciclis1);
		etapa3.addParticipantes(ciclis2);
		etapa3.addParticipantes(ciclis3);
		etapa3.addParticipantes(ciclis4);
		etapa3.addParticipantes(ciclis5);
		etapa3.addParticipantes(ciclis6);
		etapa3.addParticipantes(ciclis7);
		etapa3.addParticipantes(ciclis8);
		etapa3.addParticipantes(ciclis9);
		etapa3.addParticipantes(ciclis10);
		etapa3.addParticipantes(ciclis11);
		
		System.out.println(etapa1.toString());
		
		System.out.println("\nEquipos de la Carrera:");
		etapa1.listarEquipos();
		
		System.out.println("\nCiclistas de los equipos:\n");
		etapa1.listarCiclistas();
		
		//ETAPA 1
		System.out.println("\nA CORRER JEFES LA ETAPA 1");
		etapa1.disputaTiempo();
		
		System.out.println("\nORDENAMOS DESPUES DE CORRER LA PRIMERA ETAPA\n");
		etapa1.ordenaTiempoParticipantes();
		
		//ponemos numero a las posiciones
		etapa1.numPosGeneral();
		
		System.out.println("CICLISTAS DESPUES DE LA ETAPA 1\n");
		etapa1.listarCiclistas();
	
		System.out.println("\nEQUIPOS DESPUES DE LA ETAPA 1:");
		etapa1.listarEquipos();
		
		//reseteamos contadores para etapa 2
		
		//ESTAPA 2

		System.out.println("\nA CORRER JEFES LA ETAPA 2");
		etapa2.disputaTiempo();
		
		System.out.println("\nORDENAMOS DESPUES DE CORRER LA SEGUNDA ETAPA\n");
		etapa2.ordenaTiempoParticipantes();
		
		//ponemos numero a las posiciones
		etapa2.numPosGeneral();
		
		System.out.println("CICLISTAS DESPUES DE LA ETAPA 2\n");
		etapa2.listarCiclistas();
	
		System.out.println("\nEQUIPOS DESPUES DE LA ETAPA 2:");
		etapa2.listarEquipos();
		
		
		//ETAPA 3 Y FINAL
		

		System.out.println("\nA CORRER JEFES LA ETAPA 3 Y ULTIMA");
		etapa3.disputaTiempo();
		
		System.out.println("\nORDENAMOS DESPUES DE CORRER LA TERCERA ETAPA\n");
		etapa3.ordenaTiempoParticipantes();
		
		//ponemos numero a las posiciones
		etapa3.numPosGeneral();
		
		System.out.println("CICLISTAS DESPUES DE LA ETAPA 3\n");
		etapa3.listarCiclistas();
	
		System.out.println("\nEQUIPOS DESPUES DE LA ETAPA 3:");
		etapa3.listarEquipos();
		

		
		//recorro equipos para la individual
		System.out.println("\nCLASIFICACIÓN FINAL POR EQUIPOS:");
		for (Equipo e : etapa3.getListaEquipos()) {
		    System.out.println(e.getNombre() + " -> Tiempo total: " + e.getTotalTiempo());
		}
		
		
		//recorro ciclistas para la individual
		System.out.println("\nCLASIFICACIÓN INDIVIDUAL FINAL:");
		for (Ciclista c : etapa3.getParticipantes()) {
		    System.out.println(c.getNombre() + " -> Tiempo total: " + c.getTiempoAcumulado());
		}
		
	}
	
	
}
