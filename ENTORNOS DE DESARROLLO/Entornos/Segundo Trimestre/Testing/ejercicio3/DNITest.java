package ejercicio3;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

public class DNITest {
    @Test
    void testCalcularLetra() {
        DNI a=new DNI();
       char letra= a.calcularLetra(53193790);
        Assert.assertEquals('B', letra);

    }

    @Test
    void testValidar() {
        DNI dni= new DNI();
        boolean b = dni.validar("36223344T");
        // assertEquals(true, b);
        assertTrue(b);

    }
    @Test
    void testValidarIcorrecto() {
        DNI dni= new DNI();
        boolean b = dni.validar("33333333T");
        // assertEquals(false, b);
        assertFalse(b);

    }
}
