package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.vehiculos.GasolineVehicle;
/**
 * Test Gasolina
 * @author jaiandr, jorglop.
 *
 */
public class GasolineVehicleTest {

	 private static final String ID_VALIDO = "EC01";
	    private static final String MARCA_VALIDA = "Ford";
	    private static final String MODELO_VALIDO = "Fiesta";
	    private static final String MATRICULA_VALIDA = "1234ABC";
	    private static final double KMTOTALES_VALIDOS = 5000.0;
	    private static final double CONSUMO_VALIDO = 9.0;
	    private static final double FIANZA_BASE = 100.0;
	    private GasolineVehicle coche;
	    private GasolineVehicle coche2;
	    

	  //-------------------------Tests de constructor--------------------------------------
	    
	    @Before
	    public void setUp() {
	    	 coche = new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                 KMTOTALES_VALIDOS,CONSUMO_VALIDO);
	    	 coche2 = new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                 KMTOTALES_VALIDOS,CONSUMO_VALIDO);
	    }
	    @Test
	    public void testConstructorValido() {

	        assertNotNull(coche);
	        assertEquals(ID_VALIDO, coche.getId());
	        assertEquals(CONSUMO_VALIDO, coche.getConsumoMedioLitrosPor100Km(), 0.001);
	        assertFalse(coche.esCocheElectrico());
	        assertFalse(coche.esMotoElectrica());
	        
	        // autonomia = (capacidad(45)/consumo)*100
	        assertEquals(500.0, coche.getKmAutonomia(), 0.001);
	    }

	 
	    
	    @Test
	    public void testFalloConsumoMuyCercaCero() {
	        // Consumo <= 0
	        new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                        KMTOTALES_VALIDOS, 0.000000001);
	    }
	   

	    @Test(expected = IllegalArgumentException.class)
	    public void testFalloConsumoCero() {
	        // Consumo <= 0
	        new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                        KMTOTALES_VALIDOS, 0.0);
	    }
	    
	    @Test(expected = IllegalArgumentException.class)
	    public void testFalloConsumoNegativo() {
	        // Consumo <= 0
	        new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                        KMTOTALES_VALIDOS, -0.1);
	    }
	   
	    
	  //-------------------------Tests de getters--------------------------------------
	    
	    
	    @Test
	    public void testConsumoMedio100KmKW() {
	    	assertEquals(CONSUMO_VALIDO, coche.getConsumoMedioLitrosPor100Km(), 0.001);
	    }
	    
	    @Test
	    public void testNumeroOcupantes() {
	    	assertEquals(0,coche.getNumeroOcupantes()); // se inicializa a 0
	    }
	    
	    @Test
	    public void testLitrosCombustibleActual() {
	    	assertEquals(45,coche.getLNivelCombustibleActual(),0.0001); // se iniciliza a 45 la capacidad maxima
	    }
	    
	    @Test
	    public void testRecarga() {
	    	assertEquals(0,coche.getRecarga(),0.0001);
	    
	    	
	    	coche2.setLitrosNivelCombustibleActual(30.0);
	    	assertEquals(15.0,coche2.getRecarga(),0.0001);
	    }
	   
	  //-------------------------Tests de esElectrico--------------------------------------
	    
	    @Test
	    public void testesCocheElectrico() {
	    	assertFalse(coche.esCocheElectrico());
	    }
	    
	    @Test
	    public void testesMotoElectrico() {
	    	assertFalse(coche.esMotoElectrica());
	    }
	    
	  //-------------------------Tests de setConsumoMedio--------------------------------------
	    
	    @Test
	    public void testsetConsumoMedioLitrosPor100Km() {
	    	coche.setConsumoMedioLitrosPor100Km(5.0);
	    	assertEquals(5.0, coche.getConsumoMedioLitrosPor100Km(), 0.001);
	    }
	    
	    @Test (expected = IllegalArgumentException.class)
	    public void testsetConsumoMedioKWNegativo() {
	    	coche.setConsumoMedioLitrosPor100Km(-0.1);
	    }
	    
	    @Test (expected = IllegalArgumentException.class)
	    public void testsetConsumoMedioKWCero() {
	    	coche.setConsumoMedioLitrosPor100Km(0.0);
	    }
	    
	    @Test 
	    public void testsetConsumoMedioKWCeroCerca() {
	    	coche.setConsumoMedioLitrosPor100Km(0.0000001);
	    }
	    
	  //-------------------------Tests de setCombustibleActual--------------------------------------
	    @Test
	    public void testsetCombustible() {
	    	coche2.setLitrosNivelCombustibleActual(30.0);
	    	assertEquals(30.0,coche2.getLNivelCombustibleActual(),0.0001);
	    }
	    
	    @Test 
	    public void testsetCombustibleCero() {
	    	coche2.setLitrosNivelCombustibleActual(0.0);
	    }
	    
	    @Test (expected = IllegalArgumentException.class)
	    public void testsetCombustibleNegativo() {
	    	coche2.setLitrosNivelCombustibleActual(-0.1);
	    }
	    
	    @Test (expected = IllegalArgumentException.class)
	    public void testsetCombustibleNegativoCerca() {
	    	coche2.setLitrosNivelCombustibleActual(-0000000.1);
	    }
	    
	    @Test 
	    public void testsetCombustibleMaximo() {
	    	coche2.setLitrosNivelCombustibleActual(45.0);
	    }
	    
	    @Test (expected = IllegalArgumentException.class)
	    public void testsetCombustiblePasandoMaximo() {
	    	coche2.setLitrosNivelCombustibleActual(45.1);
	    }
	    
	    @Test (expected = IllegalArgumentException.class)
	    public void testsetCombustiblePasandoMaximoCerca() {
	    	coche2.setLitrosNivelCombustibleActual(45.0000001);
	    }
	    
	    
	  //-------------------------Tests de setNumeroOcupantes----------------------------------------
	    
	    @Test
	    public void testsetNumeroOcupantes() {
	    	coche.setNumeroOcupantes(3);
	    	assertEquals(3, coche.getNumeroOcupantes(), 0.001);
	    }
	    
	    @Test (expected = IllegalArgumentException.class)
	    public void testsetNumeroOcupantesFueradeLimiteInferior() {
	    	coche.setNumeroOcupantes(0);
	    }
	    
	    @Test (expected = IllegalArgumentException.class)
	    public void testsetNumeroOcupantesFueradeLimiteSuperior() {
	    	coche.setNumeroOcupantes(6);
	    }
	    
	    

	  //-------------------------Tests de calcular la fianza--------------------------------------
	    @Test
	    public void testGetFianzaAPagar() {
	        double fianza = FIANZA_BASE+FIANZA_BASE*0.05*coche.getNumeroOcupantes();
	        assertEquals(fianza, coche.getFianzaAPagar(FIANZA_BASE), 0.001);
	    }
	    
	  //-------------------------Tests de Calcular autonomia--------------------------------------

	    @Test
	    public void testCalcularAutonomia() {
	        // Test con valores diferentes
	        GasolineVehicle car = new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                                        KMTOTALES_VALIDOS, 5.0);
	        
	        assertEquals(900.0, car.calcularAutonomia(), 0.001);
	    }
	    
	    
	    
	  //-------------------------Tests de toString--------------------------------------

	    @Test
	    public void testToString() {
	    	 GasolineVehicle vehiculo = new GasolineVehicle("ID_G","Ford","Focus","1234ABC", 
	                 1000.0, 5.0);

	         String expected = "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= 1234ABC, Autonomia= 900.0 km, KmTotales= 1000.0 km Litros de combustible actual= 45.0 L Consumo medio cada 100 km= 5.0 L";

	        
	         assertEquals(expected,vehiculo.toString());
	        
	       
	    }

	  //-------------------------Tests de clone--------------------------------------
	    @Test
	    public void testClone() {
	    	GasolineVehicle clon = coche.clone(); 
			coche = new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                KMTOTALES_VALIDOS, CONSUMO_VALIDO);
			double fianzaEjemplo = 200.0;
	        assertNotSame(clon, coche);       
	        assertEquals(clon, coche);
	        assertEquals(coche.getLNivelCombustibleActual(), clon.getLNivelCombustibleActual(), 0.001);
	        assertEquals(coche.getConsumoMedioLitrosPor100Km(), clon.getConsumoMedioLitrosPor100Km(), 0.001);
	        assertEquals(coche.getNumeroOcupantes(), clon.getNumeroOcupantes(), 0.001);
	        assertEquals(coche.calcularAutonomia(), clon.calcularAutonomia(), 0.001);
	        assertEquals(coche.getFianzaAPagar(fianzaEjemplo), clon.getFianzaAPagar(fianzaEjemplo), 0.001);
	    }
	    
	  //-------------------------Tests de equals--------------------------------------
	    
	    @Test
	    public void testEqualsGasolineVehicleDiferenteConsumo() {
	        GasolineVehicle g1 = new GasolineVehicle("G1", "Fiat", "500", "1234AAA", 1000.0, 5.0);
	        GasolineVehicle g2 = new GasolineVehicle("G1", "Fiat", "500", "1234AAA", 1000.0, 8.0);
	        
	        assertFalse(g1.equals(g2));
	    }

	    @Test
	    public void testEqualsDiferenteClase() {
	        GasolineVehicle g1 = new GasolineVehicle("G1", "Fiat", "500", "1234AAA", 1000.0, 5.0);
	        String noEsUnVehiculo = "Soy un String";
	        
	        assertFalse(g1.equals(noEsUnVehiculo));
	    }

	    @Test
	    public void testEqualsMismoObjeto() {
	        GasolineVehicle g1 = new GasolineVehicle("G1", "Fiat", "500", "1234AAA", 1000.0, 5.0);
	        GasolineVehicle g2 = new GasolineVehicle("G1", "Fiat", "500", "1234AAA", 1000.0, 5.0);
	        
	        assertTrue("Objetos idénticos en atributos", g1.equals(g2));
	    }

}
