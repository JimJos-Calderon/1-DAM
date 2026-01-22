package a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PrimoTest {

	@Test
	void calcularPrimo() {
		Primo s=new Primo();
		boolean r=s.esPrimo(11);
		assertEquals(true,r);
	}
	
	@Test
	void calcularNoPrimo() {
		Primo primos= new Primo();
		boolean r=primos.esPrimo(12);
		assertEquals(false,r);
	}
	
	@Test
	void calcularQueCeroNoSeaPrimo() {
		Primo primos=new Primo();
		boolean r=primos.esPrimo(0);
		assertEquals(false,r);
	}
	
	@Test
	void calcularElUno() {
		Primo primos=new Primo();
		boolean r = primos.esPrimo(1);
		assertEquals(false, r);
	}

}
