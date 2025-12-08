package uva.poo.practica2;
/**
 * Representa un Coche a Gasolina
 * @author jaiandr, jorglop.
 */

public class GasolineVehicle extends Vehiculo{
	
	public static final int CAPACIDAD_DEPOSITO = 45;
	private double consumoMedioPor100kmLitros;
	private double litrosNivelCombustibleActual;
	
	/**
	 * Construye un vehiculo de gasolina
	 * @param id
	 * @param marca
	 * @param modelo
	 * @param matricula
	 * @param kmPorAlquiler
	 * @param kmTotales
	 * @param lConsumoMedio100Km
	 */
	public GasolineVehicle(String id, String marca, String modelo, String matricula, double kmTotales,
			double consumoMedioPor100kmLitros) {
		super(id, marca, modelo, matricula, kmTotales);
		this.consumoMedioPor100kmLitros = consumoMedioPor100kmLitros;
        this.litrosNivelCombustibleActual = CAPACIDAD_DEPOSITO;
	}
	
	/**
	 * Devuelve el consumo medio del vehiculo por 100km 
	 * @return  el consumo medio del vehiculo por 100km
	 */
	public double getConsumoMedioLitrosPor100Km() {
        return consumoMedioPor100kmLitros;
    }

	/**
	 * Devuelve el nivel de combustible actual del vehiculo
	 * @return el nivel de combustible actual del vehiculo
	 */
    public double getLNivelCombustibleActual() {
        return litrosNivelCombustibleActual;
    }
	//TODO: temas de finanzas
	//TODO: toString, equals, clone

    /**
     * Devuelve la automia del vehiculo calculada como: kmAutonomia (km) = (capacidad / consumoMedio (litros cada 100km)) * 100
     * @param consumoMedio
     * @return la autonomia del vehiculo
     */
    @Override
	public double calcularAutonomia() {
		if (consumoMedioPor100kmLitros <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		return  (CAPACIDAD_DEPOSITO /consumoMedioPor100kmLitros) * 100;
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
