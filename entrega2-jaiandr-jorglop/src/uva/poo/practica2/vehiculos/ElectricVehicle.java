package uva.poo.practica2.vehiculos;

/**
 * Representa un vehiculo electrico Coche o Moto
 * @author jaiandr, jorglop.
 *
 */
public abstract class ElectricVehicle extends Vehiculo {
	
	private double porcentajeCargaBateria;
	private double tarifaCargadorActual;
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
	/**
	 * Comprueba que el Vehioculo es electrico
	 * @return true
	 */
	@Override
	public boolean esElectrico() {
	    return true;
	}
	
	public abstract boolean esCoche();
	/**
	 * Devuelve el porcentaje de carga de la bateria actual
	 * @return el porcentaje de carga de la bateria actual
	 */
	public double getPorcentajeCargaBateria() {
		return porcentajeCargaBateria;
	}
	
	public double getTarifaEuroKwh() {
        return this.tarifaCargadorActual;
    }
	
	public void setTarifaCargadorActual(double tarifa) {
        if(tarifa < 0) {
            throw new IllegalArgumentException("La tarifa no puede ser negativa.");
        }
        this.tarifaCargadorActual = tarifa;
    }
	@Override
	public String toString() {
		return super.toString() + " Porcentaje de Bateria actual" + porcentajeCargaBateria;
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
