package uva.poo.practica2;

public abstract class ElectricVehicle extends Vehiculo {

	public ElectricVehicle(String id, String marca, String modelo, String matricula, double kmAutonomia,
							double kmPorAlquiler, double kmTotales, double kwCapacidadBateria, double kw100kmconsumoMedio, double pCargaBateria) {
		super(id, marca, modelo, matricula, kmAutonomia, kmAutonomia, kmAutonomia);
		
	}
	//TODO: toString, equals, clone

}
