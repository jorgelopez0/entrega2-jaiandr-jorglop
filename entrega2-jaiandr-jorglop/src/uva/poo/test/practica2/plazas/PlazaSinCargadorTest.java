package uva.poo.test.practica2.plazas;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.cargadores.Cargador;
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
 * Test Plaza sin cargador
 * @author jaiandr, jorglop.
 *
 */
public class PlazaSinCargadorTest {
	private Plaza plaza;
	private Vehiculo vehiculoGasolina;
    private Vehiculo vehiculoElectrico;
    private Vehiculo motoElectrica;
	@Before
	public void setUp() {
		vehiculoGasolina = new GasolineVehicle("V01", "Seat", "Ibiza","1234BBB", 50.0, 8.7);
		vehiculoElectrico = new ElectricCar("V02", "Ford", "Focus","5678BBB",10000, 50.0, 40,0.7);
		motoElectrica = new ElectricMoto ("V03", "Ford", "Focus","5678BAA",10000, 50.0, 10,0.7);
		plaza = new PlazaSinCargador("P1",EstadoPlaza.DISPONIBLE);
    }
	// --- TESTS DE CONSTRUCTOR ---

    @Test
    public void testConstructorVacioValido() {
        assertNotNull(plaza);
        assertEquals("P1", plaza.getId());
        assertEquals(EstadoPlaza.DISPONIBLE, plaza.getEstado());
        assertNull(plaza.getVehiculoAparcado());
    }

    @Test
    public void testConstructorConVehiculoGasolinaValido() {
        PlazaSinCargador plazaOcupada = new PlazaSinCargador("P1", EstadoPlaza.OCUPADA, vehiculoGasolina);
        
        assertNotNull(plazaOcupada);
        assertEquals(vehiculoGasolina, plazaOcupada.getVehiculoAparcado());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorConVehiculoElectricoFalla() {
        new PlazaSinCargador("P1", EstadoPlaza.OCUPADA, vehiculoElectrico);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorConMotoElectricaFalla() {
        new PlazaSinCargador("P2", EstadoPlaza.OCUPADA, motoElectrica);
    }
 // --- TESTS DE MÉTODOS DE CARGADOR ---

    @Test
    public void testTieneCargador() {
        assertFalse(plaza.tieneCargador());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetCargadorImposible() {
        plaza.getCargador();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetCargadorImposible() {
        plaza.setCargador(new CargadorSemiRapido("C1", 7.4, 0.20));
    }
    // --- TEST DE VEHICULO APARCADO---
    @Test
    public void testSetVehiculoAparcadoValido() {
        plaza.setVehiculoAparcado(vehiculoGasolina);
        assertEquals(vehiculoGasolina, plaza.getVehiculoAparcado());
    }

    // --- Test 2: Funciona para liberar la plaza (null) ---
    @Test
    public void testSetVehiculoAparcadoNulo() {
        plaza.setVehiculoAparcado(vehiculoGasolina);
        plaza.setVehiculoAparcado(null);
        
        assertNull(plaza.getVehiculoAparcado());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetVehiculoAparcadoInvalido() {
        plaza.setVehiculoAparcado(vehiculoElectrico);
    }
    // --- TEST DE PAGO DE ALQUILER ---

    @Test
    public void testGetPagoAlquilerSinVehiculo() {
        double tasa = 100.0;
        assertEquals(tasa, plaza.getPagoAlquiler(tasa), 0.001);
    }
    @Test
    public void testGetPagoAlquilerConVehiculo() {
        // Aparcamos el coche de gasolina
        plaza.setVehiculoAparcado(vehiculoGasolina);      
        
        double tasa = 100.0;
        double recargaEsperada = vehiculoGasolina.getRecarga(); // Valor que devuelva tu clase
        double pagoEsperado = tasa + (recargaEsperada * 1.5);
        
        assertEquals(pagoEsperado, plaza.getPagoAlquiler(tasa), 0.001);
    }
    @Test
    public void testEqualsIgualId() {
        assertTrue(plaza.equals(plaza));
    }
    
    @Test
    public void testEqualsObjetosDistintosMismoId() {
		Cargador cargador = new CargadorSemiRapido("C1", 7.4, 0.20);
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
		plaza = new PlazaSinCargador("P1",EstadoPlaza.DISPONIBLE);
        String esperado = "PlazaSinCargador [Plaza [ID=P1, Estado=DISPONIBLE, Vehiculo=Vacio]]";
        assertEquals(esperado, plaza.toString());
    }
	
	@Test
    public void testClone() {
        Plaza clon = plaza.clone();  
        assertNotSame(clon, plaza);        
        assertEquals(clon, plaza);       
    }
}
