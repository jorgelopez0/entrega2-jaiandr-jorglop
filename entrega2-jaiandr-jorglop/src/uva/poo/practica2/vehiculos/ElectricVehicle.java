package uva.poo.practica2.vehiculos;

/**
 * Representa un vehiculo electrico Coche o Moto
 * @author jaiandr, jorglop.
 */

public abstract class ElectricVehicle extends Vehiculo {
	
	private double porcentajeCargaBateria;
	
	/**
	 * Construye un vehiculo electrico ya sea coche o moto le añade al vehiculo base el porcentaje de bateria
	 * @param id del vehiculo
	 * @param marca del vehiculo
	 * @param modelo del vehiculo
	 * @param matricula del vehiculo
	 * @param kmTotales del vehiculo
	 * @param porcentajeCargaBateria del vehiculo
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
     * Implementación unica de la recarga para todos los vehículos electricos.
     * Basado en la formula: capacidad * (100 - porcentajeActual) / 100.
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
	/**
	 * Modifica el porcentaje de carga actual de la bateria.
	 * @param porcentajeCargaBateria El nuevo porcentaje de carga (entre 0 y 100).
	 * @throws IllegalArgumentException si el porcentaje es menor que 0 o mayor que 100.
	 */
	public void setPorcentajeCargaBateria(double porcentajeCargaBateria) {
		if(porcentajeCargaBateria < 0 || porcentajeCargaBateria > 100) {
			throw new IllegalArgumentException("La bateria debe estar entre 0 y 100");
		}
		this.porcentajeCargaBateria = porcentajeCargaBateria;
	}
	
	/**
	 * Devuelve una representacion en texto del vehiculo electrico.
	 * Añade el porcentaje de bateria a la informacion del vehiculo base.
	 * @return String con la informacion del vehiculo y su carga actual.
	 */
	@Override
	public String toString() {
		return super.toString() + " Porcentaje de Bateria actual: " + porcentajeCargaBateria;
	}
	/**
	 * Crea y devuelve una copia exacta de este vehiculo electrico.
	 * @return Una nueva instancia de ElectricVehicle clonada.
	 */
	@Override
	public ElectricVehicle clone() {
	    return (ElectricVehicle) super.clone();
	}
	
	/**
	 * Compara si este vehiculo electrico es igual a otro objeto.
	 * Se basa en la igualdad de la clase padre y verifica que ambos objetos
	 * sean exactamente de la misma clase (evita mezclar coches y motos).
	 * @param obj El objeto con el que comparar.
	 * @return true si son iguales, false en caso contrario.
	 */
	@Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ElectricVehicle otro = (ElectricVehicle) obj;

        if (this.getCapacidadBateriaKW() != otro.getCapacidadBateriaKW()) {
            return false;
        }
        
        return true;
    }
}
