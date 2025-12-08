package uva.poo.test.practica2;

import static org.junit.Assert.*;

import  org.junit.Test;

import uva.poo.practica2.*;

public class VehiculoTest {

	@Test
	public void vehiculoValido() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",vehiculo.calcularAutonomia(7),100000,7);
		assertNotNull(vehiculo);
		assertEquals("ID",vehiculo.getId());
		assertEquals("marca",vehiculo.getMarca());
		assertEquals("matricula",vehiculo.getMatricula());
		assertEquals(800,vehiculo.getKmAutonomia(),0.001);
		assertEquals(100000,vehiculo.getKmTotales(),0.001);
	}
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorIdNulo() {
		new GasolineVehicle(null,"marca","modelo","matricula",800,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorIdVacio() {
		new GasolineVehicle("","marca","modelo","matricula",800,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMarcaNulo() {
		new GasolineVehicle("id",null,"modelo","matricula",800,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMarcaVacio() {
		new GasolineVehicle("id","","modelo","matricula",800,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorModeloNulo() {
		new GasolineVehicle("id","marca",null,"matricula",800,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorModeloVacio() {
		new GasolineVehicle("id","marca","","matricula",800,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMatriculaNulo() {
		new GasolineVehicle(null,"marca","modelo",null,800,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMatriculaVacio() {
		new GasolineVehicle("","marca","modelo","",800,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloKmAutonomiaNegativo() {
		new GasolineVehicle("id","marca","modelo","matricula",-8,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorKmTotalesNegativo() {
		new GasolineVehicle("id","marca","modelo","matricula",800,-100000,7);
    }
	
	// Tests de getters y setters
	
	@Test
	public void getIdTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		assertEquals("ID",vehiculo.getId());
	}
	
	@Test
	public void getMarcaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		assertEquals("marca",vehiculo.getMarca());
	}
	
	@Test
	public void getModeloTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		assertEquals("modelo",vehiculo.getModelo());
	}
	
	@Test
	public void getMatriculaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		assertEquals("matricula",vehiculo.getMatricula());
	}
	
	@Test
	public void getKmAutonomiaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		assertEquals(800,vehiculo.getKmAutonomia(),0.0001);
	}
	
	@Test
	public void getKmTotalesTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		assertEquals(100000,vehiculo.getKmTotales(),0.0001);
	}
	
	@Test
	public void getKmPorAlquilerTest() {
		new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		// No se como hacer este
	}
	
	@Test
	public void nuevoAlquilerTest() {
		// tampoco se como hacerlo de momento
	}
	
	@Test
	public void setKmTotalesTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		vehiculo.setKmTotales(110000);
		assertEquals(110000,vehiculo.getKmTotales(),0.0001);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void setKmTotalesConKmNegativos() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		vehiculo.setKmTotales(-110000);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void setKmTotalesConKmMenoresALosAnteriores() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",800,100000,7);
		vehiculo.setKmTotales(90000);
	}
	
	// Tests toString, equals y clone
	
}
