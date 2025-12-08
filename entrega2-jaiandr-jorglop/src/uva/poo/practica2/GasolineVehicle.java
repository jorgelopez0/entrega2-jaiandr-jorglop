package uva.poo.practica2;
/**
 * Representa un Coche a Gasolina
 * @author jaiandr, jorglop.
 */

public class GasolineVehicle extends Vehiculo{
	
	public static final int CAPACIDAD_DEPOSITO = 45;
	private double consumoMedioPor100KmLitros;
	private double litrosNivelCombustibleActual;
	
	/**
	 * Construye un vehiculo de gasolina
	 * @param id
	 * @param marca
	 * @param modelo
	 * @param matricula
	 * @param kmTotales
	 * @param consumoMedioPor100kmLitros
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

	//TODO: toString, equals, clone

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
	 * Modifica el nivel de combustible actual cuando el deposito se vuelve a llenar
	 */
	public void rellenarDeposito() {
		this.litrosNivelCombustibleActual = CAPACIDAD_DEPOSITO;
	}
	
	/**
	 * Comprueba que el vehiculo no es electrico
	 */
	@Override
	public boolean esElectrico() {
		return false;
	}
	
	@Override
	public double getFianzaAPagar(double fianza) {
		fianza += fianza*0.05; //Averiguar como hacer lo de los ocupantes
		return fianza;
	}
	
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
		
		return 0.0;
	}
	
	@Override
	public GasolineVehicle clone() {
	    return (GasolineVehicle) super.clone();
	}
}
