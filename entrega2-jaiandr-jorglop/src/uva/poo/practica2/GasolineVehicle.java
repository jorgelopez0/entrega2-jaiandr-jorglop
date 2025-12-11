package uva.poo.practica2;

import java.util.Objects;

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
	 * Construye un vehiculo de gasolina
	 * @param id
	 * @param marca
	 * @param modelo
	 * @param matricula
	 * @param kmTotales
	 * @param consumoMedioPor100kmLitros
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
        
        super.setKmAutonomia(calcularAutonomia());
	}
	
	public GasolineVehicle(GasolineVehicle original) {
		super(original);
		this.consumoMedioPor100KmLitros = original.consumoMedioPor100KmLitros;
		this.litrosNivelCombustibleActual = original.litrosNivelCombustibleActual;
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
    
    /**
     * Devuelve la automia del vehiculo calculada como: kmAutonomia (km) = (capacidad / consumoMedio (litros cada 100km)) * 100
     * @param consumoMedio
     * @return la autonomia del vehiculo
     */
    @Override
	public double calcularAutonomia() {
		double autonomia = (CAPACIDAD_DEPOSITO /this.consumoMedioPor100KmLitros) * 100;
    	return autonomia;
	}
	
	/**
	 * Modifica el nivel de combustible actual cuando el deposito se vuelve a llenar y devuelve los litros gastados
	 * @return los litros gastados
	 */
	public double rellenarDeposito() {
		double litrosGastados = CAPACIDAD_DEPOSITO - litrosNivelCombustibleActual;
		this.litrosNivelCombustibleActual = CAPACIDAD_DEPOSITO;
		return litrosGastados;
	}
	
	/**
	 * Comprueba que el vehiculo no es electrico
	 * @return false
	 */
	@Override
	public boolean esElectrico() {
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
		fianza += fianza*0.05; //Averiguar como hacer lo de los ocupantes
		return fianza;
	}
	/**
	 * Devuelve el coste del alquiler para los vehiculos a gasolina, sumandole
	 * a la tasa que impone el parking el coste de recarga correspondiente
	 * @param tasaAlquiler la tasa que impone el parking
	 * @return el coste del alquiler
	 */
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
		double costeRecarga = IMPORTE_POR_LITRO_GASOLINA * rellenarDeposito();
		double pagoAlquiler = costeRecarga + tasaAlquiler;
		return pagoAlquiler;
	}
	
	@Override
	public String toString() {
		return super.toString() + " Litros de combustible actual: " + litrosNivelCombustibleActual + " L" + " Consumo medio cada 100 km: " 
				+ consumoMedioPor100KmLitros + " L";
	}
	
	@Override
	public GasolineVehicle clone() {
	    return new GasolineVehicle(this);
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
