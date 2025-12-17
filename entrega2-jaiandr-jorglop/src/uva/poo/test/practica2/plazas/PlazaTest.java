package uva.poo.test.practica2.plazas;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.cargadores.CargadorSemiRapido;
import uva.poo.practica2.plazas.EstadoPlaza;
import uva.poo.practica2.plazas.Plaza;
import uva.poo.practica2.plazas.PlazaConCargador;
import uva.poo.practica2.plazas.PlazaSinCargador;
import uva.poo.practica2.vehiculos.ElectricCar;
import uva.poo.practica2.vehiculos.GasolineVehicle;
import uva.poo.practica2.vehiculos.Vehiculo;
/**
 * Test unitario de la clase PlazaTest.
 * @author jaiandr, jorglop.
 */
public class PlazaTest {
	private Plaza plaza;
	private Vehiculo vehiculo;
	@Before
    public void setUp() {
        vehiculo = new GasolineVehicle("V01", "Seat", "Ibiza","1234BBB", 50.0, 8.7);
        plaza = new PlazaSinCargador("P1",EstadoPlaza.DISPONIBLE);
    }
	// --- Tests para el constructor ---
	@Test
	public void testInicializacionValida() {
		Plaza plaza = new PlazaSinCargador("P1",EstadoPlaza.DISPONIBLE);
		assertNotNull(plaza);
		assertEquals("P1",plaza.getId());
		assertEquals(EstadoPlaza.DISPONIBLE,plaza.getEstado());
		
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionConEstadoOcupada() {
		Plaza plaza = new PlazaSinCargador("P1",EstadoPlaza.OCUPADA);
		assertNotNull(plaza);
		assertEquals("P1",plaza.getId());
		assertEquals(EstadoPlaza.OCUPADA,plaza.getEstado());
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionInvalidadIdNulo() {
		new PlazaSinCargador(null, EstadoPlaza.DISPONIBLE);
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionInvalidaIdVacio() {
		new PlazaSinCargador(" ",EstadoPlaza.DISPONIBLE);
	}
	
	// --- Tests para Getters y Setters de ID ---
	
	@Test
	public void testGetId() {
		Plaza plaza = new PlazaSinCargador("P2",EstadoPlaza.RESERVADA);
		assertEquals("P2", plaza.getId());
	}
	
	@Test
    public void testSetIdValido() {
        Plaza plaza = new PlazaSinCargador("D20", EstadoPlaza.INOPERATIVA);
        plaza.setId("D21");
        assertEquals("D21", plaza.getId());
    }
	
    
    @Test(expected = IllegalArgumentException.class)
    public void testSetIdInvalidoNulo() {
        Plaza plaza = new PlazaSinCargador("D20", EstadoPlaza.INOPERATIVA);
        plaza.setId(null);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testSetIdInvalidoVacio() {
        Plaza plaza = new PlazaSinCargador("D20", EstadoPlaza.INOPERATIVA);
        plaza.setId("");
    }
    //--- Plazas con Vehiculo ---
    @Test
	public void testInicializacionPlazaVehiculoConEstadoDisponible() {
		Plaza plaza = new PlazaSinCargador("P1",EstadoPlaza.OCUPADA, vehiculo);
		assertNotNull(plaza);
		assertEquals("P1",plaza.getId());
		assertEquals(EstadoPlaza.OCUPADA,plaza.getEstado());
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionPlazaVehiculoInvalidadIdNulo() {
		new PlazaSinCargador(null, EstadoPlaza.OCUPADA, vehiculo);
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionPlazaVehiculoInvalidaIdVacio() {
		new PlazaSinCargador(" ",EstadoPlaza.OCUPADA, vehiculo);
	}
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionPlazaVehiculoInvalidaPlazaDisponible() {
		new PlazaSinCargador("P1",EstadoPlaza.DISPONIBLE, null);
	}
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionPlazaVehiculoInvalidaPlazaReservada() {
		new PlazaSinCargador("P1",EstadoPlaza.RESERVADA, null);
	}
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionPlazaVehiculoInvalidaPlazaInoperativa() {
		new PlazaSinCargador("P1",EstadoPlaza.INOPERATIVA, null);
	}
	@Test(expected = IllegalArgumentException.class)
	public void testInicializacionPlazaVehiculoInvalidaVehiculoNull() {
		new PlazaSinCargador("P1",EstadoPlaza.OCUPADA, null);
	}
	
	// --- Tests para GetEstado ---

    @Test
    public void testGetEstado() {
        Plaza plaza = new PlazaSinCargador("E10", EstadoPlaza.INOPERATIVA);
        assertEquals(EstadoPlaza.INOPERATIVA, plaza.getEstado());
    }
	
    // --- Tests para setReservada() ---
    
    @Test
    public void testSetReservadaDesdeDisponible() {
    	Plaza plaza = new PlazaSinCargador("F05", EstadoPlaza.DISPONIBLE);
    	plaza.setReservada  ();
    	assertEquals(EstadoPlaza.RESERVADA, plaza.getEstado());
    }
    
    @Test
    public void testSetReservadaDesdeReservada() {
    	Plaza plaza = new PlazaSinCargador("P02", EstadoPlaza.RESERVADA);
    	plaza.setReservada();
    	assertEquals(EstadoPlaza.RESERVADA, plaza.getEstado());
    }
    
    @Test(expected = IllegalStateException.class)
    public void testSetReservadaInvalidaDesdeOcupada() {
        // No se puede reservar una plaza que ya esta ocupada
        Plaza plaza = new PlazaSinCargador("F07", EstadoPlaza.OCUPADA,vehiculo);
        plaza.setReservada();
    }
    
    @Test(expected = IllegalStateException.class)
    public void testSetReservadaInvalidaDesdeInoperativa() {
        // Una plaza inoperativa no se puede reservar
        Plaza plaza = new PlazaSinCargador("F08", EstadoPlaza.INOPERATIVA);
        plaza.setReservada();
    }
    
 // --- Tests para setOcupada() ---

    @Test
    public void testSetOcupadaDesdeDisponible() {
        Plaza plaza = new PlazaSinCargador("G01", EstadoPlaza.DISPONIBLE);
        plaza.setOcupada();
        assertEquals(EstadoPlaza.OCUPADA, plaza.getEstado());
    }
    
    @Test
    public void testSetOcupadaDesdeReservada() {
        // Es comun que una plaza reservada pase a ocupada
        Plaza plaza = new PlazaSinCargador("G02", EstadoPlaza.RESERVADA);
        plaza.setOcupada();
        assertEquals(EstadoPlaza.OCUPADA, plaza.getEstado());
    }

    @Test(expected = IllegalStateException.class)
    public void testSetOcupadaInvalidaDesdeOcupada() {
        // Ya esta ocupada
        Plaza plaza = new PlazaSinCargador("G03", EstadoPlaza.OCUPADA,vehiculo);
        plaza.setOcupada();
    }

    @Test(expected = IllegalStateException.class)
    public void testSetOcupadaInvalidaDesdeInoperativa() {
        // Una plaza inoperativa no se puede ocupar
        Plaza plaza = new PlazaSinCargador("G04", EstadoPlaza.INOPERATIVA);
        plaza.setOcupada();
    }
    
 // --- Tests para setDisponible() ---

    @Test
	public void testSetDisponibleDesdeOcupada() {
		Plaza plaza = new PlazaSinCargador("H01", EstadoPlaza.OCUPADA, vehiculo);
		plaza.setDisponible();
		assertEquals(EstadoPlaza.DISPONIBLE, plaza.getEstado());
	}
    
    @Test
    public void testSetDisponibleDesdeReservada() {
        // Se cancela una reserva
        Plaza plaza = new PlazaSinCargador("H02", EstadoPlaza.RESERVADA);
        plaza.setDisponible();
        assertEquals(EstadoPlaza.DISPONIBLE, plaza.getEstado());
    }

    @Test(expected = IllegalStateException.class)
    public void testSetDisponibleInvalidaDesdeDisponible() {
        // Ya esta disponible
        Plaza plaza = new PlazaSinCargador("H03", EstadoPlaza.DISPONIBLE);
        plaza.setDisponible();
    }

    
// --- Tests para setInoperativa() ---
    
    @Test
    public void testSetInoperativaDesdeDisponible() {
        // Una plaza puede pasar a inoperativa por mantenimiento
        Plaza plaza = new PlazaSinCargador("I01", EstadoPlaza.DISPONIBLE);
        plaza.setInoperativa();
        assertEquals(EstadoPlaza.INOPERATIVA, plaza.getEstado());
    }
    
    @Test
	public void testSetInoperativaDesdeOcupada() {
		Plaza plaza = new PlazaSinCargador("I02", EstadoPlaza.OCUPADA, vehiculo);
		plaza.setInoperativa();
		assertEquals(EstadoPlaza.INOPERATIVA, plaza.getEstado());
	}

    @Test
    public void testSetInoperativaDesdeReservada() {
        // Una plaza reservada pasa a estar fuera de servicio
        Plaza plaza = new PlazaSinCargador("I03", EstadoPlaza.RESERVADA);
        plaza.setInoperativa();
        assertEquals(EstadoPlaza.INOPERATIVA, plaza.getEstado());
    }
  // ---- Test para Vehiculos----
    @Test
	public void testGetVehiculo() {
		Plaza plaza = new PlazaSinCargador("V01", EstadoPlaza.OCUPADA, vehiculo);
		assertEquals(vehiculo, plaza.getVehiculoAparcado());
    }
    @Test
    public void testSetVehiculoAparcadoNulo() {
        Plaza plaza = new PlazaSinCargador("I03", EstadoPlaza.DISPONIBLE);
        assertNull(plaza.getVehiculoAparcado());
    }
    @Test
    public void testSetVehiculoAparcado() {
        plaza.setVehiculoAparcado(vehiculo);
        assertEquals(vehiculo, plaza.getVehiculoAparcado());
        
        plaza.setVehiculoAparcado(null);
        assertNull(plaza.getVehiculoAparcado());
    }
   // --- Test para equals ---
    @Test
    public void testEqualsIgualId() {
        assertTrue(plaza.equals(plaza));
    }
    @Test
    public void testEqualsMismoObjeto() {
        Plaza plaza = new PlazaSinCargador("P1", EstadoPlaza.DISPONIBLE);
        assertTrue(plaza.equals(plaza));
    }
    @Test
    public void testEqualsObjetosDistintosMismoId() {
        Plaza p1 = new PlazaSinCargador("P3", EstadoPlaza.OCUPADA,vehiculo);
        Plaza p2 = new PlazaSinCargador("P3", EstadoPlaza.OCUPADA, vehiculo);
        
        assertTrue(p1.equals(p2));
    }
    @Test
    public void testEqualsObjetosDistintasClases() {
        Plaza p1 = new PlazaSinCargador("P3", EstadoPlaza.OCUPADA,vehiculo);
		Cargador cargador = new CargadorSemiRapido("C1", 7.4, 0.20);
		Vehiculo vehiculoElectrico = new ElectricCar("V02", "Ford", "Focus","5678BBB",10000, 50.0, 40,0.7);
        Plaza p2 = new PlazaConCargador("P3", EstadoPlaza.OCUPADA, cargador, vehiculoElectrico);
        
        assertFalse(p1.equals(p2));
    }
	@Test
    public void testEqualsNulo() {
        assertFalse(plaza.equals(null));
    }
	@Test
    public void testEqualsConNulo() {
        Plaza plaza = new PlazaSinCargador("P1", EstadoPlaza.DISPONIBLE);
        Plaza plaza1 = null;
        assertFalse(plaza.equals(plaza1));
    }
	@Test
    public void testEqualsDiferenteIdMismoEstado() {
        Plaza p1 = new PlazaSinCargador("P1", EstadoPlaza.DISPONIBLE);
        Plaza p2 = new PlazaSinCargador("P2", EstadoPlaza.DISPONIBLE);
        
        assertFalse("Plazas con distinto ID no deben ser iguales", p1.equals(p2));
    }
	@Test
    public void testEqualsOtraClase() {
        assertFalse(plaza.equals("Un String"));
    }

	@Test
    public void testToStringVacio() {
		plaza = new PlazaSinCargador("P1",EstadoPlaza.DISPONIBLE);
        String esperado = "PlazaSinCargador [Plaza [ID=P1, Estado=DISPONIBLE, Vehiculo=Vacio]]";
        assertEquals(esperado, plaza.toString());
    }
	
	@Test
    public void testToString() {
		plaza = new PlazaSinCargador("P1",EstadoPlaza.OCUPADA, vehiculo);
        String esperado = "PlazaSinCargador [Plaza [ID=P1, Estado=OCUPADA"+
		", Vehiculo=Vehiculo ID= V01, Marca= Seat, Modelo= Ibiza, Matricula= 1234BBB"+
        ", Autonomia= 517.2413793103449 km, KmTotales= 50.0 km "+
		"Litros de combustible actual= 45.0 L Consumo medio cada 100 km= 8.7 L]]";
        assertEquals(esperado, plaza.toString());
    }
	
	@Test
    public void testClone() {
        Plaza clon = plaza.clone();  
        assertNotSame(clon, plaza);        
        assertEquals(clon, plaza);       
    }
    
}
