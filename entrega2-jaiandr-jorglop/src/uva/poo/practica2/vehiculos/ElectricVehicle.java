package uva.poo.practica2.vehiculos;

/**
 * Representa un vehiculo electrico Coche o Moto
 * @author jaiandr, jorglop.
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
	 * @throws IllegalArgumentException si la bateria no esta entre 0 y 100
	 */
	public ElectricVehicle(String id, String marca, String modelo, String matricula, double kmTotales,
		double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, kmTotales);
		if(porcentajeCargaBateria < 0 || porcentajeCargaBateria > 100) {
			throw new IllegalArgumentException("La bateria debe estar entre 0 y 100");
		}
        this.porcentajeCargaBateria = porcentajeCargaBateria;
	}
	
	/**
	 * Funcion abstracta que comparten ElectricCar y ElectricMoto
	 * @return capacidad de la bateria en kw
	 */
	public abstract double getCapacidadBateriaKW();
	
	/**
     * Implementación única de la recarga para todos los vehículos eléctricos.
     * Basado en la fórmula: capacidad * (100 - porcentajeActual) / 100.
     * @return la recarga en kw para que la bateria este al maximo
     */
    @Override
    public double getRecarga() {
        return getCapacidadBateriaKW() * (100.0 - getPorcentajeCargaBateria()) / 100.0;
    }
    
    /**
     * Indica que se recarga la bateria del vehiculo
     */
    @Override
   	public void rellenarDeposito() {
   		this.porcentajeCargaBateria = 100.0;
   	}
	
	/**
	 * Devuelve el porcentaje de carga de la bateria actual
	 * @return el porcentaje de carga de la bateria actual
	 */
	public double getPorcentajeCargaBateria() {
		return porcentajeCargaBateria;
	}
	
	public void setPorcentajeCargaBateria(double porcentajeCargaBateria) {
		if(porcentajeCargaBateria < 0 || porcentajeCargaBateria > 100) {
			throw new IllegalArgumentException("La bateria debe estar entre 0 y 100");
		}
		this.porcentajeCargaBateria = porcentajeCargaBateria;
	}
	
	@Override
	public String toString() {
		return super.toString() + " Porcentaje de Bateria actual: " + porcentajeCargaBateria;
	}
	
	@Override
	public ElectricVehicle clone() {
	    return (ElectricVehicle) super.clone();
	}
	
	@Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        return true;
    }
}
