package a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalculadorTest {

	@Test
	void sumar2Enteros() {
		Calculador s=new Calculador();
		float r=s.sumar(2, 5);
		assertEquals(7, r);
			 
	}
	@Test
	void sumarNegativos() {
		Calculador s=new Calculador();
		float r=s.sumar(-5, -2);
		assertEquals(-7, r);
	}
	@Test
	void sumarDecimales() {
		Calculador s=new Calculador();
		float r =s.sumar(1.4f, 2.1f);
		assertEquals(3.5f,r);
	}
	@Test
	void dividirEnteros () {
		Calculador s=new Calculador ();
		float r=s.div(6, 2);
		assertEquals(3, r);
	}
	
	@Test
	void dividirCeros() {
		Calculador s=new Calculador();
		float r=s.div(6, 0);
		assertEquals(Float.POSITIVE_INFINITY, r);
	}

}
