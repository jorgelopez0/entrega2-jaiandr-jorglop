package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;
import uva.poo.practica2.vehiculos.ElectricVehicle;
import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.ElectricMoto;

import org.junit.Test;
import org.junit.Before;
/**
 * Test electric vehicle
 * @author jaiandr, jorglop.
 *
 */
public class ElectricVehicleTest {
	private ElectricVehicle coche;
	private ElectricVehicle moto;
	
	@Before
	public void setUp(){
		 coche = new ElectricCar("ID_G","Ford","Focus","1234ABC", 
	                1000.0, 50.0, 40.0, 0.5);
		 moto = new ElectricMoto("ID_G","Ford","Focus","1234ABC", 
                 1000.0, 50.0, 6.0, 0.5);
	}
	
	//-------------------------Tests de constructor--------------------------------------

	@Test
	public void testCocheElectricoValido() {
		assertEquals(50.0,coche.getPorcentajeCargaBateria(),0.0001);
	}
	
	@Test
	public void testMotoElectricoValido() {
		assertEquals(50.0,moto.getPorcentajeCargaBateria(),0.0001);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testPorcentajeInvalidoInferior() {
		new ElectricCar("ID_G","Ford","Focus","1234ABC", 
                1000.0, -0.1, 40.0, 0.5);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testPorcentajeInvalidoInferiorCerca() {
		new ElectricCar("ID_G","Ford","Focus","1234ABC", 
                1000.0, -0.000000000001, 40.0, 0.5);
	}
	
	@Test 
	public void testPorcentajeCero() {
		new ElectricCar("ID_G","Ford","Focus","1234ABC", 
                1000.0, 0.0, 40.0, 0.5);
	}
	
	@Test 
	public void testPorcentajeCien() {
		new ElectricCar("ID_G","Ford","Focus","1234ABC", 
                1000.0, 100.0, 40.0, 0.5);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testPorcentajeInvalidoSuperior() {
		new ElectricCar("ID_G","Ford","Focus","1234ABC", 
                1000.0, 100.1, 40.0, 0.5);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testPorcentajeInvalidoSuperiorCerca() {
		new ElectricCar("ID_G","Ford","Focus","1234ABC", 
                1000.0, 100.000000001, 40.0, 0.5);
	}
	
	//-------------------------Tests de getters--------------------------------------
	@Test
	public void testGetRecarga() {
		double recarga = coche.getCapacidadBateriaKW() * ((100 - coche.getPorcentajeCargaBateria())/100);
		assertEquals(recarga,coche.getRecarga(),0.0001);
		// la capacidad es 40 la recarga deberia ser 20
		assertEquals(20,coche.getRecarga(),0.0001);
	}
	
	@Test 
	public void testGetPorcentajeBateria() {
		assertEquals(50.0,coche.getPorcentajeCargaBateria(),0.00001);
	}
	
	//-------------------------Tests de set porcentaje--------------------------------------
	
	@Test
	public void testSetPorcentaje() {
		coche.setPorcentajeCargaBateria(30.0);
		assertEquals(30.0,coche.getPorcentajeCargaBateria(),0.00001);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testSetPorcentajeInferiorLimite() {
		coche.setPorcentajeCargaBateria(-0.1);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testSetPorcentajeSuperiorLimite() {
		coche.setPorcentajeCargaBateria(100.1);
	}
	
	@Test
	public void testSetPorcentajeInferiorLimiteExacto() {
		coche.setPorcentajeCargaBateria(0.0);
	}
	
	@Test 
	public void testSetPorcentajeSuperiorLimiteExacto() {
		coche.setPorcentajeCargaBateria(100.0);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testSetPorcentajeInferiorLimiteCerca() {
		coche.setPorcentajeCargaBateria(-0.00000000001);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testSetPorcentajeSuperiorLimiteCerca() {
		coche.setPorcentajeCargaBateria(100.00000000001);
	}
	
	
	//-------------------------Tests de toString--------------------------------------
	
	@Test
    public void testToStringElectricCar() {
		 ElectricCar vehiculo = new ElectricCar("ID_G","Ford","Focus","1234ABC", 
                 1000.0, 50.0, 40.0, 0.5);

        String expected =  "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= 1234ABC, Autonomia= 8000.0 km, KmTotales= 1000.0 km Porcentaje de Bateria actual: 50.0 Capacidad de la bateria: 40.0 kw Consumo medio cada 100 km: 0.5 kw";
        
        assertEquals(vehiculo.toString(),expected);
    }
	
	@Test
    public void testToStringElectricMoto() {
		 ElectricMoto vehiculo = new ElectricMoto("ID_G","Ford","Focus","1234ABC", 
                 1000.0, 50.0, 6.0, 0.5);

         String expected = "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= 1234ABC, Autonomia= 1200.0 km, KmTotales= 1000.0 km Porcentaje de Bateria actual: 50.0 Capacidad de la bateria: 6.0 kw Consumo medio cada 100 km: 0.5 kw";

        
         assertEquals(expected,vehiculo.toString());
	}
	
	//-------------------------Tests de clone--------------------------------------
	@Test
    public void testClone() {
        ElectricVehicle clon = coche.clone(); 
		coche = new ElectricCar("ID_G","Ford","Focus","1234ABC", 1000.0, 50.0, 40.0, 0.5);
        assertNotSame(clon, coche);       
        assertEquals(clon, coche);
        assertEquals(coche.getCapacidadBateriaKW(), clon.getCapacidadBateriaKW(), 0.001);
        assertEquals(coche.getRecarga(), clon.getRecarga(), 0.001);
        assertEquals(coche.getPorcentajeCargaBateria(), clon.getPorcentajeCargaBateria(), 0.001);
    }
	
	//-------------------------Tests de equals--------------------------------------
	@Test
	public void testEqualsElectricVehicleMismoObjeto() {
	    ElectricCar c1 = new ElectricCar("ID1", "Tesla", "M3", "1234BBB", 1000.0, 80.0, 50.0, 15.0);
	    ElectricCar c2 = new ElectricCar("ID1", "Tesla", "M3", "1234BBB", 1000.0, 80.0, 50.0, 15.0);
	    
	    assertTrue("Objetos con mismos atributos deben ser iguales", c1.equals(c2));
	}

	@Test
	public void testEqualsElectricVehicleDiferenteMatricula() {
	    ElectricCar c1 = new ElectricCar("ID1", "Tesla", "M3", "1111AAA", 1000.0, 80.0, 50.0, 15.0);
	    ElectricCar c2 = new ElectricCar("ID1", "Tesla", "M3", "2222BBB", 1000.0, 80.0, 50.0, 15.0);
	    
	    assertFalse("Debe ser false si super.equals falla por matrícula", c1.equals(c2));
	}

	@Test
	public void testEqualsElectricVehicleDiferenteCapacidad() {
	    ElectricCar c1 = new ElectricCar("C1", "T", "M", "1234BBB", 1000.0, 80.0, 40.0, 10.0);
	    ElectricCar c2 = new ElectricCar("C1", "T", "M", "1234BBB", 1000.0, 80.0, 60.0, 15.0);
	    
	    assertFalse("Misma autonomía pero distinta capacidad", c1.equals(c2));
	}

}
