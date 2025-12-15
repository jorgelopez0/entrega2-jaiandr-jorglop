package uva.poo.test.practica2.cargadores;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.cargadores.CargadorRapido;
import uva.poo.practica2.cargadores.CargadorSemiRapido;
import uva.poo.practica2.cargadores.TipoCorriente;
import uva.poo.practica2.plazas.EstadoPlaza;
import uva.poo.practica2.plazas.Plaza;
import uva.poo.practica2.plazas.PlazaSinCargador;

public class CargadorTest {
	private Cargador cargador;
    
	@Before
    public void setUp() {
		cargador = new CargadorSemiRapido("C1", 7.4, 0.20);
    }
		
	@Test
    public void testConstructorValido() {
        assertNotNull(cargador);
        assertEquals("C1", cargador.getId());
        assertEquals(TipoCorriente.ALTERNA, cargador.getCorriente());
        assertEquals(7.4, cargador.getPotenciaRecarga(), 0.001);
        assertEquals(0.20, cargador.getTarifaPorKWh(), 0.001);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorIdNulo() {
        new CargadorSemiRapido(null, 22.0, 0.30);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorPotenciaRecargaMenorIgualACero() {
        new CargadorSemiRapido("C2", -2, 0.30);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorTarifaPorKWhMenorIgualACero() {
        new CargadorSemiRapido("C3", 2, -30);
    }
	
	@Test
	public void testSetIdValido() {
        Cargador cargador = new CargadorSemiRapido("C21", 7.4, 0.20);
        cargador.setId("C21");
        assertEquals("C21", cargador.getId());
    }
	
	@Test(expected = IllegalArgumentException.class)
	public void testSetIdInvalidoNulo() {
        Cargador cargador = new CargadorSemiRapido("C21", 7.4, 0.20);
        cargador.setId(null);
        assertEquals("C21", cargador.getId());
    }
	
	@Test(expected = IllegalArgumentException.class)
	public void testSetIdInvalidoVacio() {
        Cargador cargador = new CargadorSemiRapido("C21", 7.4, 0.20);
        cargador.setId("");
        assertEquals("C21", cargador.getId());
    }
	
	@Test
	public void testSetCorrienteValido() {
        Cargador cargador = new CargadorSemiRapido("C21", 7.4, 0.20);
        cargador.setCorriente(TipoCorriente.ALTERNA);
        assertEquals("C21", cargador.getId());
    }
	
<<<<<<< HEAD
	@Test(expected = IllegalArgumentException.class)
	public void testSetCorrienteNulo() {
        Cargador cargador = new CargadorSemiRapido("C21", 7.4, 0.20);
        cargador.setCorriente(null);
        assertEquals("C21", cargador.getId());
    }
	
	@Test(expected = IllegalArgumentException.class)
	public void testSetCorrienteInvalidoCONTINUA() {
        Cargador cargador = new CargadorSemiRapido("C21", 7.4, 0.20);
        cargador.setCorriente(TipoCorriente.CONTINUA);
        assertEquals("C21", cargador.getId());
    }
	
	@Test(expected = IllegalArgumentException.class)
	public void testSetCorrienteInvalidoALTERNA1() {
        Cargador cargador = new CargadorSemiRapido("C21", 50, 0.20);
        cargador.setCorriente(TipoCorriente.ALTERNA);
        assertEquals("C21", cargador.getId());
    }
	
	@Test(expected = IllegalArgumentException.class)
	public void testSetCorrienteInvalidoALTERNA2() {
        Cargador cargador = new CargadorSemiRapido("C21", 1, 0.20);
        cargador.setCorriente(TipoCorriente.ALTERNA);
        assertEquals("C21", cargador.getId());
    }
	@Test
	public void testSetPotenciaCambiaAAlterna() {
        cargador.setPotenciaRecarga(50.0); 
        assertEquals(TipoCorriente.CONTINUA, cargador.getCorriente());
        cargador.setPotenciaRecarga(11.0);
        assertEquals(11.0, cargador.getPotenciaRecarga(), 0.001);
        assertEquals(TipoCorriente.ALTERNA, cargador.getCorriente());
    }
	@Test(expected = IllegalArgumentException.class)
    public void testSetPotenciaNegativa() {
        cargador.setPotenciaRecarga(-5.0);
    }
	@Test
    public void testSetTarifaValida() {
        cargador.setTarifaPorKWh(0.55);     
        assertEquals(0.55, cargador.getTarifaPorKWh(), 0.001);
    }
	@Test(expected = IllegalArgumentException.class)
    public void testSetTarifaCero() {
        cargador.setTarifaPorKWh(0);
    }
=======
	
>>>>>>> branch 'master' of https://gitlab.inf.uva.es/jaiandr/entrega2-jaiandr-jorglop.git
	@Test
    public void testEqualsIgualId() {
        Cargador otroCargador = new CargadorSemiRapido("C1", 22.0, 0.30);
        assertTrue(cargador.equals(otroCargador));
    }
	@Test
    public void testEqualsDiferenteId() {
        Cargador otroCargador = new CargadorSemiRapido("ID_XXX", 22.0, 0.30);
        assertFalse(cargador.equals(otroCargador));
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
	@Test
    public void testToString() {
        String esperado = "Cargador [ID=C1, Corriente=ALTERNA, Potencia=7.4 kW, Tarifa=0.2 €]";
        assertEquals(esperado, cargador.toString());
    }
}
