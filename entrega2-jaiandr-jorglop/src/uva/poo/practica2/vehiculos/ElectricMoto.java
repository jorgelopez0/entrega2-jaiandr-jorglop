package uva.poo.practica2.vehiculos;

/**
 * Representa una Moto Electrica
 * @author jaiandr, jorglop.
 *
 */

public class ElectricMoto extends ElectricVehicle{

	private double capacidadBateriaKW;
	private double consumoMedio100KmKW;
	private int numeroOcupantes;
	
	/**
	 * @param id del vehiculo
	 * @param marca del vehiculo
	 * @param modelo del vehiculo
	 * @param matricula del vehiculo
	 * @param kmTotales del vehiculo
	 * @param porcentajeCargaBateria del vehiculo
	 * @param capacidadBateriaKW del vehiculo
	 * @param consumoMedio100KmKW del vehiculo
	 * @throws IllegalArgumentException La capacidad de la bateria de las motos esta entre 4 y 11 kw
	 * @throws IllegalArgumentException El consumo medio no puede ser menor o igual a 0
	 */
	public ElectricMoto(String id, String marca, String modelo, String matricula, double kmTotales,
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
		this.numeroOcupantes = 0;
		
		super.setKmAutonomia(calcularAutonomia());
	}
	
	/**
	 * Indica si es una moto electrica
	 * @return true
	 */
	@Override
	public boolean esMotoElectrica() {
		return true;
	}
	
	/**
	 * Indica si es un coche electrico
	 * @return false
	 */
	@Override 
	public boolean esCocheElectrico() {
		return false;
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
	 * Devuelve el numero de Ocupantes del vehiculo
	 * @return el numero de Ocupantes del vehiculo
	 */
	public double getNumeroOcupantes() {
		return numeroOcupantes;
	}
	
	/**
	 * Modifica la capacidad de la bateria en kw
	 * @param capacidadBateriaKW nueva para cambiar
	 * @throws IllegalArgumentException si la capacidad de la bateria de las motos no esta entre 4 y 11 kw
	 */
	public void setCapacidadBateriaKW(double capacidadBateriaKW) {
		if(capacidadBateriaKW < 4 || capacidadBateriaKW > 11) {
			throw new IllegalArgumentException("La capacidad de la bateria de las motos esta entre 4 y 11 kw");
		}
		this.capacidadBateriaKW = capacidadBateriaKW;
	}

	/**
	 * Modifica el consumo medio cada 100 km en kw
	 * @param consumoMedio100KmKW nuevo para cambiar
	 * @throws IllegalArgumentException si el consumo medio no puede ser menor o igual a 0
	 */
	public void setConsumoMedio100KmKW(double consumoMedio100KmKW) {
		if(consumoMedio100KmKW <= 0) {
			throw new IllegalArgumentException("El consumo medio no puede ser menor o igual a 0");
		}
		this.consumoMedio100KmKW = consumoMedio100KmKW;
	}
	
	/**
     * Establece el numero de ocupantes del vehiculo.
     * @param numeroOcupantes Numero de personas (minimo 1)
     * @throws IllegalArgumentException si es menor que 1 o mayor que 5 (maximo en un coche)
     */
	@Override
    public void setNumeroOcupantes(int numeroOcupantes) {
        if (numeroOcupantes < 1 || numeroOcupantes > 2) {
            throw new IllegalArgumentException("Debe haber al menos 1 ocupante y no mas de 2.");
        }
        this.numeroOcupantes = numeroOcupantes;
    }
	
	/**
	 * Devuelve la autonomia del vehiculo calculada como: kmAutonomia (km) = (capacidad / consumoMedio (litros cada 100km)) * 100
	 * @return la autonomia del vehiculo
	 */
	public double calcularAutonomia() {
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
	
	/**
	 * Convierte en un String el objeto ElectricMoto
	 * @return string de moto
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
        ElectricMoto otro = (ElectricMoto) obj;
        
        return Math.abs(this.getConsumoMedio100KmKW() - 
                otro.getConsumoMedio100KmKW()) < 0.0001;
    }
	
	/**
	 * Clona un objeto ElectricMoto
	 * @return objeto ElectricMoto identico al original
	 */
	@Override
	public ElectricMoto clone() {
	    return (ElectricMoto) super.clone();
	}
}
