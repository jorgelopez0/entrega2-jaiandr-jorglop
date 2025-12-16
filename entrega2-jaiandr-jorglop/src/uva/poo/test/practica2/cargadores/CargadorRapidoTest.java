package uva.poo.test.practica2.cargadores;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.cargadores.CargadorRapido;
import uva.poo.practica2.cargadores.CargadorSemiRapido;
/**
 * Test de Cargador Rapido
 * @author jaiandr, jorglop.
 *
 */
public class CargadorRapidoTest {
	
private Cargador cargador;
	
	@Before
	public void setUp() {
		cargador = new CargadorRapido("C1",30, 0.20);
    }
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorPontenciaRecargaMenor() {
        new CargadorRapido("C2", 10.0, 0.30);
    }
	@Test
    public void testToString() {
		cargador = new CargadorRapido("C1",30.0, 0.20);
        String esperado = "CargadorRapido [Cargador [ID=C1, Corriente=CONTINUA, Potencia=30.0 kW, Tarifa=0.2 €]]";
        assertEquals(esperado, cargador.toString());
    }
	@Test
    public void testEqualsIgualId() {
        assertTrue(cargador.equals(cargador));
    }
	@Test
    public void testEqualsDiferenteId() {
		Cargador otrocargador = new CargadorRapido("C3",30, 0.20);
        assertFalse(cargador.equals(otrocargador));
    }
	
	@Test
    public void testEqualsNulo() {
        assertFalse(cargador.equals(null));
    }
	@Test
    public void testEqualsOtraClase() {
        assertFalse(cargador.equals("Un String"));
    }
	
	@Test
    public void testClone() {
        Cargador clon = cargador.clone();  
        assertNotSame(clon, cargador);        
        assertEquals(clon, cargador);       
        assertEquals(cargador.getPotenciaRecarga(), clon.getPotenciaRecarga(), 0.001);
    }
}
