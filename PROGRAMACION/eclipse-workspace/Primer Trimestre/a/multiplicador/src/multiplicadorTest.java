import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

public class multiplicadorTest {
    @Test
    void testMulti() {
        multiplicador m=new multiplicador();
        float r=m.multi(4, 2);
        assertEquals(8, r,0.01);
    }
}
