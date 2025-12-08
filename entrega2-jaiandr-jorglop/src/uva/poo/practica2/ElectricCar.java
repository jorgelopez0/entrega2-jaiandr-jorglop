package uva.poo.practica2;
/**
 * Representa un Coche Electrico
 * @author jaiandr, jorglop.
 *
 */
public class ElectricCar extends ElectricVehicle{

	private double capacidadBateriaKW;
	
	public ElectricCar(String id, String marca, String modelo, String matricula, double kmAutonomia, double kmTotales, 
			double kwConsumoMedio100Km, double porcentajeCargaBateria, double capacidadBateriaKW) {
		super(id, marca, modelo, matricula, kmAutonomia, kmTotales, kwConsumoMedio100Km, porcentajeCargaBateria);
		this.capacidadBateriaKW = capacidadBateriaKW; 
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
	
	/**
	 * Devuelve la autonomia del vehiculo calculada como: kmAutonomia (km) = (capacidad / consumoMedio (litros cada 100km)) * 100
	 * @param kwCapacidadBateria
	 * @param consumoMedio
	 * @return la autonomia del vehiculo
	 * @throws IllegalArgumentException si el consumo medio es menor o igual a 0
	 * @throws IllegalArgumentException si la capacidad de la bateria es menor o igual a 0
	 */
	public double calcularAutonomia(double consumoMedio) {
		if (consumoMedio <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		return  (this.capacidadBateriaKW / consumoMedio) * 100;
	}

	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
		
		return 0.0;
	}
}
