package uva.poo.test.practica2;

import static org.junit.Assert.*;

import java.util.ArrayList;

import  org.junit.Test;

import uva.poo.practica2.*;

public class VehiculoTest {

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
	
	// Tests de getters y setters
	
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
	
	@Test
    public void testToString() {
        Vehiculo vehiculo = new GasolineVehicle("ID_G","Ford","Focus","MTR-001",10000,7.0);
        double autonomia = vehiculo.calcularAutonomia(); // 642.857...
        
        String expected = "Vehiculo [ID=ID_G, Marca=Ford, Modelo=Focus, Matricula=MTR-001, Autonomia=" + autonomia + " km, KmTotales=10000.0 km]";
        
        assertTrue(vehiculo.toString().contains("ID=ID_G"));
        assertTrue(vehiculo.toString().contains("Matricula=MTR-001"));
        assertTrue(vehiculo.toString().contains("KmTotales=10000.0"));
        assertEquals(vehiculo.toString(),expected);
    }
	
	@Test
    public void testEqualsYHashCode() {
        // La autonomía y el consumo no importan para la igualdad, solo la matrícula.
        Vehiculo v1 = new GasolineVehicle("ID1", "marcaA", "modeloX", "ABC-1234", 10000, 6.0);
        Vehiculo v2 = new ElectricCar("ID2", "marcaB", "modeloY", "ABC-1234", 5000, 80, 50, 0.2); 
        Vehiculo v3 = new GasolineVehicle("ID3", "marcaC", "modeloZ", "DEF-5678", 20000, 8.0);
        
        // --- Test de Equals ---

        // 1. Igualdad (Misma Matrícula, Distinto Tipo, Distintos Km)
        assertTrue("Vehículos con la misma matrícula deberían ser iguales (Gasolina vs Eléctrico)", v1.equals(v2));
        
        // 2. No igualdad (Diferente Matrícula)
        assertFalse("Vehículos con diferente matrícula no deberían ser iguales", v1.equals(v3));
        
        // 3. Casos especiales (Null y Objeto no relacionado)
        assertFalse("Comparación con nulo", v1.equals(null));
        assertFalse("Comparación con otro objeto de otra clase", v1.equals("ABC-1234"));
        
        // --- Test de HashCode ---
        
        // 4. Los objetos iguales deben tener el mismo HashCode (Regla de equals/hashCode)
        assertEquals("Objetos iguales deben tener el mismo hashCode", v1.hashCode(), v2.hashCode());
        
        // 5. HashCodes diferentes (aunque no obligatorio, es ideal)
        assertNotEquals("Objetos diferentes deberían tener diferentes hashCodes", v1.hashCode(), v3.hashCode());
        
        assertTrue("Comparación con la misma referencia de objeto", v1.equals(v1));
    }
	
	@Test
    public void testClone() {
        Vehiculo original = new GasolineVehicle("ID_ORIGINAL", "marca", "modelo", "CLO-N01", 1000, 7);
        original.nuevoAlquiler(15.0); // Modificamos el estado mutable

        // La clase abstracta Vehiculo necesita implementar Cloneable para que esto funcione
        Vehiculo clonado = null;
        // Asumiendo que GasolineVehicle implementa correctamente clone()
		clonado = (Vehiculo) original.clone();
        
        assertNotNull(clonado);
        
        // 1. Identidad: El clonado es un nuevo objeto
        assertNotSame(original, clonado);

        // 2. Igualdad: Tienen la misma matrícula, por lo que deben ser iguales
        assertEquals(original, clonado); 
        
        // 3. Copia Profunda: Los atributos mutables no deben compartir referencia
        
        // Modificamos el clon
        clonado.nuevoAlquiler(100.0); 
        
        // Comprobamos que el original NO ha cambiado
        assertEquals(1015.0, original.getKmTotales(), 0.001); // Original debe ser 1000 + 15
        assertEquals(1, original.getKmPorAlquiler().size()); // Original solo tiene un alquiler
        
        // El clon debe tener 115.0 km más que el original
        assertEquals(1115.0, clonado.getKmTotales(), 0.001); // Clon debe ser 1000 + 15 + 100
        assertEquals(2, clonado.getKmPorAlquiler().size()); // Clon debe tener dos alquileres
    }
	
}
