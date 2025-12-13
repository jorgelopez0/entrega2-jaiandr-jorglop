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
		this.numeroOcupantes = 5;
		// Potencia de recarga con corriente continua: 100kwH y alterna: inferior a 9kwH
		
		super.setKmAutonomia(calcularAutonomia());
	}
	
	/**
	 * Devuelve la capacidad de la bateria en kw
	 * @return la capacidad de la bateria en kw
	 */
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
	
	public double getTarifaEuroKWh() {
		return 0.0;
	}

	/**
	 * Modifica la capacidad de la bateria en kw
	 * @param capacidadBateriaKW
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
	 * @param consumoMedio100KmKW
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
    public void setNumeroOcupantes(int numeroOcupantes) {
        if (numeroOcupantes < 1 || numeroOcupantes > 5) {
            throw new IllegalArgumentException("Debe haber al menos 1 ocupante.");
        }
        this.numeroOcupantes = numeroOcupantes;
    }
    
    /*
    public void setTarifaCargadorActual(double tarifa) {
        if (tarifa < 0) throw new IllegalArgumentException("La tarifa no puede ser negativa.");
        this.tarifaCargadorActual = tarifa;
    }*/
    
    /**
     * Indica que el vehiculo es electrico
     */
	@Override
	public boolean esElectrico() {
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
	
	/**
	 * Hereda de Vehiculo y calcula el alquiler que hay que pagar sumandole a la tasa 
	 * inicial el coste de recarga correspondiente a este tipo de vehiculo
	 * @param alquiler la cantidad impuesta por EcoRiderSharing
	 * @return la tasa a pagar
	 */ 
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
		double estadoCargaBateriaPorcentaje = 100.0 - super.getPorcentajeCargaBateria();
		double costeRecarga = getTarifaEuroKwh() * this.capacidadBateriaKW * (estadoCargaBateriaPorcentaje/100.0);
		double alquiler = tasaAlquiler + costeRecarga;
		return alquiler;
	}
	
	/**
	 * Crea un String con los datos de un coche electrico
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
	
	/**
	 * Clone un objeto coche electrico
	 * @return un objeto ElectricCar identico al original
	 */
	@Override
	public ElectricCar clone() {
	    return (ElectricCar) super.clone();
	}
}
