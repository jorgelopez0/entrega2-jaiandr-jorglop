package uva.poo.practica2;
/**
 * Representa un Coche a Gasolina
 * @author jaiandr, jorglop.
 */

public class GasolineVehicle extends Vehiculo{
	
	public static final double LDEPOSITO = 45.0;
	private double consumoMedioLitrosPor100Km;
	private double lNivelCombustibleActual;
	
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
	public GasolineVehicle(String id, String marca, String modelo, String matricula,
			 double kmPorAlquiler, double kmTotales, double lConsumoMedio100Km) {
		super(id, marca, modelo, matricula, calcularAutonomia(lConsumoMedio100Km), kmTotales);
		
		this.consumoMedioLitrosPor100Km = lConsumoMedio100Km;
        this.lNivelCombustibleActual = LDEPOSITO;
	}
	
	/**
	 * Devuelve el consumo medio del vehiculo por 100km 
	 * @return  el consumo medio del vehiculo por 100km
	 */
	public double getConsumoMedioLitrosPor100Km() {
        return consumoMedioLitrosPor100Km;
    }

	/**
	 * Devuelve el nivel de combustible actual del vehiculo
	 * @return el nivel de combustible actual del vehiculo
	 */
    public double getLNivelCombustibleActual() {
        return lNivelCombustibleActual;
    }
	//TODO: temas de finanzas
	//TODO: toString, equals, clone

    /**
     * Devuelve la automia del vehiculo calculada como la capacidad entre el consumo medio multiplicado por 100
     * @param consumoMedio
     * @return la autonomia del vehiculo
     */
	private static double calcularAutonomia(double consumoMedio) {
		if (consumoMedio <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		return  (LDEPOSITO / consumoMedio) * 100;
	}
	
	/**
	 * Modifica el nivel de combustible actual cuando el deposito se vuelve a llenar
	 */
	public void rellenarDeposito() {
		this.lNivelCombustibleActual = LDEPOSITO;
	}
	
	/**
	 * Comprueba que el vehiculo no es electrico
	 */
	@Override
	public boolean esElectrico() {
		return false;
	}
}
