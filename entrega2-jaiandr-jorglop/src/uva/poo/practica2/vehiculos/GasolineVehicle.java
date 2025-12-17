package uva.poo.practica2.vehiculos;


/**
 * Representa un Coche a Gasolina
 * @author jaiandr, jorglop.
 */

public class GasolineVehicle extends Vehiculo{
	
	public static final int CAPACIDAD_DEPOSITO = 45;
	public static final double IMPORTE_POR_LITRO_GASOLINA = 1.5;
	private double consumoMedioPor100KmLitros;
	private double litrosNivelCombustibleActual;
	private int numeroOcupantes;
	
	/**
	 * Construye un vehiculo de gasolina a partir de la clase y vehiculo y añadiendole el consumo medio
	 * @param id del vehiculo
	 * @param marca del vehiculo
	 * @param modelo del vehiculo
	 * @param matricula del vehiculo
	 * @param kmTotales del vehiculo
	 * @param consumoMedioPor100KmLitros consumo del vehiculo cada 100km
	 * @throws IllegalArgumentException si el consumo Medio es menor o igual 0
	 */
	public GasolineVehicle(String id, String marca, String modelo, String matricula, double kmTotales,
			double consumoMedioPor100KmLitros) {
		
		super(id, marca, modelo, matricula, kmTotales);
		if(consumoMedioPor100KmLitros <= 0) {
			throw new IllegalArgumentException("El consumo medio no puede ser menor o igual a 0");
		}
		this.consumoMedioPor100KmLitros = consumoMedioPor100KmLitros;
        this.litrosNivelCombustibleActual = CAPACIDAD_DEPOSITO;
        this.numeroOcupantes = 0;
        
        super.setKmAutonomia(calcularAutonomia());
	}
	
	/**
	 * Devuelve el consumo medio del vehiculo por 100km 
	 * @return  el consumo medio del vehiculo por 100km
	 */
	public double getConsumoMedioLitrosPor100Km() {
        return consumoMedioPor100KmLitros;
    }
	
	/**
	 * Devuelve el nivel de combustible actual del vehiculo
	 * @return el nivel de combustible actual del vehiculo
	 */
    public double getLNivelCombustibleActual() {
        return litrosNivelCombustibleActual;
    }
    
    /**
     * Devuelve el numero de ocupantes que tiene el vehiculo, si no esta alquilado el numero es 0
     * @return devuelve el numero de ocupantes
     */
    public int getNumeroOcupantes() {
    	return this.numeroOcupantes;
    }
	
	/**
	 * Devuelve el consumo medio del vehiculo por 100km 
	 * @param consumoMedioPor100KmLitros el consumo medio del vehiculo por 100km
	 * @throws IllegalArgumentException si el consumo Medio es menor o igual 0
	 */
	public void setConsumoMedioLitrosPor100Km(double consumoMedioPor100KmLitros ) {
		if(consumoMedioPor100KmLitros <= 0) {
			throw new IllegalArgumentException("El consumo medio no puede ser menor o igual a 0");
		}
        this.consumoMedioPor100KmLitros = consumoMedioPor100KmLitros ;
    }

	
    /**
     * Establece el numero de ocupantes del vehículo.
     * @param numeroOcupantes Numero de personas (minimo 1)
     * @throws IllegalArgumentException si es menor que 1
     */
    @Override
    public void setNumeroOcupantes(int numeroOcupantes) {
        if (numeroOcupantes < 1 || numeroOcupantes > 5) {
            throw new IllegalArgumentException("Debe haber al menos 1 ocupante.");
        }
        this.numeroOcupantes = numeroOcupantes;
    }
    
    /**
     * Modifica el nivel de combustible del vehiculo
     * @param litrosNivelCombustibleActual litros del deposito actual
     * @throws IllegalArgumentException si el combustible es menor que 0 o mayor a 45
     */
    public void setLitrosNivelCombustibleActual(double litrosNivelCombustibleActual) {
    	if(litrosNivelCombustibleActual < 0 || litrosNivelCombustibleActual > 45) {
    		throw new IllegalArgumentException("El nivel de combustible no puede ser ni menor a 0 ni mayor que la capacidad maxima");
    	}
    	this.litrosNivelCombustibleActual = litrosNivelCombustibleActual;
    }
    
    /**
     * Devuelve la automia del vehiculo calculada como: kmAutonomia (km) = (capacidad / consumoMedio (litros cada 100km)) * 100
     * @return la autonomia del vehiculo
     */
    @Override
	public double calcularAutonomia() {
    	return (CAPACIDAD_DEPOSITO /this.consumoMedioPor100KmLitros) * 100;
	}
	
	/**
	 * Modifica el nivel de combustible actual cuando el deposito se vuelve a llenar 
	 */
    @Override
	public void rellenarDeposito() {
		this.litrosNivelCombustibleActual = CAPACIDAD_DEPOSITO;
	}
	
    /**
     * Devuelve la cantidad de litros de combustible a rellenar
     * @return recarga que recibe el vehiculo
     */
	@Override
	public double getRecarga() {
		return CAPACIDAD_DEPOSITO - this.litrosNivelCombustibleActual;
	}
	
	/**
	 * Comprueba que el vehiculo no es electrico
	 * @return false no puede ser electrico
	 */
	@Override
	public boolean esMotoElectrica() {
		return false;
	}
	
	/**
	 * Comprueba que el vehiculo no es electrico
	 * @return false no puede ser electrico
	 */
	@Override 
	public boolean esCocheElectrico() {
		return false;
	}
	
	/**
	 * Calcula la fianza que hay que pagar sumandole a la fianza inicial el porcentaje 
	 * correstpondiente a este tipo de vehiculo
	 * @param fianza la cantidad impuesta por EcoRiderSharing
	 * @return la fianza a pagar
	 */
	@Override
	public double getFianzaAPagar(double fianza) {
		fianza += (fianza*0.05)*numeroOcupantes; 
		return fianza;
	}
	
	@Override
	public String toString() {
		return super.toString() + " Litros de combustible actual= " + litrosNivelCombustibleActual + " L" + " Consumo medio cada 100 km= " 
				+ consumoMedioPor100KmLitros + " L";
	}
	
	@Override
	public GasolineVehicle clone() {
	    return (GasolineVehicle) super.clone();
	}
	
	@Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        
        GasolineVehicle otro = (GasolineVehicle) obj;

        return Math.abs(this.getConsumoMedioLitrosPor100Km() - 
                otro.getConsumoMedioLitrosPor100Km()) < 0.0001;
        
    }
	
}
