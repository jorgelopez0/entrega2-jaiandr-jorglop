package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.ElectricMoto;

public class ElectricMotoTest {

    // Valores válidos de ejemplo
    private static final String ID_VALIDO = "EC01";
    private static final String MARCA_VALIDA = "Tesla";
    private static final String MODELO_VALIDO = "Model 3";
    private static final String MATRICULA_VALIDA = "ELEC-001";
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
        // Autonomia = (6.0 / 0.2) * 100 = 3000.0 km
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
    	moto.setCapacidadBateriaKW(41.0);
    	assertEquals(41.0, moto.getCapacidadBateriaKW(), 0.001);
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
        double fianza = FIANZA_BASE+FIANZA_BASE*0.05*moto.getNumeroOcupantes();
        assertEquals(fianza, moto.getFianzaAPagar(FIANZA_BASE), 0.001);
    }
    
  //-------------------------Tests de Calcular autonomia--------------------------------------

    @Test
    public void testCalcularAutonomia() {
        // Test con valores diferentes
        ElectricMoto moto = new ElectricMoto(ID_VALIDO, MARCA_VALIDA, MODELO_VALIDO, MATRICULA_VALIDA, 
                                        KMTOTALES_VALIDOS, PORCENTAJE_CARGA_VALIDO, 
                                        6.0, 0.5); // 6kW / 0.5kW/100km * 100 = 1200 km
        
        assertEquals(1200.0, moto.calcularAutonomia(), 0.001);
    }
  //-------------------------Tests de Calcular el alquiler--------------------------------------
    
    
    
  //-------------------------Tests de toString--------------------------------------

    @Test
    public void testToString() {
        ElectricMoto vehiculo = new ElectricMoto("ID_G","Ford","Focus","MTR-001", 
                1000.0, 50.0, 6.0, 0.5);

        String expected = "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= MTR-001, Autonomia= 1200.0 km, KmTotales= 1000.0 km Porcentaje de Bateria actual: 50.0 kw Capacidad de la bateria: 6.0 kw Consumo medio cada 100 km: 0.5 kw";
        
        assertEquals(expected,vehiculo.toString());
    }

  //-------------------------Tests de clone--------------------------------------
    @Test
    public void testClone() {
        ElectricMoto original = new ElectricMoto("ID_ORIGINAL", "Kia", "EV6", "CLO-N01", 100.0, 90.0, 45.0, 0.4);
        original.nuevoAlquiler(20.0); // KmTotales: 120.0
        
        ElectricMoto clonado = original.clone();
        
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
        assertEquals(original.getCapacidadBateriaKW(), clonado.getCapacidadBateriaKW(), 0.001);
    }
    
  //-------------------------Tests de equals--------------------------------------
}