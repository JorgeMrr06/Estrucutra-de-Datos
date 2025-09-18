import implementaciones.BolsaGenNum;
import excepciones.BolsaException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BolsaGenNumTest {

    @Test
    public void testSumaCorrectlyCalculatesSum() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(5);
        bolsa.agregar(10.0);
        bolsa.agregar(20.0);
        bolsa.agregar(30.0);
        assertEquals(60.0, bolsa.suma());
    }

    @Test
    public void testSumaThrowsExceptionWhenEmpty() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(5);
        assertThrows(BolsaException.class, () -> bolsa.suma());
    }

    @Test
    public void testPromedioCorrectlyCalculatesAverage() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(5);
        bolsa.agregar(10.0);
        bolsa.agregar(20.0);
        bolsa.agregar(30.0);
        assertEquals(20.0, bolsa.promedio());
    }

    @Test
    public void testPromedioThrowsExceptionWhenEmpty() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(5);
        assertThrows(BolsaException.class, () -> bolsa.promedio());
    }

    @Test
    public void testMayoresCorrectlyCountsElements() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(5);
        bolsa.agregar(10.0);
        bolsa.agregar(25.0);
        bolsa.agregar(5.0);
        bolsa.agregar(30.0);
        // Average is (10+25+5+30)/4 = 70/4 = 17.5
        // Elements greater than 17.5 are 25.0 and 30.0
        assertEquals(2, bolsa.mayores());
    }

    @Test
    public void testMayoresThrowsExceptionWhenEmpty() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(5);
        assertThrows(BolsaException.class, () -> bolsa.mayores());
    }
}