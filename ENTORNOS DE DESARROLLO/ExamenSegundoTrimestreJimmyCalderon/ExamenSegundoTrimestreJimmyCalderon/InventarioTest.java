import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class InventarioTest {
    @Test
    void testBusca() {
        Inventario inventario = new Inventario();
        assertTrue(inventario.busca("Pera", false));
        assertFalse(inventario.busca("pera", true));
        assertFalse(inventario.busca("Mango", false));
    }

     @Test
    void testMediaCaracteres() {
        Inventario inventario = new Inventario();
        assertEquals(5.5, inventario.mediaCaracteres(), 0.00, "La media de caracteres debería ser 5.5.");
    }
}
