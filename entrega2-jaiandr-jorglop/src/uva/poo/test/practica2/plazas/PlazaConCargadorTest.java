package uva.poo.test.practica2.plazas;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.cargadores.CargadorRapido;
import uva.poo.practica2.cargadores.CargadorSemiRapido;
import uva.poo.practica2.plazas.EstadoPlaza;
import uva.poo.practica2.plazas.Plaza;
import uva.poo.practica2.plazas.PlazaConCargador;
import uva.poo.practica2.plazas.PlazaSinCargador;
import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.ElectricMoto;
import uva.poo.practica2.vehiculos.GasolineVehicle;
import uva.poo.practica2.vehiculos.Vehiculo;
/**
 * Test Plaza con Cargador
 * @author jaiandr, jorglop.
 *
 */
public class PlazaConCargadorTest {
	private Cargador cargador;
	private Plaza plaza;
	private Vehiculo vehiculoGasolina;
    private Vehiculo vehiculoElectrico;
    private Vehiculo motoElectrica;
	@Before
	public void setUp() {
		vehiculoGasolina = new GasolineVehicle("V01", "Seat", "Ibiza","1234BBB", 50.0, 8.7);
		vehiculoElectrico = new ElectricCar("V02", "Ford", "Focus","5678BBB",10000, 50.0, 40,0.7);
		motoElectrica = new ElectricMoto ("V03", "Ford", "Focus","5678BAA",10000, 50.0, 10,0.7);
		cargador = new CargadorSemiRapido("C1", 7.4, 0.20);
		plaza = new PlazaConCargador("P1",EstadoPlaza.DISPONIBLE,cargador);
    }
	// --- TESTS DE CONSTRUCTOR ---

    @Test
    public void testConstructorVacioValido() {
        assertNotNull(plaza);
        assertEquals("P1", plaza.getId());
        assertEquals(EstadoPlaza.DISPONIBLE, plaza.getEstado());
        assertEquals(this.cargador, plaza.getCargador());
        assertNull(plaza.getVehiculoAparcado());
    }
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorVacioInvalidoNulo() {
        new PlazaConCargador("P1",EstadoPlaza.DISPONIBLE,null);
    }
    
    @Test
    public void testConstructorConCocheElectricoValido() {
    	PlazaConCargador plazaOcupada = new PlazaConCargador("P1", EstadoPlaza.OCUPADA, cargador, vehiculoElectrico); 
        assertNotNull(plazaOcupada);
        assertEquals(vehiculoElectrico, plazaOcupada.getVehiculoAparcado());
    }
    @Test
    public void testConstructorConMotoElectricaValido() {
        PlazaConCargador plazaOcupada = new PlazaConCargador("P1", EstadoPlaza.OCUPADA, cargador,motoElectrica); 
        assertNotNull(plazaOcupada);
        assertEquals(motoElectrica, plazaOcupada.getVehiculoAparcado());
    }
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorConVehiculoGasolinaInvalidoFallo() {
        new PlazaConCargador("P1",EstadoPlaza.OCUPADA,cargador,vehiculoGasolina);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorConVehiculoElectricoInvalidoNulo() {
        new PlazaConCargador("P1",EstadoPlaza.OCUPADA,null,vehiculoElectrico);
    }
  
 // --- TESTS DE MÉTODOS DE CARGADOR ---

    @Test
    public void testTieneCargador() {
        assertTrue(plaza.tieneCargador());
    }
    @Test
    public void testGetCargador() {
        plaza.getCargador();
    }
    @Test
    public void testSetCargador() {
        plaza.setCargador(new CargadorSemiRapido("C1", 7.4, 0.20));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testSetCargadorNulo() {
        plaza.setCargador(null);
    }
 // --- TEST DE VEHICULO APARCADO---
    @Test
    public void testSetVehiculoAparcadoValido() {
        plaza.setVehiculoAparcado(vehiculoElectrico);
        assertEquals(vehiculoElectrico, plaza.getVehiculoAparcado());
    }

    @Test
    public void testSetVehiculoAparcadoNulo() {
        plaza.setVehiculoAparcado(vehiculoElectrico);
        plaza.setVehiculoAparcado(null);
        
        assertNull(plaza.getVehiculoAparcado());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetVehiculoAparcadoInvalidoGasolina() {
        plaza.setVehiculoAparcado(vehiculoGasolina);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testSetVehiculoAparcadoInvalidoMotoALterna() {
    	Cargador cargador = new CargadorRapido("C1", 50.4, 0.20);
    	plaza.setCargador(cargador);
        plaza.setVehiculoAparcado(motoElectrica);
    }
    // --- TEST DE PAGO DE ALQUILER ---

    @Test
    public void testGetPagoAlquilerSinVehiculo() {
        double tasa = 100.0;
        assertEquals(tasa, plaza.getPagoAlquiler(tasa), 0.001);
    }
    @Test
    public void testGetPagoAlquilerConVehiculo() {
        plaza.setVehiculoAparcado(vehiculoElectrico);
        double tasa = 100.0;
        double tarifaCargador = plaza.getCargador().getTarifaPorKWh(); 
        double kwNecesarios = vehiculoElectrico.getRecarga(); 
        double pagoEsperado = tasa + (kwNecesarios * tarifaCargador);
        assertEquals(pagoEsperado, plaza.getPagoAlquiler(tasa), 0.001);
    }
    @Test
    public void testEqualsIgualId() {
        assertTrue(plaza.equals(plaza));
    }
    
    @Test
    public void testEqualsObjetosDistintosMismoId() {
        Plaza p1 = new PlazaConCargador("P3", EstadoPlaza.OCUPADA, cargador, vehiculoElectrico);
        Plaza p2 = new PlazaSinCargador("P3", EstadoPlaza.OCUPADA, vehiculoGasolina);
        
        assertFalse(p1.equals(p2));
    }
    @Test
    public void testEqualsObjetosDistintasClases() {
        Plaza p1 = new PlazaSinCargador("P3", EstadoPlaza.OCUPADA,vehiculoGasolina);
		Cargador cargador = new CargadorSemiRapido("C1", 7.4, 0.20);
        Plaza p2 = new PlazaConCargador("P3", EstadoPlaza.OCUPADA, cargador, vehiculoElectrico);
        
        assertFalse(p1.equals(p2));
    }
	@Test
    public void testEqualsNulo() {
        assertFalse(plaza.equals(null));
    }
	@Test
    public void testEqualsOtraClase() {
        assertFalse(plaza.equals("Un String"));
    }
	@Test
    public void testToString() {
		plaza = new PlazaConCargador("P1",EstadoPlaza.DISPONIBLE,cargador);
        String esperado = "PlazaConCargador [Plaza [ID=P1, Estado=DISPONIBLE"+
		", Vehiculo=Vacio]]CargadorSemiRapido [Cargador [ID=" + cargador.getId() +
		", Corriente=" + cargador.getCorriente() + 
		", Potencia=" + cargador.getPotenciaRecarga() + " kW" + 
		", Tarifa=" + cargador.getTarifaPorKWh() + " €]]"; 	
        assertEquals(esperado, plaza.toString());
    }
	
	@Test
    public void testClone() {
        Plaza clon = plaza.clone();  
        assertNotSame(clon, plaza);        
        assertEquals(clon, plaza);       
    }
}
