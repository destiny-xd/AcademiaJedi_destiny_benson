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

    @Test
void testCalcularArea() {
    Circulo c = new Circulo(1.0);
    double esperado = Math.PI; 
    assertEquals(esperado, c.calcularArea(), 0.0);
}

    @Test
void testCalcularPerimetro() {
    Circulo c = new Circulo(2.0);
    double esperado = 2 * Math.PI * 2.0; 
    assertEquals(esperado, c.calcularPerimetro(), 0.01);
}

    @Test
void testMostrarRadio() {
    Circulo c = new Circulo(4.0); 
    assertEquals("4.0", c.mostrarRadio());
}

}

    
