package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.vehiculos.GasolineVehicle;

public class GasolineVehicleTest {

	 private static final String ID_VALIDO = "EC01";
	    private static final String MARCA_VALIDA = "Tesla";
	    private static final String MODELO_VALIDO = "Model 3";
	    private static final String MATRICULA_VALIDA = "1234ABC";
	    private static final double KMTOTALES_VALIDOS = 5000.0;
	    private static final double CONSUMO_VALIDO = 9.0;
	    private static final double FIANZA_BASE = 100.0;
	    private GasolineVehicle coche;

	  //-------------------------Tests de constructor--------------------------------------
	    
	    @Before
	    public void setUp() {
	    	 coche = new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                 KMTOTALES_VALIDOS,CONSUMO_VALIDO);
	    }
	    @Test
	    public void testConstructorValido() {
	        GasolineVehicle coche = new GasolineVehicle(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
	                                        KMTOTALES_VALIDOS,CONSUMO_VALIDO);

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
	        GasolineVehicle original = new GasolineVehicle("ID_ORIGINAL", "Kia", "EV6", "1234NSW", 100.0, 5.0);
	        original.nuevoAlquiler(20.0); // KmTotales: 120.0
	        
	        GasolineVehicle clonado = original.clone();
	        
	        // 1. Identidad: Debe ser una nueva instancia
	        assertNotSame(original, clonado);

	        // 2. Igualdad Lógica (misma Matrícula)
	        assertEquals(original, clonado); 
	        
	        // 3. Copia Profunda (Atributos de Vehiculo)
	        clonado.nuevoAlquiler(50.0); 
	        
	        // Verificar que el ORIGINAL no cambió
	        assertEquals(120.0, original.getKmTotales(), 0.001); 
	        assertEquals(1, original.getKmPorAlquiler().size()); // Original solo tiene 1 alquiler (20.0)

	        // Verificar que el CLONADO tiene el nuevo alquiler
	        assertEquals(170.0, clonado.getKmTotales(), 0.001); // 120.0 + 50.0
	        assertEquals(2, clonado.getKmPorAlquiler().size()); // Clon tiene 2 alquileres (20.0, 50.0)
	        
	        // 4. Copia de Atributos Propios (ElectricCar)
	        assertEquals(original.getConsumoMedioLitrosPor100Km(), clonado.getConsumoMedioLitrosPor100Km(), 0.001);
	    }
	    
	  //-------------------------Tests de equals--------------------------------------

}
