package uva.poo.practica2.vehiculos;

/**
 * Representa un Coche Electrico
 * @author jaiandr, jorglop.
 *
 */
public class ElectricCar extends ElectricVehicle{

	private double capacidadBateriaKW;
	private double consumoMedio100KmKW;
	private int numeroOcupantes;

	/**
	 * Construye una coche electrico
	 * @param id identificador del vehiculo
	 * @param marca del vehiculo
	 * @param modelo del vehiculo 
	 * @param matricula del vehiculo
	 * @param kmTotales del vehiculo
	 * @param porcentajeCargaBateria porcentaje de la bateria del vehiculo
	 * @param capacidadBateriaKW capacidad total de la bateria
	 * @param consumoMedio100KmKW consumo medio del vehiculo
	 * @throws IllegalArgumentException si la capacidad es menor a 30 o mayor 65
	 * @throws IllegalArgumentException si el cosumo es menor o igual a 0
	 */
	public ElectricCar(String id, String marca, String modelo, String matricula, double kmTotales,
			double porcentajeCargaBateria, double capacidadBateriaKW, double consumoMedio100KmKW) {
		super(id, marca, modelo, matricula, kmTotales, porcentajeCargaBateria);
		if(capacidadBateriaKW < 30 || capacidadBateriaKW > 65) {
			throw new IllegalArgumentException("La capacidad de la bateria de los coches esta entre 30 y 65 kw");
		}
		if(consumoMedio100KmKW <= 0) {
			throw new IllegalArgumentException("El consumo medio no puede ser menor o igual a 0");
		}
		this.capacidadBateriaKW = capacidadBateriaKW; 
		this.consumoMedio100KmKW = consumoMedio100KmKW;
		this.numeroOcupantes = 0;
		
		super.setKmAutonomia(calcularAutonomia());
	}
	
	/**
	 * Devuelve la capacidad de la bateria en kw
	 * @return la capacidad de la bateria en kw
	 */
	@Override
	public double getCapacidadBateriaKW() {
		return capacidadBateriaKW;
	}
	
	/**
	 * Devuelve el consumo medio cada 100 km en kw
	 * @return el consumo medio cada 100 km en kw
	 */
	public double getConsumoMedio100KmKW() {
		return consumoMedio100KmKW;
	}

	/**
	 * Modifica la capacidad de la bateria en kw
	 * @param capacidadBateriaKW nuevo para cambiarlo
	 * @throws IllegalArgumentException si la capacidad de la bateria de los coches no esta entre 30 y 65 kw
	 */
	public void setCapacidadBateriaKW(double capacidadBateriaKW) {
		if(capacidadBateriaKW < 30 || capacidadBateriaKW > 65) {
			throw new IllegalArgumentException("La capacidad de la bateria de los coches esta entre 30 y 65 kw");
		}
		this.capacidadBateriaKW = capacidadBateriaKW;
	}

	/**
	 * Modifica el consumo medio cada 100 km en kw
	 * @param consumoMedio100KmKW nuevo para cambiarlo
	 * @throws IllegalArgumentException si el consumo medio no puede ser menor o igual a 0
	 */
	public void setConsumoMedio100KmKW(double consumoMedio100KmKW) {
		if(consumoMedio100KmKW <= 0) {
			throw new IllegalArgumentException("El consumo medio no puede ser menor o igual a 0");
		}
		this.consumoMedio100KmKW = consumoMedio100KmKW;
	}
	
	/**
	 * Devuelve el numero de ocupantes cuando el vehiculo esta alquilado
	 * @return numero de ocupantes del vehiculo
	 */
	public double getNumeroOcupantes() {
		return numeroOcupantes;
	}
	
	/**
     * Establece el numero de ocupantes del vehiculo.
     * @param numeroOcupantes Numero de personas (minimo 1)
     * @throws IllegalArgumentException si es menor que 1 o mayor que 5 (maximo en un coche)
     */
	@Override
    public void setNumeroOcupantes(int numeroOcupantes) {
        if (numeroOcupantes < 1 || numeroOcupantes > 5) {
            throw new IllegalArgumentException("Debe haber al menos 1 ocupante.");
        }
        this.numeroOcupantes = numeroOcupantes;
    }
    
    /**
     * Indica que el vehiculo es una moto electrica
     * @return false
     */
	@Override
	public boolean esMotoElectrica() {
		return false;
	}
	
	/**
     * Indica que el vehiculo es un coche electrico
     * @return true
     */
	@Override 
	public boolean esCocheElectrico() {
		return true;
	}
	
	/**
	 * Hereda de Vehiculo y calcula la fianza que hay que pagar sumandole a la fianza 
	 * inicial el porcentaje correstpondiente a este tipo de vehiculo
	 * @param fianza la cantidad impuesta por EcoRiderSharing
	 * @return la fianza a pagar
	 */ 
	@Override
	public double getFianzaAPagar(double fianza) {
		fianza += (fianza*0.05)*this.numeroOcupantes; 
		return fianza;
	}
	
	/**
	 * Devuelve la autonomia del vehiculo calculada como: kmAutonomia (km) = (capacidad / consumoMedio (litros cada 100km)) * 100
	 * @return la autonomia del vehiculo 
	 */
	public double calcularAutonomia() {
		return  (this.capacidadBateriaKW / consumoMedio100KmKW) * 100;
	}
	
	/**
	 * Crea un String con los datos de un coche electrico
	 * @return string de la clase ElectricCar
	 */
	@Override
	public String toString() {
		return super.toString() + " Capacidad de la bateria: " + capacidadBateriaKW + " kw" + " Consumo medio cada 100 km: " 
	+ consumoMedio100KmKW + " kw";
	}
	
	/**
	 * Verifica si otro objeto es igual a este
	 * @param obj Un objeto cualquiera
	 * @return true si el objeto es el mismo
	 */
	@Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ElectricCar otro = (ElectricCar) obj;
        return Math.abs(this.getConsumoMedio100KmKW() - 
                otro.getConsumoMedio100KmKW()) < 0.0001;
    }
	
	/**
	 * Clone un objeto coche electrico
	 * @return un objeto ElectricCar identico al original
	 */
	@Override
	public ElectricCar clone() {
	    return (ElectricCar) super.clone();
	}
}
