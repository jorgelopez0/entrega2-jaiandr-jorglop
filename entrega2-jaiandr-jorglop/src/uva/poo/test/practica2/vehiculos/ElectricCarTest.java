package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.ElectricMoto;
/**
 * Test electric car
 * @author jaiandr, jorglop.
 *
 */
public class ElectricCarTest {

    private static final String ID_VALIDO = "EC01";
    private static final String MARCA_VALIDA = "Tesla";
    private static final String MODELO_VALIDO = "Model 3";
    private static final String MATRICULA_VALIDA = "1234ABC";
    private static final double KMTOTALES_VALIDOS = 5000.0;
    private static final double PORCENTAJE_CARGA_VALIDO = 85.0;
    private static final double CAPACIDAD_VALIDA = 40.0;     // Entre 30 y 65
    private static final double CONSUMO_VALIDO = 0.2;       // Mayor que 0
    private static final double FIANZA_BASE = 100.0;
    private ElectricCar coche;

  //-------------------------Tests de constructor--------------------------------------
    
    @Before
    public void setUp() {
    	 coche = new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                 KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                 CAPACIDAD_VALIDA, CONSUMO_VALIDO);
    }
    @Test
    public void testConstructorValido() {
        ElectricCar coche = new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        CAPACIDAD_VALIDA, CONSUMO_VALIDO);

        assertNotNull(coche);
        assertEquals(ID_VALIDO, coche.getId());
        assertEquals(CAPACIDAD_VALIDA, coche.getCapacidadBateriaKW(), 0.001);
        assertEquals(CONSUMO_VALIDO, coche.getConsumoMedio100KmKW(), 0.001);
        assertTrue(coche.esCocheElectrico());
        
        // Verifica que la autonomía se calculó y asignó correctamente
        // Autonomia = (40.0 / 0.2) * 100 = 20000.0 km
        assertEquals(20000.0, coche.getKmAutonomia(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFalloCapacidadBateriaBaja() {
        // Capacidad < 30
        new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                        29.9, CONSUMO_VALIDO);
    }
    
    @Test
    public void testCapacidadBateriaLimiteInferior() {
        // Capacidad = 30 (Límite inferior)
        ElectricCar car = new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        30.0, CONSUMO_VALIDO);
        assertNotNull(car);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFalloCapacidadBateriaAlta() {
        // Capacidad > 65
        new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                        65.1, CONSUMO_VALIDO);
    }

    @Test
    public void testCapacidadBateriaLimiteSuperior() {
        // Capacidad = 65 (Límite superior)
        ElectricCar car = new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        65.0, CONSUMO_VALIDO);
        assertNotNull(car);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFalloConsumoCero() {
        // Consumo <= 0
        new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                        CAPACIDAD_VALIDA, 0.0);
    }
    
  //-------------------------Tests de getters--------------------------------------
    
    @Test
    public void testgetCapacidadBateriaKW() {
    	assertEquals(CAPACIDAD_VALIDA, coche.getCapacidadBateriaKW(), 0.001);
    }
    
    @Test
    public void testConsumoMedio100KmKW() {
    	assertEquals(CONSUMO_VALIDO, coche.getConsumoMedio100KmKW(), 0.001);
    }
    
  //-------------------------Tests de esElectrico--------------------------------------
    
    @Test
    public void testesCocheElectrico() {
    	assertTrue(coche.esCocheElectrico());
    }
    
    @Test
    public void testesMotoElectrico() {
    	assertFalse(coche.esMotoElectrica());
    }

    
  //-------------------------Tests de setCapacidad--------------------------------------
    @Test
    public void testsetCapacidadBateriaKW() {
    	coche.setCapacidadBateriaKW(41.0);
    	assertEquals(41.0, coche.getCapacidadBateriaKW(), 0.001);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetCapacidadBateriaKWFueradeLimiteInferior() {
    	coche.setCapacidadBateriaKW(29.9);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetCapacidadBateriaKWFueradeLimiteSuperior() {
    	coche.setCapacidadBateriaKW(65.1);
    }
    
  //-------------------------Tests de setConsumoMedio--------------------------------------
    
    @Test
    public void testsetConsumoMedio100KmKW() {
    	coche.setConsumoMedio100KmKW(41.0);
    	assertEquals(41.0, coche.getConsumoMedio100KmKW(), 0.001);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetConsumoMedioKWNegativo() {
    	coche.setConsumoMedio100KmKW(-10);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetConsumoMedioKWCero() {
    	coche.setConsumoMedio100KmKW(0);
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
        ElectricCar car = new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        50.0, 0.5); // 50kW / 0.5kW/100km * 100 = 10000 km
        
        assertEquals(10000.0, car.calcularAutonomia(), 0.001);
    }
    
    
    
  //-------------------------Tests de toString--------------------------------------

    @Test
    public void testToString() {
    	 ElectricCar vehiculo = new ElectricCar("ID_G","Ford","Focus","1234ABC", 
                 1000.0, 50.0, 40.0, 0.5);

         String expected = "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= 1234ABC, Autonomia= 8000.0 km, KmTotales= 1000.0 km Porcentaje de Bateria actual: 50.0 Capacidad de la bateria: 40.0 kw Consumo medio cada 100 km: 0.5 kw";

        
         assertEquals(expected,vehiculo.toString());
        
       
    }

  //-------------------------Tests de clone--------------------------------------
    @Test
    public void testClone() {
    	ElectricCar clon = coche.clone(); 
		coche = new ElectricCar(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                CAPACIDAD_VALIDA, CONSUMO_VALIDO);
		double fianzaEjemplo = 200.0;
        assertNotSame(clon, coche);       
        assertEquals(clon, coche);
        assertEquals(coche.getCapacidadBateriaKW(), clon.getCapacidadBateriaKW(), 0.001);
        assertEquals(coche.getConsumoMedio100KmKW(), clon.getConsumoMedio100KmKW(), 0.001);
        assertEquals(coche.getNumeroOcupantes(), clon.getNumeroOcupantes(), 0.001);
        assertEquals(coche.calcularAutonomia(), clon.calcularAutonomia(), 0.001);
        assertEquals(coche.getFianzaAPagar(fianzaEjemplo), clon.getFianzaAPagar(fianzaEjemplo), 0.001);
    }
    
  //-------------------------Tests de equals--------------------------------------
    @Test
    public void testEqualsElectricCarCochesIguales() {
        ElectricCar coche1 = new ElectricCar("C1", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 50.0, 15.0);
        ElectricCar cocheIgual = new ElectricCar("C2", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 50.0, 15.0);
        assertTrue(coche1.equals(cocheIgual));

    }
    
    @Test
    public void testEqualsElectricCarCochesDistintaCapacidad() {
        ElectricCar coche1 = new ElectricCar("C1", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 50.0, 15.0);
        ElectricCar cocheDistintaCapacidad = new ElectricCar("C3", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 60.0, 15.0);
        assertFalse(coche1.equals(cocheDistintaCapacidad));
    }
    
    @Test
    public void testEqualsElectricCarCochesDistintaMatricula() {
        ElectricCar coche1 = new ElectricCar("C1", "Tesla", "Model 3", "1234BCB", 1000.0, 80.0, 60.0, 15.0);
        ElectricCar cocheDistintaCapacidad = new ElectricCar("C3", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 60.0, 15.0);
        assertFalse(coche1.equals(cocheDistintaCapacidad));
    }
    
    @Test
    public void testEqualsElectricCarCochesDistintaCapacidadYConsumo() {
        ElectricCar coche1 = new ElectricCar("C1", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 40.0, 10.0);
        ElectricCar cocheDistintaCapacidad = new ElectricCar("C3", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 60.0, 15.0);
        assertFalse(coche1.equals(cocheDistintaCapacidad));
    }
    
    @Test
    public void testEqualsElectricCarCochesDistintaConsumo() {
        ElectricCar coche1 = new ElectricCar("C1", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 50.0, 15.0);
        ElectricCar cocheDistintoConsumo = new ElectricCar("C4", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 50.0, 20.0);
        assertFalse(coche1.equals(cocheDistintoConsumo));
    }
    
    @Test
    public void testEqualsElectricCarCochesConMoto() {
        ElectricCar coche1 = new ElectricCar("C1", "Tesla", "Model 3", "1234BBB", 1000.0, 80.0, 50.0, 15.0);
        ElectricMoto moto = new ElectricMoto("M1", "Yamaha", "Neo", "1234BBB", 1000.0, 80.0, 10.0, 5.0);
        assertFalse(coche1.equals(moto));
    }
    
    
    
}