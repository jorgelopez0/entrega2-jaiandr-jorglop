package uva.poo.practica2;

public class ElectricMoto extends ElectricVehicle{

	public ElectricMoto(String id, String marca, String modelo, String matricula, double kmPorAlquiler,
			double kmTotales, double kwCapacidadBateria, double kwConsumoMedio100Km, double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, kmPorAlquiler, kmTotales, kwCapacidadBateria, kwConsumoMedio100Km,
				porcentajeCargaBateria);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean esElectrico() {
		return true;
	}

}
