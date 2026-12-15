package test.es.unileon.prg1;

import es.unileon.prg1.Tiempo;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TiempoTest {

    private Tiempo tiempo;

    @Before
    public void setUp() {
        tiempo = new Tiempo(12, 30);
    }

    @Test
    public void testCompareToSame() {
        Tiempo mismo = new Tiempo(12, 30);
        assertEquals(0, tiempo.compareTo(mismo));
    }

    @Test
    public void testCompareToPositive() {
        Tiempo anterior = new Tiempo(11, 30);
        assertTrue(tiempo.compareTo(anterior) > 0);
    }

    @Test
    public void testCompareToNegative() {
        Tiempo posterior = new Tiempo(13, 30);
        assertTrue(tiempo.compareTo(posterior) < 0);
    }
}