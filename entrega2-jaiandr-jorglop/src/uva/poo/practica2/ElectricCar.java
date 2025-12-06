package uva.poo.practica2;

public class ElectricCar extends ElectricVehicle{

	
	public ElectricCar(String id, String marca, String modelo, String matricula, double kmAutonomia, double kmTotales,
			double kwCapacidadBateria, double kwConsumoMedio100Km, double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, kmAutonomia, kmTotales, kwCapacidadBateria, kwConsumoMedio100Km,
				porcentajeCargaBateria);
	}

	@Override
	public boolean esElectrico() {
		return true;
	}

}
