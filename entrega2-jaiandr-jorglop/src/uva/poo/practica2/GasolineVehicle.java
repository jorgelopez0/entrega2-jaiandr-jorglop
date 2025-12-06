package uva.poo.practica2;
/**
 * Representa un Coche a Gasolina
 * @author jaiandr, jorglop.
 *
 */

public class GasolineVehicle extends Vehiculo{
	
	public static final double LDEPOSITO = 45.0;
	private double consumoMedioLitrosPor100Km;
	private double lNivelCombustibleActual;
	
	public GasolineVehicle(String id, String marca, String modelo, String matricula,
			 double kmPorAlquiler, double kmTotales, double lConsumoMedio100Km) {
		super(id, marca, modelo, matricula, calcularAutonomia(lConsumoMedio100Km), kmTotales);
		
		this.consumoMedioLitrosPor100Km = lConsumoMedio100Km;
        this.lNivelCombustibleActual = LDEPOSITO;
	}
	public double getConsumoMedioLitrosPor100Km() {
        return consumoMedioLitrosPor100Km;
    }

    public double getLNivelCombustibleActual() {
        return lNivelCombustibleActual;
    }
	//TODO: temas de finanzas
	//TODO: toString, equals, clone

	private static double calcularAutonomia(double consumoMedio) {
		if (consumoMedio <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		return  (LDEPOSITO / consumoMedio) * 100;
	}
	public void rellenarDeposito() {
		this.lNivelCombustibleActual = LDEPOSITO;
	}
	
	@Override
	public boolean esElectrico() {
		return false;
	}
}
