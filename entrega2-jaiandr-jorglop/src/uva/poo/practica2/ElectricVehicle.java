package uva.poo.practica2;
/**
 * Representa un vehiculo electrico Coche o Moto
 * @author jaiandr, jorglop.
 *
 */
public abstract class ElectricVehicle extends Vehiculo {
	private double capacidadBateriaKW;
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
	 * @param capacidadBateriaKW
	 * @param kwConsumoMedio100Km
	 * @param porcentajeCargaBateria
	 */
	public ElectricVehicle(String id, String marca, String modelo, String matricula,
							double kmAutonomia, double kmTotales, double kwConsumoMedio100Km, double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, kmAutonomia, kmTotales);
		
		
        this.kwConsumoMedio100Km = kwConsumoMedio100Km;
        this.porcentajeCargaBateria = porcentajeCargaBateria;

	}
	
	/**
	 * Devuelve la capacidad de la bateria en kw
	 * @return la capacidad de la bateria en kw
	 */
	public double getCapacidadBateriaKW() {
		return capacidadBateriaKW;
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
	
	
	
	
	//TODO: toString, equals, clone
}
