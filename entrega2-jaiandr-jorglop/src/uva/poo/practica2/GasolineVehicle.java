package uva.poo.practica2;

public class GasolineVehicle extends Vehiculo{
	
	public static final double LDEPOSITO = 45.0;
	
	public GasolineVehicle(String id, String marca, String modelo, String matricula, double kmAutonomia, double kmPorAlquiler, double kmTotales) {
		super(id, marca, modelo, matricula, kmAutonomia, kmPorAlquiler, kmTotales);
		
	}
	//TODO: toString, equals, clone
}
