import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

public class ConversorTest {
    @Test
    void testKm2millas() {
        Conversor conver= new Conversor();
        float millas = conver.km2millas(1);
        assertEquals(0.621371, millas, 0.001);


    }
}
