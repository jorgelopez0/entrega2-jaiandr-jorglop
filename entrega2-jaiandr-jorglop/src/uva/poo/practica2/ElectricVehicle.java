package uva.poo.practica2;
/**
 * Representa un vehiculo electrico Coche o Moto
 * @author jaiandr, jorglop.
 *
 */
public abstract class ElectricVehicle extends Vehiculo {
	private double kwCapacidadBateria;
	private double kwConsumoMedio100Km;
	private double porcentajeCargaBateria;
	
	/**
	 * Construye un vehiculo electrico ya sea coche o moto
	 * @param id
	 * @param marca
	 * @param modelo
	 * @param matricula
	 * @param kmAutonomia
	 * @param kmTotales
	 * @param kwCapacidadBateria
	 * @param kwConsumoMedio100Km
	 * @param porcentajeCargaBateria
	 */
	public ElectricVehicle(String id, String marca, String modelo, String matricula,
							double kmAutonomia, double kmTotales, double kwCapacidadBateria, double kwConsumoMedio100Km, double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, calcularAutonomia(kwCapacidadBateria, kwConsumoMedio100Km), kmTotales);
		
		this.kwCapacidadBateria = kwCapacidadBateria; 
        this.kwConsumoMedio100Km = kwConsumoMedio100Km;
        this.porcentajeCargaBateria = porcentajeCargaBateria;

	}
	
	/**
	 * Devuelve la capacidad de la bateria en kw
	 * @return la capacidad de la bateria en kw
	 */
	public double getKwCapacidadBateria() {
		return kwCapacidadBateria;
	}
	
	/** 
	 * Devuelve el consumo medio a los 100 km en kw
	 * @return el consumo medio a los 100 km en kw
	 */
	public double getKwConsumoMedio100Km() {
		return kwConsumoMedio100Km;
	}
	
	/**
	 * Devuelve el porcentaje de carga de la bateria actual
	 * @return el porcentaje de carga de la bateria actual
	 */
	public double gertPorcentajeCargaBateria() {
		return porcentajeCargaBateria;
	}
	
	/**
	 * Devuelve la autonomia del vehiculo calculada como: kmAutonomia (km) = (capacidad / consumoMedio (litros cada 100km)) * 100
	 * @param kwCapacidadBateria
	 * @param consumoMedio
	 * @return la autonomia del vehiculo
	 * @throws IllegalArgumentException si el consumo medio es menor o igual a 0
	 * @throws IllegalArgumentException si la capacidad de la bateria es menor o igual a 0
	 */
	private static double calcularAutonomia(double kwCapacidadBateria,double consumoMedio) {
		if (consumoMedio <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		if (kwCapacidadBateria <= 0) {
			throw new IllegalArgumentException("La capacidad de la bateria debe ser positiva y distinta de 0.");
		}
		return  (kwCapacidadBateria / consumoMedio) * 100;
	}
	
	//TODO: temas de finanzas
	//TODO: toString, equals, clone
}
