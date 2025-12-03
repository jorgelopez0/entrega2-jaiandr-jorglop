package uva.poo.practica2;

public class GasolineVehicle extends Vehiculo{
	
	public static final double LDEPOSITO = 45.0;
	private double consumoMedioLitrosPor100Km;
	private double lNivelCombustibleActual;
	
	public GasolineVehicle(String id, String marca, String modelo, String matricula, double kmAutonomia,
			 double kmPorAlquiler, double kmTotales, double LconsumoMedioKm100) {
		
		super(id, marca, modelo, matricula, kmAutonomia, kmPorAlquiler, kmTotales);
		
		kmAutonomia = (LDEPOSITO/LconsumoMedioKm100)*100;
		if (LconsumoMedioKm100 <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		this.consumoMedioLitrosPor100Km = LconsumoMedioKm100;
	}
	//TODO: toString, equals, clone
}
