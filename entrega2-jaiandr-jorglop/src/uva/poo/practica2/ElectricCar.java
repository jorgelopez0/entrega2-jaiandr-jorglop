package uva.poo.practica2;
/**
 * Representa un Coche Electrico
 * @author jaiandr, jorglop.
 *
 */
public class ElectricCar extends ElectricVehicle{

	
	public ElectricCar(String id, String marca, String modelo, String matricula, double kmAutonomia, double kmTotales,
			double kwCapacidadBateria, double kwConsumoMedio100Km, double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, kmAutonomia, kmTotales, kwCapacidadBateria, kwConsumoMedio100Km,
				porcentajeCargaBateria);
		// Capacidad de bateria entre 30 y 65 kw
		// Potencia de recarga con corriente continua: 100kwH y alterna: inferior a 9kwH
	}

	@Override
	public boolean esElectrico() {
		return true;
	}
	
	@Override
	public double getFianzaAPagar(double fianza) {
		fianza += fianza*0.05; //Averiguar como hacer lo de los ocupantes
		return fianza;
	}

}
