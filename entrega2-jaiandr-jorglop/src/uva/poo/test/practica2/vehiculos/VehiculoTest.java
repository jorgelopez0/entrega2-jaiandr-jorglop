package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;


import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.ElectricMoto;
import uva.poo.practica2.vehiculos.GasolineVehicle;
import uva.poo.practica2.vehiculos.Vehiculo;

public class VehiculoTest {
	
	private GasolineVehicle vehiculoCombustion;
	private ElectricCar cocheElectrico;
	private ElectricMoto motoElectrica;
	
	//------------------------------Test constructor-----------------------------------------------
	@Before
    public void setUp() {
        vehiculoCombustion = new GasolineVehicle("V001", "Toyota", "Corolla", "1234ABC", 0, 8.5);
        
        cocheElectrico = new ElectricCar("V002", "Tesla", "Model 3", "5678DEF",70, 0, 50.0, 15.0);
        
        motoElectrica = new ElectricMoto("V003", "Zero", "SR/F", "9012GHI",50, 0, 8.0, 10.0);
    }
	
	@Test
    public void testConstructorGasolineVehicleValido() {
        assertNotNull(vehiculoCombustion);
        assertEquals("V001", vehiculoCombustion.getId());
        assertEquals("Toyota", vehiculoCombustion.getMarca());
        assertEquals("Corolla", vehiculoCombustion.getModelo());
        assertEquals("1234ABC", vehiculoCombustion.getMatricula());
        assertEquals(0, vehiculoCombustion.getKmTotales(), 0.01);
    }
	@Test
    public void testConstructorElectricCarValido() {
        assertNotNull(cocheElectrico);
        assertEquals("V002", cocheElectrico.getId());
        assertEquals("Tesla", cocheElectrico.getMarca());
        assertEquals("Model 3", cocheElectrico.getModelo());
        assertEquals("5678DEF", cocheElectrico.getMatricula());
        assertTrue(cocheElectrico.esCocheElectrico());
        assertFalse(cocheElectrico.esMotoElectrica());
    }
    
