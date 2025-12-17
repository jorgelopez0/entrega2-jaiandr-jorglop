package uva.poo.test.practica2.vehiculos;

import static org.junit.Assert.*;



import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.ElectricMoto;
import uva.poo.practica2.vehiculos.GasolineVehicle;
import uva.poo.practica2.vehiculos.Vehiculo;
/**
 * Test Vehiculo
 * @author jaiandr, jorglop.
 *
 */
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
		new GasolineVehicle("id","marca","modelo","1234ABC",-100000,7);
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
	public void getKmRecorridosInicializadosTest() {
		assertEquals(0.0,vehiculoCombustion.getKmRecorridos(),0.0001);
	}
	

	
	//------------------------------Test setKmRecorridos-----------------------------------------------
	
	@Test
	public void testKmRecorridos() {
		vehiculoCombustion.setKmRecorridos(200.0);
		assertEquals(200.0,vehiculoCombustion.getKmRecorridos(),0.0001);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testKmRecorridosCero() {
		vehiculoCombustion.setKmRecorridos(0.0);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testKmRecorridosNegativo() {
		vehiculoCombustion.setKmRecorridos(-0.1);
	}
	
	@Test 
	public void testKmRecorridosCeroCerca() {
		vehiculoCombustion.setKmRecorridos(0.00001);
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

	
	//------------------------------Test clone-----------------------------------------------
	@Test
	public void testClone() {
		Vehiculo clon = vehiculoCombustion.clone(); 
		vehiculoCombustion = new GasolineVehicle("V001", "Toyota", "Corolla", "1234ABC", 0, 8.5);
        assertNotSame(clon, vehiculoCombustion);       
        assertEquals(clon, vehiculoCombustion);
        assertEquals(vehiculoCombustion.getId(), clon.getId());
        assertEquals(vehiculoCombustion.getKmTotales(), clon.getKmTotales(), 0.001);
        assertEquals(vehiculoCombustion.getKmAutonomia(), clon.getKmAutonomia(), 0.001);
        assertEquals(vehiculoCombustion.getMarca(), clon.getMarca());
        assertEquals(vehiculoCombustion.getModelo(), clon.getModelo());
        assertEquals(vehiculoCombustion.getMatricula(), clon.getMatricula());
        
	    
	}
	//------------------------------Test equals-----------------------------------------------
	@Test
	public void testEqualsCompleto() {
	    // V1 y V2: Misma matrícula pero distintos kilómetros
	    Vehiculo v1 = new GasolineVehicle("ID1", "Marca", "Modelo", "1234ABC", 1000.0, 7.0);
	    Vehiculo v2 = new GasolineVehicle("ID1", "Marca", "Modelo", "1234ABC", 2000.0, 7.0);
	    
	    // V3: Misma matrícula y mismos kilómetros que V1
	    Vehiculo v3 = new GasolineVehicle("ID1", "Marca", "Modelo", "1234ABC", 1000.0, 7.0);
	    assertTrue(v1.equals(v1));

	    assertFalse(v1.equals(null));

	    assertFalse(v1.equals("1234ABC"));

	    assertFalse(v1.equals(v2));

	    assertTrue(v1.equals(v3));
	}

	@Test
	public void testEqualsDiferenteMatricula() {
	    Vehiculo v1 = new GasolineVehicle("ID1", "Marca", "Modelo", "1234ABC", 1000.0, 7.0);
	    Vehiculo v2 = new GasolineVehicle("ID2", "Marca", "Modelo", "9999XYZ", 1000.0, 7.0);
	    
	    assertFalse(v1.equals(v2));
	}
	
	@Test
	public void testEqualsDiferenteAutonomia() {
	    Vehiculo v1 = new GasolineVehicle("ID1", "Marca", "Modelo", "9999XYZ", 1000.0, 6.0);
	    Vehiculo v2 = new GasolineVehicle("ID2", "Marca", "Modelo", "9999XYZ", 1000.0, 7.0);
	    
	    assertFalse(v1.equals(v2));
	}
	
	@Test
	public void testEqualsDiferenteKmTotales() {
	    Vehiculo v1 = new GasolineVehicle("ID1", "Marca", "Modelo", "9999XYZ", 1010.0, 7.0);
	    Vehiculo v2 = new GasolineVehicle("ID2", "Marca", "Modelo", "9999XYZ", 1000.0, 7.0);
	    
	    assertFalse(v1.equals(v2));
	}
	
	@Test
	public void testEqualsDiferenteKmRecorridos() {
	    Vehiculo v1 = new GasolineVehicle("ID1", "Marca", "Modelo", "9999XYZ", 1000.0, 7.0);
	    Vehiculo v2 = new GasolineVehicle("ID2", "Marca", "Modelo", "9999XYZ", 1000.0, 7.0);
	    v2.setKmRecorridos(1000.0);
	    
	    assertFalse(v1.equals(v2));
	}
	
	
}
