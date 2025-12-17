package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.vehiculos.ElectricMoto;
/**
 * Test Moto
 * @author jaiandr, jorglop.
 *
 */
public class ElectricMotoTest {

    private static final String ID_VALIDO = "EC01";
    private static final String MARCA_VALIDA = "Yamaha";
    private static final String MODELO_VALIDO = "Modelo";
    private static final String MATRICULA_VALIDA = "1234ABC";
    private static final double KMTOTALES_VALIDOS = 5000.0;
    private static final double PORCENTAJE_CARGA_VALIDO = 85.0;
    private static final double CAPACIDAD_VALIDA = 6.0;
    private static final double CONSUMO_VALIDO = 0.2;       // Mayor que 0
    private static final double FIANZA_BASE = 100.0;
    private ElectricMoto moto;

  //-------------------------Tests de constructor--------------------------------------
    
    @Before
    public void setUp() {
    	 moto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                 KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                 CAPACIDAD_VALIDA, CONSUMO_VALIDO);
    }
    @Test
    public void testConstructorValido() {
        ElectricMoto moto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        CAPACIDAD_VALIDA, CONSUMO_VALIDO);

        assertNotNull(moto);
        assertEquals(ID_VALIDO, moto.getId());
        assertEquals(CAPACIDAD_VALIDA, moto.getCapacidadBateriaKW(), 0.001);
        assertEquals(CONSUMO_VALIDO, moto.getConsumoMedio100KmKW(), 0.001);
        assertTrue(moto.esMotoElectrica());
        
        // Verifica que la autonomía se calculó y asignó correctamente
        // Autonomia = (40.0 / 0.2) * 100 = 20000.0 km
        assertEquals(3000.0, moto.getKmAutonomia(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFalloCapacidadBateriaBaja() {
        // Capacidad < 4
        new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                        3.9, CONSUMO_VALIDO);
    }
    
    @Test
    public void testCapacidadBateriaLimiteInferior() {
        // Capacidad = 4 (Límite inferior)
        ElectricMoto moto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        4.0, CONSUMO_VALIDO);
        assertNotNull(moto);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFalloCapacidadBateriaAlta() {
        // Capacidad > 11
        new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                        11.1, CONSUMO_VALIDO);
    }

    @Test
    public void testCapacidadBateriaLimiteSuperior() {
        // Capacidad = 11 (Límite superior)
        ElectricMoto moto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        11.0, CONSUMO_VALIDO);
        assertNotNull(moto);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFalloConsumoCero() {
        // Consumo <= 0
        new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                        CAPACIDAD_VALIDA, 0.0);
    }
    
  //-------------------------Tests de getters--------------------------------------
    
    @Test
    public void testgetCapacidadBateriaKW() {
    	assertEquals(CAPACIDAD_VALIDA, moto.getCapacidadBateriaKW(), 0.001);
    }
    
    @Test
    public void testConsumoMedio100KmKW() {
    	assertEquals(CONSUMO_VALIDO, moto.getConsumoMedio100KmKW(), 0.001);
    }
    
  //-------------------------Tests de esElectrico--------------------------------------
    
    @Test
    public void testesCocheElectrico() {
    	assertFalse(moto.esCocheElectrico());
    }
    
    @Test
    public void testesMotoElectrico() {
    	assertTrue(moto.esMotoElectrica());
    }

    
  //-------------------------Tests de setCapacidad--------------------------------------
    @Test
    public void testsetCapacidadBateriaKW() {
    	moto.setCapacidadBateriaKW(6.0);
    	assertEquals(6.0, moto.getCapacidadBateriaKW(), 0.001);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetCapacidadBateriaKWFueradeLimiteInferior() {
    	moto.setCapacidadBateriaKW(3.9);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetCapacidadBateriaKWFueradeLimiteSuperior() {
    	moto.setCapacidadBateriaKW(11.1);
    }
    
  //-------------------------Tests de setConsumoMedio--------------------------------------
    
    @Test
    public void testsetConsumoMedio100KmKW() {
    	moto.setConsumoMedio100KmKW(41.0);
    	assertEquals(41.0, moto.getConsumoMedio100KmKW(), 0.001);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetConsumoMedioKWNegativo() {
    	moto.setConsumoMedio100KmKW(-10);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetConsumoMedioKWCero() {
    	moto.setConsumoMedio100KmKW(0);
    }
    
  //-------------------------Tests de setNumeroOcupantes----------------------------------------
    
    @Test
    public void testsetNumeroOcupantes() {
    	moto.setNumeroOcupantes(1);
    	assertEquals(1, moto.getNumeroOcupantes(), 0.001);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetNumeroOcupantesFueradeLimiteInferior() {
    	moto.setNumeroOcupantes(0);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetNumeroOcupantesFueradeLimiteSuperior() {
    	moto.setNumeroOcupantes(3);
    }

  //-------------------------Tests de calcular la fianza--------------------------------------
    @Test
    public void testGetFianzaAPagar() {
        double fianza = FIANZA_BASE-FIANZA_BASE*0.1;
        assertEquals(fianza, moto.getFianzaAPagar(FIANZA_BASE), 0.001);
    }
    
  //-------------------------Tests de Calcular autonomia--------------------------------------

    @Test
    public void testCalcularAutonomia() {
        ElectricMoto moto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        6.0, 0.5); 
        //(6.0/0.5)*100 = 1200
        assertEquals(1200.0, moto.calcularAutonomia(), 0.001);
    }
    
  //-------------------------Tests de toString--------------------------------------

    @Test
    public void testToString() {
    	 ElectricMoto vehiculo = new ElectricMoto("ID_G","Ford","Focus","MTR-001", 
                 1000.0, 50.0, 6.0, 0.5);

         String expected = "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= MTR-001, Autonomia= 1200.0 km, KmTotales= 1000.0 km Porcentaje de Bateria actual: 50.0 Capacidad de la bateria: 6.0 kw Consumo medio cada 100 km: 0.5 kw";

        
         assertEquals(expected,vehiculo.toString());
        
    }

  //-------------------------Tests de clone--------------------------------------
    @Test
    public void testClone() {
        ElectricMoto clon = moto.clone(); 
		moto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                CAPACIDAD_VALIDA, CONSUMO_VALIDO);
		double fianzaEjemplo = 200.0;
        assertNotSame(clon, moto);       
        assertEquals(clon, moto);
        assertEquals(moto.getCapacidadBateriaKW(), clon.getCapacidadBateriaKW(), 0.001);
        assertEquals(moto.getConsumoMedio100KmKW(), clon.getConsumoMedio100KmKW(), 0.001);
        assertEquals(moto.getNumeroOcupantes(), clon.getNumeroOcupantes(), 0.001);
        assertEquals(moto.calcularAutonomia(), clon.calcularAutonomia(), 0.001);
        assertEquals(moto.getFianzaAPagar(fianzaEjemplo), clon.getFianzaAPagar(fianzaEjemplo), 0.001);
    }
    
  //-------------------------Tests de equals--------------------------------------
    @Test
    public void testEqualsDiferenteCapacidadBateria() {
        ElectricMoto otraMoto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                4.0, CONSUMO_VALIDO); 
        assertFalse(moto.equals(otraMoto));
    }
    @Test
    public void testEqualsDiferenteConsumo() {       
        ElectricMoto otraMoto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                CAPACIDAD_VALIDA, 0.5); 
        assertFalse(moto.equals(otraMoto));
    }
    @Test
    public void testEqualsExactamenteIguales() {
        ElectricMoto clon = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                CAPACIDAD_VALIDA, CONSUMO_VALIDO);
       assertTrue( moto.equals(clon));
    }
    
}