package uva.poo.test.practica2;

import static org.junit.Assert.*;


import  org.junit.Test;

import fabricante.externo.tarjetas.TarjetaMonedero;

import java.util.ArrayList;

import org.junit.Before;

import uva.poo.practica2.*;
import uva.poo.practica2.plazas.EstadoPlaza;
import uva.poo.practica2.plazas.Plaza;
import uva.poo.practica2.plazas.PlazaSinCargador;
import uva.poo.practica2.vehiculos.*;
import uva.poo.practica2.cargadores.*;

/**
 * Test unitario de la clase EcoRiderParkingTest.
 * @author jaiandr, jorglop.
 */
public class EcoRiderParkingTest {

    private EcoRiderParking aparcamiento;
    private Coordenadas coords1;
    private Coordenadas coords2;

    private static final double PARQUESOL_LAT = 41.636080;
    private static final double PARQUESOL_LON = -4.770950;
    private static final double CMD_LAT = 41.666989;
    private static final double CMD_LON = -4.697491;
    private static final double DISTANCIA_ESPERADA_MTS = 8000;
    private TarjetaMonedero tarjetaConSaldo;
    private TarjetaMonedero tarjetaSinSaldo;
    private Vehiculo vehiculo;
    private Vehiculo vehiculo2;
    private Vehiculo vehiculoElectrico;
    private Vehiculo vehiculoElectrico2;
    private double fianza;
    private double tasaAlquiler;

    @Before
    public void setUp() {
        coords1 = new Coordenadas(PARQUESOL_LAT, PARQUESOL_LON);
        coords2 = new Coordenadas(CMD_LAT, CMD_LON);
        
        String idAparcamiento ="A001";
        String nombreAparcamiento = "Nombre";
        String direccionAparcamiento = "Direccion";
        int bloqueExpansion = 3;
        int plazasInicialesSC = 7;
        int plazasInicialesCC = 5;
        fianza = 50.0;
        tasaAlquiler = 100.0;
        String credencialdecarga = "A156Bv09_1zXo894";
        tarjetaConSaldo = new TarjetaMonedero(credencialdecarga);
        tarjetaConSaldo.recargaSaldo(credencialdecarga, 100.0);
        tarjetaSinSaldo = new TarjetaMonedero(credencialdecarga);
        tarjetaSinSaldo.recargaSaldo(credencialdecarga, 10.0);
        aparcamiento = new EcoRiderParking(idAparcamiento, nombreAparcamiento, direccionAparcamiento, coords1, bloqueExpansion, plazasInicialesSC, plazasInicialesCC, fianza, tasaAlquiler);
        
        Plaza p1 = aparcamiento.getPlazas().get(0); 
        Plaza p2 = aparcamiento.getPlazas().get(1); 
        Plaza p3 = aparcamiento.getPlazas().get(2); 
        Plaza p4 = aparcamiento.getPlazas().get(3); 
        Plaza p5 = aparcamiento.getPlazas().get(4);
        Plaza p9 = aparcamiento.getPlazas().get(8);
        
        Cargador cargador = new CargadorSemiRapido("id",22,30);
        
        vehiculo = new GasolineVehicle("id","marca","modelo","matricula",10000,1.7);
        vehiculoElectrico = new ElectricCar("id","marca","modelo","matricula",10000,34.0,40.0,3.2);
        vehiculo2 = new GasolineVehicle("id","marca","modelo","matricula",10000,1.7);
        vehiculoElectrico2 = new ElectricMoto("id","marca","modelo","matricula",10000,34.0,6.0,3.2);
        
        p1.setVehiculoAparcado(vehiculo);
        p1.setOcupada(); 
        p2.setInoperativa();
        p3.setVehiculoAparcado(vehiculo2);
        p3.setReservada();
        p4.setOcupada();
        p5.setReservada();
        p9.setCargador(cargador);
    }
    
