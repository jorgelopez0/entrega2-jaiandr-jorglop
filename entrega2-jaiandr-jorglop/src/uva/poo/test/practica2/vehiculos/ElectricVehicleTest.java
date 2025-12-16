package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;
import uva.poo.practica2.vehiculos.ElectricVehicle;
import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.ElectricMoto;

import org.junit.Test;
import org.junit.Before;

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

}
