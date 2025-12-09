package uva.poo.practica2;
/**
 * Representa un vehiculo electrico Coche o Moto
 * @author jaiandr, jorglop.
 *
 */
public abstract class ElectricVehicle extends Vehiculo {
	private double porcentajeCargaBateria;
	
	/**
	 * Construye un vehiculo electrico ya sea coche o moto
	 * @param id
	 * @param marca
	 * @param modelo
	 * @param matricula
	 * @param kmTotales
	 * @param porcentajeCargaBateria
	 */
	public ElectricVehicle(String id, String marca, String modelo, String matricula, double kmTotales,
		double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, kmTotales);
        this.porcentajeCargaBateria = porcentajeCargaBateria;
	}
	
	public ElectricVehicle(ElectricCar original) {
		super(original);
		//this.porcentajeCargaBateria = original.porcentajeCargaBateria;
	}
	
	public ElectricVehicle(ElectricMoto original) {
		super(original);
		//this.porcentajeCargaBateria = original.porcentajeCargaBateria;
	}

	/**
	 * Devuelve el porcentaje de carga de la bateria actual
	 * @return el porcentaje de carga de la bateria actual
	 */
	public double getPorcentajeCargaBateria() {
		return porcentajeCargaBateria;
	}
	
	@Override
	public String toString() {
		return super.toString() + " Porcentaje de Bateria actual" + porcentajeCargaBateria;
	}
	//TODO: equals, clone
}
