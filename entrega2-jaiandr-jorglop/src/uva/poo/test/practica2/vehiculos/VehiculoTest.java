package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;

import java.util.ArrayList;

import  org.junit.Test;

import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.GasolineVehicle;
import uva.poo.practica2.vehiculos.Vehiculo;

public class VehiculoTest {
	
	//------------------------------Test constructor-----------------------------------------------

	@Test
	public void vehiculoValido() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000.0,7.0);
		assertNotNull(vehiculo);
		assertEquals("ID",vehiculo.getId());
		assertEquals("marca",vehiculo.getMarca());
		assertEquals("matricula",vehiculo.getMatricula());
		assertEquals(vehiculo.calcularAutonomia(),vehiculo.getKmAutonomia(),0.001);
		assertEquals(100000,vehiculo.getKmTotales(),0.001);
	}
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorIdNulo() {
		new GasolineVehicle(null,"marca","modelo","matricula",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorIdVacio() {
		new GasolineVehicle("","marca","modelo","matricula",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMarcaNulo() {
		new GasolineVehicle("id",null,"modelo","matricula",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMarcaVacio() {
		new GasolineVehicle("id","","modelo","matricula",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorModeloNulo() {
		new GasolineVehicle("id","marca",null,"matricula",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorModeloVacio() {
		new GasolineVehicle("id","marca","","matricula",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMatriculaNulo() {
		new GasolineVehicle("id","marca","modelo",null,100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMatriculaVacio() {
		new GasolineVehicle("id","marca","modelo","",100000,7);
    }
	
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorKmTotalesNegativo() {
		new GasolineVehicle("id","marca","modelo","matricula",-100000,7);
    }
	
	//------------------------------Test getters-----------------------------------------------
	
	@Test
	public void getIdTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		assertEquals("ID",vehiculo.getId());
	}
	
	@Test
	public void getMarcaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		assertEquals("marca",vehiculo.getMarca());
	}
	
	@Test
	public void getModeloTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		assertEquals("modelo",vehiculo.getModelo());
	}
	
	@Test
	public void getMatriculaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		assertEquals("matricula",vehiculo.getMatricula());
	}
	
	@Test
	public void getKmAutonomiaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		assertEquals(vehiculo.calcularAutonomia(),vehiculo.getKmAutonomia(),0.0001);
	}
	
	@Test
	public void getKmTotalesTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		assertEquals(100000,vehiculo.getKmTotales(),0.0001);
	}
	
	@Test
	public void getKmPorAlquilerTest() {
        Vehiculo vehiculo = new GasolineVehicle("ID", "marca", "modelo", "matricula", 100000, 7);
        
        // Inicialmente, la lista debe estar vacía
        assertTrue(vehiculo.getKmPorAlquiler().isEmpty());

        // Simular un nuevo alquiler
        vehiculo.nuevoAlquiler(50.0);
        
        // Verificar que la lista devuelta por el getter contiene el valor
        ArrayList<Double> alquileres = vehiculo.getKmPorAlquiler();
        assertEquals(1, alquileres.size());
        assertEquals(50.0, alquileres.get(0), 0.001);
        
        // Verificar que la lista es una copia (defensa contra modificación externa)
        alquileres.add(100.0);
        assertEquals(1, vehiculo.getKmPorAlquiler().size()); // El original no debe cambiar
	}
	
	//------------------------------Test nuevo alquiler-----------------------------------------------
	
	@Test
	public void nuevoAlquilerTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID", "marca", "modelo", "matricula", 100000, 7);
		
		// 1. Añadir el primer alquiler
		vehiculo.nuevoAlquiler(10.5);
		
		// Verificar Km Totales: 100000 + 10.5 = 100010.5
		assertEquals(100010.5, vehiculo.getKmTotales(), 0.001);
		
		// Verificar Km por Alquiler
		assertEquals(1, vehiculo.getKmPorAlquiler().size());
		assertEquals(10.5, vehiculo.getKmPorAlquiler().get(0), 0.001);

		// Añadir un segundo alquiler
		vehiculo.nuevoAlquiler(50.0);
		
		// Verificar Km Totales: 100010.5 + 50.0 = 100060.5
		assertEquals(100060.5, vehiculo.getKmTotales(), 0.001);
		
		// Verificar Km por Alquiler (tamaño)
		assertEquals(2, vehiculo.getKmPorAlquiler().size());
		assertEquals(50.0, vehiculo.getKmPorAlquiler().get(1), 0.001);
	}
	
	//------------------------------Test setKmTotales-----------------------------------------------
	
	@Test
	public void setKmTotalesTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		vehiculo.setKmTotales(110000);
		assertEquals(110000,vehiculo.getKmTotales(),0.0001);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void setKmTotalesConKmNegativos() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		vehiculo.setKmTotales(-110000);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void setKmTotalesConKmMenoresALosAnteriores() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","matricula",100000,7);
		vehiculo.setKmTotales(90000);
	}
	
	//------------------------------Test toString-----------------------------------------------
	@Test
    public void testToStringGasolineVehicle() {
        Vehiculo vehiculo = new GasolineVehicle("ID_G","Ford","Focus","MTR-001",10000,5.0);
        
        String expected =  "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= MTR-001, Autonomia= 900.0 km, KmTotales= 10000.0 km Litros de combustible actual= 45.0 L Consumo medio cada 100 km= 5.0 L";
        
        assertEquals(vehiculo.toString(),expected);
    }
	
	@Test
    public void testToStringElectricVehicle() {
        Vehiculo vehiculo = new GasolineVehicle("ID_G","Ford","Focus","MTR-001",10000,5.0);

        String expected =  "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= MTR-001, Autonomia= 900.0 km, KmTotales= 10000.0 km Litros de combustible actual= 45.0 L Consumo medio cada 100 km= 5.0 L";
        
        assertEquals(vehiculo.toString(),expected);
    }
	
	//------------------------------Test equals-----------------------------------------------
	@Test
    public void testEqualsYHashCode() {
        
	}
	
	//------------------------------Test clone-----------------------------------------------
	
}