    //-----------------Test del constructor---------------------------------------------
    @Test
    public void testParkingValido() {
    	EcoRiderParking parking = new EcoRiderParking("ID","Nombre","Direccion",coords1,5, 10, 10, fianza, tasaAlquiler);
    	assertNotNull(parking);
    	assertEquals("ID", parking.getId());
    	assertEquals("Nombre", parking.getNombre());
    	assertEquals("Direccion", parking.getDireccion());
    	assertEquals(coords1, parking.getCoordenadas());
    	assertEquals(5, parking.getBloqueExpansion());
    	assertEquals(20, parking.getTotalPlazas());
    	assertEquals(fianza, parking.getFianza(),0.0001);
    	assertEquals(tasaAlquiler, parking.getTasaAlquiler(),0.0001);
    	
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorIdNulo() {
        new EcoRiderParking(null, "Nombre", "Direccion Valida", coords1, 5, 10, 10, fianza, tasaAlquiler);

    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorIdVacio() {
        new EcoRiderParking(" ", "Nombre", "Direccion Valida", coords1, 5, 10, 10, fianza, tasaAlquiler);
        
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorNombreNulo() {
        new EcoRiderParking("A001", null, "Direccion", coords1, 5, 10, 10, fianza, tasaAlquiler);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorNombreVacio() {
        new EcoRiderParking("ID", "", "Direccion Valida", coords1, 5, 10, 10, fianza, tasaAlquiler);
        
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorDireccionNula() {
        new EcoRiderParking("A001", "Nombre", null, coords1, 5, 10, 10, fianza, tasaAlquiler);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorDireccionVacio() {
        new EcoRiderParking("ID", "Nombre", "", coords1, 5, 10, 10, fianza, tasaAlquiler);
        
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorCoordenadasNulas() {
        new EcoRiderParking("A001", "Nombre", "Direccion", null, 5, 10, 10, fianza, tasaAlquiler);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorBloqueExpansionNegativo() {
    	new EcoRiderParking("A001", "Nombre", "Direccion", coords1, -3, 10, 10, fianza, tasaAlquiler);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorPlazasInicialesSinCargadorNegativas() {
    	new EcoRiderParking("A001", "Nombre", "Direccion", coords1, 3, -5, 10, fianza, tasaAlquiler);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorFalloPorPlazasInicialesConCargadorNegativas() {
    	new EcoRiderParking("A001", "Nombre", "Direccion", coords1, 3, 5, -10, fianza, tasaAlquiler);
    }
    
    //---------------------Test getters-------------------------------------------------------
    @Test
    public void testgetId() {
    	assertEquals("A001", aparcamiento.getId());
    }
    
    @Test
    public void testgetNombre() {
        assertEquals("Nombre", aparcamiento.getNombre());
    }
    
    @Test
    public void testgetDireccion() {
        assertEquals("Direccion", aparcamiento.getDireccion());
    }
    
    @Test
    public void testgetCoordenadas() {
        assertEquals(coords1, aparcamiento.getCoordenadas());
    }
    
    @Test
    public void testgetBloqueExpansion() {
        assertEquals(3, aparcamiento.getBloqueExpansion());
    }
    
    @Test
    public void testgetTotalPlazas() {
    	assertEquals(12, aparcamiento.getTotalPlazas());
    }
    
    @Test
    public void testgetPlazas() {
        ArrayList<Plaza> plazasDevueltas = aparcamiento.getPlazas();
        assertEquals(12, plazasDevueltas.size()); 
    }
   
    @Test
    public void testgetOcupados() {
    	assertEquals(2, aparcamiento.getOcupados());
    }
     
    @Test
    public void testgetDisponibles() {
    	assertEquals(7, aparcamiento.getDisponibles());
    }
    
    @Test
    public void testgetInoperativas() {
    	assertEquals(1, aparcamiento.getInoperativas());	
    }
    
    @Test
    public void testgetReservadas() {
    	assertEquals(2, aparcamiento.getReservadas());
    }
    
    @Test
    public void testgetFianza() {
    	assertEquals(50, aparcamiento.getFianza(),0.0001);
    }

    //------------------------Test setNombre---------------------------------------
    @Test
    public void testsetNombre() {
    	aparcamiento.setNombre("Renombrado");
        assertEquals("Renombrado", aparcamiento.getNombre());

    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testsetNombreNulo() {
    	aparcamiento.setNombre(null);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testsetNombreVacio() {
    	aparcamiento.setNombre("");
    }

    //------------------------Test setDireccion-------------------------------------
    @Test
    public void testsetDireccion() {
    	aparcamiento.setDireccion("Direccion");
        assertEquals("Direccion", aparcamiento.getDireccion());

    }
    @Test(expected = IllegalArgumentException.class)
    public void testsetDireccionNulo() {
    	aparcamiento.setDireccion(null);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testsetDireccionVacia() {
    	aparcamiento.setDireccion("");
    }
    
    //------------------------Test setBloqueExpansion-------------------------------------
    @Test
    public void testsetBloqueExpansionpositivo() {
    	aparcamiento.setBloqueExpansion(10);
        assertEquals(10,aparcamiento.getBloqueExpansion()); 
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testsetBloqueExpansionnegativo() {
    	aparcamiento.setBloqueExpansion(-10);
    }
    
    //-------------------Test setPlazas----------------------------------------
    
    @Test
    public void testsetPlazas() {
    	ArrayList<Plaza> nuevasPlazas = new ArrayList<>();
        int tamanoEsperado = 10;
        for (int i = 0; i < tamanoEsperado; i++) {
            nuevasPlazas.add(new PlazaSinCargador("P" + i, EstadoPlaza.DISPONIBLE));
        }
       aparcamiento.setPlazas(nuevasPlazas);
        assertEquals(tamanoEsperado,aparcamiento.getTotalPlazas());
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetPlazasIdNulo() {
    	aparcamiento.setPlazas(null);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testsetPlazasIdVacio() {
    	aparcamiento.setPlazas(new ArrayList<Plaza>());
    }
    
    //-------------------Test setFianza----------------------------------------
    
    @Test
    public void testsetFianza() {
    	aparcamiento.setFianzaAparcamiento(10.0);
        assertEquals(10,aparcamiento.getFianza(),0.0001); 
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testsetFianzaNegativa() {
    	aparcamiento.setFianzaAparcamiento(-10);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testsetFianzaCero() {
    	aparcamiento.setFianzaAparcamiento(0);
    }
    
    //-------------------Test getEstadoPlaza----------------------------------- 
   
    @Test
    public void testgetEstadoPlaza() {
        assertEquals(EstadoPlaza.OCUPADA,aparcamiento.getEstadoPlaza("P_SC1"));
        assertEquals(EstadoPlaza.INOPERATIVA,aparcamiento.getEstadoPlaza("P_SC2"));
        assertEquals(EstadoPlaza.RESERVADA,aparcamiento.getEstadoPlaza("P_SC3"));
        assertEquals(EstadoPlaza.DISPONIBLE,aparcamiento.getEstadoPlaza("P_SC6"));
    }
    
    @Test (expected = IllegalArgumentException.class) 
    public void testgetEstadoPlazaNulo() {
    	aparcamiento.getEstadoPlaza(null);
    }
    
    @Test (expected = IllegalArgumentException.class) 
    public void testgetEstadoPlazaVacio() {
    	aparcamiento.getEstadoPlaza("");
    }
    
    @Test (expected = IllegalArgumentException.class) 
    public void testgetEstadoPlazaIdInexistente() {
    	aparcamiento.getEstadoPlaza("P_SC100");
    }
    
    //------------------------Test setTasaAlquiler-------------------------------------
    @Test
    public void testsetTasaAlquiler() {
    	aparcamiento.setTasaAlquiler(10);
        assertEquals(10,aparcamiento.getTasaAlquiler(),0.0001); 
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testsetTasaAlquilerNegativo() {
    	aparcamiento.setTasaAlquiler(-10);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testsetTasaAlquilerCero() {
    	aparcamiento.setTasaAlquiler(0);
    }
    
    //---------------------Tests de Alquilar Vehiculo----------------------------------
    
    @Test 
    public void testAlquilarVehiculoEnUnaPlazaOcupada() {
    	aparcamiento.alquilarVehiculo("P_SC1",tarjetaConSaldo,3);
    	assertEquals(EstadoPlaza.DISPONIBLE,aparcamiento.getEstadoPlaza("P_SC1")); 

    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoConOcupantesNegativos() {
    	aparcamiento.alquilarVehiculo("P_SC1",tarjetaConSaldo,-3);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoConOcupantesCero() {
    	aparcamiento.alquilarVehiculo("P_SC1",tarjetaConSaldo,0);
    }
    
    @Test 
    public void testAlquilarVehiculoEnUnaPlazaReservada() {
    	aparcamiento.alquilarVehiculo("P_SC3",tarjetaConSaldo,3);
        assertEquals(EstadoPlaza.DISPONIBLE,aparcamiento.getEstadoPlaza("P_SC3"));
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoEnPlazaInoperativa() {
    	aparcamiento.alquilarVehiculo("P_SC2",tarjetaConSaldo,3);
        assertEquals(EstadoPlaza.INOPERATIVA,aparcamiento.getEstadoPlaza("P_SC2"));
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoInexistente() {
    	aparcamiento.alquilarVehiculo("P-1",tarjetaConSaldo,3);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoTarjetaNula(){
    	aparcamiento.alquilarVehiculo("P_SC3",null,3);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoSaldoInsuficiente(){
    	aparcamiento.alquilarVehiculo("P_SC3",tarjetaSinSaldo,3);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoPlazaNula() {
    	aparcamiento.alquilarVehiculo(null,tarjetaConSaldo,3);
    }
   
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoIdPlazaVacio() {
    	aparcamiento.alquilarVehiculo("",tarjetaConSaldo,3);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoPlazaOcupadaSinVehiculo() {
    	aparcamiento.alquilarVehiculo("P_SC4", tarjetaConSaldo,3);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testAlquilarVehiculoPlazaReservadaSinVehiculo() {
    	aparcamiento.alquilarVehiculo("P_SC5", tarjetaConSaldo,3);
    }
    
    //--------------------Tests de Devolver Vehiculo-------------------------------------
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverVehiculoNulo() {
        aparcamiento.devolverVehiculo(null, tarjetaConSaldo, vehiculo);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverVehiculoVacio() {
    	aparcamiento.devolverVehiculo("",tarjetaConSaldo, vehiculo);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testTarjetaClienteNula() {
    	aparcamiento.devolverVehiculo("P_SC1",null,vehiculo);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testVehiculoNulo() {
    	aparcamiento.devolverVehiculo("P_SC1",tarjetaConSaldo,null);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverVehiculoInexistente() {
    	aparcamiento.devolverVehiculo("P-1",tarjetaConSaldo, vehiculo);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverVehiculoPlazaOcupada() {
        aparcamiento.devolverVehiculo("P_SC1", tarjetaConSaldo, vehiculo);           
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverVehiculoPlazaInoperativa() {
        aparcamiento.devolverVehiculo("P_SC2", tarjetaConSaldo, vehiculo);
    }
    
    @Test
    public void testDevolverVehiculoPlazaDisponible() {
        aparcamiento.devolverVehiculo("P_SC6", tarjetaConSaldo, vehiculo);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverVehiculoTarjetaSinSaldo() {
    	aparcamiento.devolverVehiculo("P_SC6", tarjetaSinSaldo, vehiculo);
    }
    
    @Test 
    public void testDevolverCocheElectricoEnPlazaConCargadorRapido() {
    	aparcamiento.devolverVehiculo("P_CC8", tarjetaConSaldo, vehiculoElectrico);
    }
    
    @Test 
    public void testDevolverMotoElectricoEnPlazaConCargadorSemiRapido() {
    	aparcamiento.devolverVehiculo("P_CC9", tarjetaConSaldo, vehiculoElectrico2);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverCocheElectricoEnPlazaSinCargador() {
    	aparcamiento.devolverVehiculo("P_SC6", tarjetaConSaldo, vehiculoElectrico);
    }
    
    @Test 
    public void testDevolverVehiculoGasolina() {
    	aparcamiento.devolverVehiculo("P_SC6", tarjetaConSaldo, vehiculo);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverMotoElectricaEnPlazaSinCargador() {
    	aparcamiento.devolverVehiculo("P_SC7", tarjetaConSaldo, vehiculoElectrico);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverMotoElectricoEnPlazaConCargadorRapido() {
    	aparcamiento.devolverVehiculo("P_CC8", tarjetaConSaldo, vehiculoElectrico2);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDevolverCocheElectricoEnPlazaConCargadorSemiRapido() {
    	aparcamiento.devolverVehiculo("P_CC9", tarjetaConSaldo, vehiculoElectrico);
    }
    
    
 //-------------------------Tests de distancia--------------------------------------
    
    @Test
    public void testdistancia() {
    	double distanciaLejana = aparcamiento.distancia(coords2);
    	assertEquals(DISTANCIA_ESPERADA_MTS,distanciaLejana,1000);
    	double distanciaCero = aparcamiento.distancia(aparcamiento.getCoordenadas());
    	assertEquals(0.0,distanciaCero,0.00);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDistanciaNula() {
    	aparcamiento.distancia(null);
    }
    
    @Test
    public void testDistanciaOtroParking() {
        EcoRiderParking aparcamiento2 = new EcoRiderParking("P002", "Nombre", "Direccion", coords2, 5, 2, 10, fianza, tasaAlquiler);      
        double distanciaCalculada = aparcamiento.distanciaAlAparcamientoACoordenada(aparcamiento2);
        assertEquals(DISTANCIA_ESPERADA_MTS, distanciaCalculada, 1000);
    }
    
    @Test (expected = IllegalArgumentException.class)
    public void testDistanciaOtroParkingnull() {        
    	aparcamiento.distanciaAlAparcamientoACoordenada(null);
        
    }
    
  //-------------------------Tests de ampliar--------------------------------------
    @Test
    public void testAmpliar() {
        int plazasIniciales = aparcamiento.getTotalPlazas(); 
        int bloque = aparcamiento.getBloqueExpansion(); 
        
        aparcamiento.ampliar();
       
        assertEquals(plazasIniciales + bloque,aparcamiento.getTotalPlazas());     
        assertEquals(EstadoPlaza.DISPONIBLE,aparcamiento.getEstadoPlaza("P_SC6"));
    }
    
  //-------------------------Tests de toString--------------------------------------
    
    @Test
    public void testToString() {
    	String prueba = "EcoRiderParking{id= A001, nombre= Nombre, direccion= Direccion, coordenadas= Long: 41.63608 GD, Lat: -4.77095 GD, numTotalPlazas= 12, bloqueExpansion= 3, fianza= 50.0 €, tasaAlquiler= 100.0 €/h}";
    	assertEquals(prueba, aparcamiento.toString());
    }
    
  //-------------------------Tests de equals--------------------------------------
    
  //-------------------------Tests de clone--------------------------------------
}

