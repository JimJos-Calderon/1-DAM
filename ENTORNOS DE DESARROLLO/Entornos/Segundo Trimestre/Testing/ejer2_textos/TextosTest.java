import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

public class TextosTest {
    @Test
    void testObtenerPrimerCaracter() {
        Textos tex = new Textos();
        char obten = tex.obtenerPrimerCaracter("Jimmy");
        assertEquals('J', obten);

    }

    @Test
    void testObtenerPrimerCaracterConTextoNulo() {
        Textos tex = new Textos();
        char obten = tex.obtenerPrimerCaracter(null);
        assertEquals(0, obten);

    }

    @Test
    void testObtenerPrimerCaracterConTextoVacio() {
        Textos tex = new Textos();
        char obten = tex.obtenerPrimerCaracter("");
        assertEquals(0, obten);

    }

    @Test
    void testCadenaVacia() {
        Textos t = new Textos();
        boolean o = t.cadenaVacia("null");
        assertFalse(o);

    }

    @Test
    void testCadenaVaciaCuandoNoEstaNull() {
        Textos t = new Textos();
        boolean o = t.cadenaVacia(null);
        assertTrue(o);

    }

    @Test
    void testCadenaVaciaCuandoNoEstaVacia() {
        Textos t = new Textos();
        boolean o = t.cadenaVacia("");
        assertTrue(o);

    }
}
