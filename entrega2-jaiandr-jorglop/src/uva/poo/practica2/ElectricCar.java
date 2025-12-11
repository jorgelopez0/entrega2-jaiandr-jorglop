package uva.poo.practica2;
/**
 * Representa un Coche Electrico
 * @author jaiandr, jorglop.
 *
 */
public class ElectricCar extends ElectricVehicle{

	private double capacidadBateriaKW;
	private double consumoMedio100KmKW;
	private int numeroOcupantes;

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
		// Potencia de recarga con corriente continua: 100kwH y alterna: inferior a 9kwH
		
		super.setKmAutonomia(calcularAutonomia());
	}
	
	public ElectricCar(ElectricCar original) {
		super(original);
		this.capacidadBateriaKW = original.capacidadBateriaKW;
		this.consumoMedio100KmKW = original.consumoMedio100KmKW;
	}

	public double getCapacidadBateriaKW() {
		return capacidadBateriaKW;
	}

	public void setCapacidadBateriaKW(double capacidadBateriaKW) {
		this.capacidadBateriaKW = capacidadBateriaKW;
	}

	public double getConsumoMedio100KmKW() {
		return consumoMedio100KmKW;
	}

	public void setConsumoMedio100KmKW(double consumoMedio100KmKW) {
		this.consumoMedio100KmKW = consumoMedio100KmKW;
	}
	/**
     * Establece el número de ocupantes del vehículo.
     * @param numeroOcupantes Numero de personas (minimo 1)
     * @throws IllegalArgumentException si es menor que 1
     */
    public void setNumeroOcupantes(int numeroOcupantes) {
        if (numeroOcupantes < 1) {
            throw new IllegalArgumentException("Debe haber al menos 1 ocupante.");
        }
        this.numeroOcupantes = numeroOcupantes;
    }
	@Override
	public boolean esElectrico() {
		return true;
	}
	
	/**
	 * Calcula la fianza que hay que pagar sumandole a la fianza inicial el porcentaje 
	 * correstpondiente a este tipo de vehiculo
	 * @param fianza la cantidad impuesta por EcoRiderSharing
	 * @return la fianza a pagar
	 */ 
	@Override
	public double getFianzaAPagar(double fianza) {
		fianza += fianza*0.05; //Averiguar como hacer lo de los ocupantes
		return fianza;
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
		if (this.consumoMedio100KmKW <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		return  (this.capacidadBateriaKW / consumoMedio100KmKW) * 100;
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
	public ElectricCar clone() {
	    return new ElectricCar(this);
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