    @Test
    public void testConstructorElectricMotoValido() {
        assertNotNull(motoElectrica);
        assertEquals("V003", motoElectrica.getId());
        assertEquals("Zero", motoElectrica.getMarca());
        assertTrue(motoElectrica.esMotoElectrica());
        assertFalse(motoElectrica.esCocheElectrico());
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorIdNulo() {
		new GasolineVehicle(null,"marca","modelo","1234ABC",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorIdVacio() {
		new GasolineVehicle("","marca","modelo","1234ABC",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMarcaNulo() {
		new GasolineVehicle("id",null,"modelo","1234ABC",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorMarcaVacio() {
		new GasolineVehicle("id","","modelo","1234ABC",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorModeloNulo() {
		new GasolineVehicle("id","marca",null,"1234ABC",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorModeloVacio() {
		new GasolineVehicle("id","marca","","1234ABC",100000,7);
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
    public void testConstructorFalloPorMatriculaImposible() {
		new GasolineVehicle("id","marca","modelo","12345ABCDE",100000,7);
    }
	
	@Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorKmTotalesNegativo() {
		new GasolineVehicle("id","marca","modelo","matricula",-100000,7);
    }
	
	//------------------------------Test getters-----------------------------------------------
	
	@Test
	public void getIdTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		assertEquals("ID",vehiculo.getId());
	}
	
	@Test
	public void getMarcaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		assertEquals("marca",vehiculo.getMarca());
	}
	
	@Test
	public void getModeloTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		assertEquals("modelo",vehiculo.getModelo());
	}
	
	@Test
	public void getMatriculaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		assertEquals("1234ABC",vehiculo.getMatricula());
	}
	
	@Test
	public void getKmAutonomiaTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		assertEquals(vehiculo.calcularAutonomia(),vehiculo.getKmAutonomia(),0.0001);
	}
	
	@Test
	public void getKmTotalesTest() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		assertEquals(100000,vehiculo.getKmTotales(),0.0001);
	}
	
	@Test
	public void getKmPorAlquilerTest() {
        Vehiculo vehiculo = new GasolineVehicle("ID", "marca", "modelo", "1234ABC", 100000, 7);
        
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
		Vehiculo vehiculo = new GasolineVehicle("ID", "marca", "modelo", "1234ABC", 100000, 7);
		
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
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		vehiculo.setKmTotales(110000);
		assertEquals(110000,vehiculo.getKmTotales(),0.0001);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void setKmTotalesConKmNegativos() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		vehiculo.setKmTotales(-110000);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void setKmTotalesConKmMenoresALosAnteriores() {
		Vehiculo vehiculo = new GasolineVehicle("ID","marca","modelo","1234ABC",100000,7);
		vehiculo.setKmTotales(90000);
	}
	
	//------------------------------Test toString-----------------------------------------------
	@Test
    public void testToStringGasolineVehicle() {
        Vehiculo vehiculo = new GasolineVehicle("ID_G","Ford","Focus","1234ABC",10000,5.0);
        
        String expected =  "Vehiculo ID= ID_G, Marca= Ford, Modelo= Focus, Matricula= 1234ABC, Autonomia= 900.0 km, KmTotales= 10000.0 km Litros de combustible actual= 45.0 L Consumo medio cada 100 km= 5.0 L";
        
        assertEquals(vehiculo.toString(),expected);
    }
	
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
	
	//------------------------------Test equals-----------------------------------------------
	@Test
	public void testEquals() {
	    
	    // Configuración de vehículos (la autonomía/consumo no afecta a equals, solo la matrícula)
	    
	    // V1 y V2 tienen la misma matrícula: 1234BBC
	    Vehiculo v1 = new GasolineVehicle("ID1", "marcaA", "modeloX", "1234BBC", 10000, 6.0);
	    Vehiculo v2 = new ElectricCar("ID2", "marcaB", "modeloY", "1234BBC", 5000, 80.0, 50.0, 0.2); 
	    
	    // V3 tiene una matrícula diferente: 1234CBC
	    Vehiculo v3 = new GasolineVehicle("ID3", "marcaC", "modeloZ", "1234CBC", 20000, 8.0);
	    
	    // --- 1. Test de Identidad (if (this == obj)) --- "Comparación consigo mismo (misma referencia)"
	    assertTrue(v1.equals(v1));
	    
	    // --- 2. Test de Igualdad Lógica (Misma Matrícula) ---
	
	    // a) Misma matrícula, distinto tipo (Gasolina vs Eléctrico) "Vehículos con la misma matrícula deberían ser iguales (Gasolina vs Eléctrico)"
	    assertTrue(v1.equals(v2));
	    
	    // b) Misma matrícula, orden inverso "La igualdad debe ser simétrica"
	    assertTrue(v2.equals(v1));
	    
	    // --- Test de Desigualdad ---
	
	    // a) Diferente Matrícula
	    assertFalse("Vehículos con diferente matrícula no deberían ser iguales", v1.equals(v3));
	    
	    // b) Comparación con nulo (if (obj == null))
	    assertFalse(v1.equals(null));
	    
	    // c) Comparación con diferente clase (if (!(obj instanceof Vehiculo)))
	    assertFalse("Comparación con otro objeto de otra clase (ej. String)", v1.equals("1234BBC"));
	    
	    // --- 4. Test de HashCode (Contrato de equals/hashCode) ---
	    
	    // Los objetos iguales deben tener el mismo HashCode
	    assertEquals("Objetos iguales deben tener el mismo hashCode", v1.hashCode(), v2.hashCode());
	    
	    // Los objetos desiguales deben, idealmente, tener diferentes hashCodes
	    assertNotEquals("Objetos diferentes deberían tener diferentes hashCodes", v1.hashCode(), v3.hashCode());
	}

	
	//------------------------------Test clone-----------------------------------------------
	@Test
	public void testClone() {
	    
	    // ARRANGE: Crear un vehículo original con un estado modificable
	    // Asumimos que el constructor de GasolineVehicle es: 
	    // (id, marca, modelo, matricula, kmTotales, consumoMedio100Km)
	    Vehiculo original = new GasolineVehicle("ID_ORIGINAL", "MarcaX", "ModeloY", "CLO-N01", 1000.0, 7.0);
	    
	    // Añadimos un alquiler para modificar el ArrayList<Double> kmPorAlquiler
	    original.nuevoAlquiler(25.0); // kmTotales = 1025.0; kmPorAlquiler.size() = 1
	    
	    // ACT: Clonar el objeto
	    Vehiculo clonado = original.clone();
	    
	    assertNotNull("El objeto clonado no debe ser nulo.", clonado);
	    
	    // --- 1. Verificación de Copia Superficial (Identidad) ---
	    
	    // El clonado debe ser una instancia nueva, no la misma referencia
	    assertNotSame("El clonado debe ser una instancia diferente al original.", original, clonado);

	    // El clon y el original deben ser lógicamente iguales (misma matrícula)
	    assertEquals("El clon y el original deben ser iguales (misma matrícula).", original, clonado); 
	    
	    // --- 2. Verificación de Copia Profunda (Deep Copy del ArrayList) ---
	    
	    // Modificamos el clon añadiendo un nuevo alquiler (esto modifica el ArrayList del clon)
	    clonado.nuevoAlquiler(50.0); // kmTotales del clon: 1025.0 + 50.0 = 1075.0
	    
	    // a) Comprobamos el ORIGINAL: El ArrayList NO debe haber cambiado.
	    assertEquals("El tamaño de la lista de alquileres del ORIGINAL no debe cambiar (Deep Copy).", 
	                 1, original.getKmPorAlquiler().size()); 
	    assertEquals("Los km totales del ORIGINAL deben permanecer inalterados.", 
	                 1025.0, original.getKmTotales(), 0.001); 

	    // b) Comprobamos el CLONADO: Debe tener el cambio.
	    assertEquals("El clonado debe tener el nuevo alquiler.", 
	                 2, clonado.getKmPorAlquiler().size()); 
	    assertEquals("Los km totales del CLONADO deben reflejar el nuevo alquiler.", 
	                 1075.0, clonado.getKmTotales(), 0.001); 
	}

}
