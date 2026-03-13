import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CirculoTest {

    @Test // a) Constructor vacío
    void testConstructorVacio() {
        Circulo c = new Circulo();
        assertEquals(0, c.getRadio());
    }

    @Test // b) getRadio()
    void testGetRadio() {
        Circulo c = new Circulo(5.0);
        assertEquals(5.0, c.getRadio());
    }

    @Test // c) setRadio()
    void testSetRadio() {
        Circulo c = new Circulo(2.0);
        c.setRadio(10.0);
        assertEquals(10.0, c.getRadio());
    }
}