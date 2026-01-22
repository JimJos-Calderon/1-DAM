package Ejercicio6;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PasarMayusculasTest {
    static PasarMayusculas conver;

    @BeforeAll // se ejecuta una vez al inicio del test
    static void setup() {
        conver = new PasarMayusculas();
    }

    @BeforeEach// se ejecuta antes de cada test
    void initTest() {

    }

    @Test
    void testConvertirAMayusculas() {
        // PasarMayusculas conver = new PasarMayusculas();
        String c = conver.convertirAMayusculas("jimmy");
        assertEquals("JIMMY", c);

    }

    @Test
    void testConvertirAMayusculasVacio() {
        // PasarMayusculas conver = new PasarMayusculas();
        String c = conver.convertirAMayusculas("");
        assertEquals("", c);

    }

}
