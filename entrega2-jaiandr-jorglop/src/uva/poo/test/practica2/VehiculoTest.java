package uva.poo.test.practica2;

import static org.junit.Assert.*;

import  org.junit.Test;

import uva.poo.practica2.*;



public class VehiculoTest {

	@Test
	public void vehiculoValido() {
		Vehiculo vehiculo = new Vehiculo("ID","marca","modelo","matricula",800,100000);
		assertNotNull(vehiculo);
		assertEquals("ID",vehiculo.getId());
		assertEquals("marca",vehiculo.getMarca());
		assertEquals("matricula",vehiculo.getMatricula());
		assertEquals(800,vehiculo.getKmAutonomia());
		assertEquals(100000,vehiculo.getKmTotales());
	}

}
