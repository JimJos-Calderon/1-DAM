package ClasesObjetos1;

public class Test {
public static void main(String[] args) {
	
		Pajaro pinto;
		
		pinto=new Pajaro();
	
		pinto.setEdad(5);
		pinto.printedad();
		
		pinto.setColor('n');
		pinto.printcolor();
		
		Pajaro.muestrapajaros();
		
		Pajaro loko = new Pajaro('r', 12);
		
		System.out.println("Atributos de loko: ");
		loko.printcolor();
		loko.printedad();
		Pajaro.muestrapajaros();
		
		System.out.println("Vamos a cambiar los atributos de loko: ");
		loko.setEdad(13);
		loko.setColor('v');
		loko.printcolor();
		loko.printedad();
		
		
		System.out.println("probamos to string con pinto y con loko:");
		
		System.out.println("pajaro pinto: ");
		System.out.println(pinto.toString());

		System.out.println("pajaro loko: ");
		System.out.println(loko.toString());
		
		char dameLetra;
		int dameEntero;
		
		dameLetra=loko.getColor();
		System.out.println("la letra que le pille a loko es: "+dameLetra);
		
		dameEntero=pinto.getEdad();
		System.out.println("la edad de pinto es: "+dameEntero);
		
		//no puedo ver el valor del atributo porque es PRIVADO
		//System.out.println(pinto.color);
		
		pinto.sevanACagar();
		loko.volar();
		
		
		
		
		
		
}
	
	
}
