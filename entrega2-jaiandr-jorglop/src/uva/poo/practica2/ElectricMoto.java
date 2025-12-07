package uva.poo.practica2;
/**
 * Representa una Moto Electrica
 * @author jaiandr, jorglop.
 *
 */

public class ElectricMoto extends ElectricVehicle{

	public ElectricMoto(String id, String marca, String modelo, String matricula, double kmAutonomia,
			double kmTotales, double kwCapacidadBateria, double kwConsumoMedio100Km, double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, kmAutonomia, kmTotales, kwCapacidadBateria, kwConsumoMedio100Km,
				porcentajeCargaBateria);
		// Capacidad de bateria entre 4 y 11 kw
		// Potencia de recarga de 6,9 kwH con corriente alterna
	}

	@Override
	public boolean esElectrico() {
		return true;
	}

	@Override
	public double getFianzaAPagar(double fianza) {
		fianza -= fianza*0.1;
		return fianza;
	}
}
