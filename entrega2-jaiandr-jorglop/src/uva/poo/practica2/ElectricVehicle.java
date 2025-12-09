package uva.poo.practica2;
/**
 * Representa un vehiculo electrico Coche o Moto
 * @author jaiandr, jorglop.
 *
 */
public abstract class ElectricVehicle extends Vehiculo {
	
	public static final double IMPORTE_POR_KW_DE_CONTINUA = 0;
	public static final double IMPORTE_POR_KW_DE_ALTERNA = 0;
	private double porcentajeCargaBateria;
	private double kwcapacidadBateria;
	private double consumoMediopor100KmKw;
	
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
		if(consumoMediopor100KmKw <= 0) {
			throw new IllegalArgumentException("El consumo medio no puede ser menor o igual a 0");
		}
		
        this.porcentajeCargaBateria = porcentajeCargaBateria;
        this.kwcapacidadBateria = kwcapacidadBateria;
        this.consumoMediopor100KmKw = consumoMediopor100KmKw;   
        
        super.setKmAutonomia(calcularAutonomia());

	}
	/**
	 * Comprueba que el Vehioculo es electrico
	 * @return true
	 */
	@Override
	public boolean esElectrico() {
	    return true;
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
