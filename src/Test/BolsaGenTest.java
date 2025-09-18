import implementaciones.BolsaGen;
import excepciones.BolsaException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BolsaGenTest {

    @Test
    public void testConstructorThrowsExceptionOnNegativeCapacity() {
        assertThrows(BolsaException.class, () -> new BolsaGen<>(-5));
    }

    @Test
    public void testAgregarReturnsTrueWhenSuccessful() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        assertTrue(bolsa.agregar("Primer elemento"));
    }

    @Test
    public void testAgregarReturnsFalseWhenFull() {
        BolsaGen<String> bolsa = new BolsaGen<>(1);
        bolsa.agregar("Elemento 1");
        assertFalse(bolsa.agregar("Elemento 2"));
    }

    @Test
    public void testGetContadorIncrementsCorrectly() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agregar("A");
        bolsa.agregar("B");
        assertEquals(2, bolsa.getContador());
    }

    @Test
    public void testQuitarRemovesElement() {
        BolsaGen<String> bolsa = new BolsaGen<>(3);
        bolsa.agregar("Elemento 1");
        bolsa.agregar("Elemento 2");
        assertTrue(bolsa.quitar("Elemento 1"));
        assertEquals(1, bolsa.getContador());
    }

    @Test
    public void testQuitarReturnsFalseIfElementNotFound() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        bolsa.agregar("Elemento 1");
        assertFalse(bolsa.quitar("Elemento inexistente"));
    }

    @Test
    public void testEstaVacia() {
        BolsaGen<String> bolsa = new BolsaGen<>(5);
        assertTrue(bolsa.estaVacia());
        bolsa.agregar("Algo");
        assertFalse(bolsa.estaVacia());
    }
}