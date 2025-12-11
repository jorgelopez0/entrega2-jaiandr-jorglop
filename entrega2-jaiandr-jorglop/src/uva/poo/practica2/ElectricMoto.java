package uva.poo.practica2;
/**
 * Representa una Moto Electrica
 * @author jaiandr, jorglop.
 *
 */

public class ElectricMoto extends ElectricVehicle{

	private double capacidadBateriaKW;
	private double consumoMedio100KmKW;
	
	public ElectricMoto(String id, String marca, String modelo, String matricula, double kmAutonomia, double kmTotales,
			double porcentajeCargaBateria, double capacidadBateriaKW, double consumoMedio100KmKW) {
		super(id, marca, modelo, matricula,kmTotales, porcentajeCargaBateria);
		if(capacidadBateriaKW < 4 || capacidadBateriaKW > 11) {
			throw new IllegalArgumentException("La capacidad de la bateria de las motos esta entre 4 y 11 kw");
		}
		if(consumoMedio100KmKW <= 0) {
			throw new IllegalArgumentException("El consumo medio no puede ser menor o igual a 0");
		}
		this.capacidadBateriaKW = capacidadBateriaKW;
		this.consumoMedio100KmKW = consumoMedio100KmKW;
		// Potencia de recarga de 6,9 kwH con corriente alterna
		
		super.setKmAutonomia(calcularAutonomia());
	}
	
	public ElectricMoto(ElectricMoto original) {
		super(original);
		this.capacidadBateriaKW = original.capacidadBateriaKW;
		this.consumoMedio100KmKW = original.consumoMedio100KmKW;
	}

	@Override
	public boolean esElectrico() {
		return true;
	}
	
	/**
	 * Devuelve la autonomia del vehiculo calculada como: kmAutonomia (km) = (capacidad / consumoMedio (litros cada 100km)) * 100
	 * @param kwCapacidadBateria
	 * @param consumoMedio
	 * @return la autonomia del vehiculo
	 * @throws IllegalArgumentException si el consumo medio es menor o igual a 0
	 * @throws IllegalArgumentException si la capacidad de la bateria es menor o igual a 0
	 */
	public double calcularAutonomia() {
		if (consumoMedio100KmKW <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		return  (this.capacidadBateriaKW / consumoMedio100KmKW) * 100;
	}

	/**
	 * Calcula la fianza que hay que pagar sumandole a la fianza inicial el porcentaje 
	 * correstpondiente a este tipo de vehiculo
	 * @param fianza la cantidad impuesta por EcoRiderSharing
	 * @return la fianza a pagar
	 */
	@Override
	public double getFianzaAPagar(double fianza) {
		fianza -= fianza*0.1;
		return fianza;
	}
	
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
		double costeRecarga = 0;
		double alquiler = tasaAlquiler + costeRecarga;
		return alquiler;
	}
	
	
	@Override
	public String toString() {
		return super.toString() + " Capacidad de la bateria: " + capacidadBateriaKW + " kw" + " Consumo medio cada 100 km: " 
	+ consumoMedio100KmKW + " kw";
	}
	
	@Override
	public ElectricMoto clone() {
	    return new ElectricMoto(this);
	}
}
