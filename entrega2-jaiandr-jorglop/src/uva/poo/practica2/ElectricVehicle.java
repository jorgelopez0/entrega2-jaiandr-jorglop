package uva.poo.practica2;
/**
 * Representa un vehiculo electrico Coche o Moto
 * @author jaiandr, jorglop.
 *
 */

public abstract class ElectricVehicle extends Vehiculo {
	private double kwCapacidadBateria;
	private double kwConsumoMedio100Km;
	private double porcentajeCargaBateria;
	
	public ElectricVehicle(String id, String marca, String modelo, String matricula,
							double kmPorAlquiler, double kmTotales, double kwCapacidadBateria, double kwConsumoMedio100Km, double porcentajeCargaBateria) {
		super(id, marca, modelo, matricula, calcularAutonomia(kwCapacidadBateria, kwConsumoMedio100Km), kmTotales);
		
		this.kwCapacidadBateria = kwCapacidadBateria;
        this.kwConsumoMedio100Km = kwConsumoMedio100Km;
        this.porcentajeCargaBateria = porcentajeCargaBateria;

	}
	public double getKwCapacidadBateria() {
		return kwCapacidadBateria;
	}
	
	public double getKwConsumoMedio100Km() {
		return kwConsumoMedio100Km;
	}
	
	public double gertPorcentajeCargaBateria() {
		return porcentajeCargaBateria;
	}
	//TODO: temas de finanzas
	//TODO: toString, equals, clone
	private static double calcularAutonomia(double kwCapacidadBateria,double consumoMedio) {
		if (consumoMedio <= 0) {
            throw new IllegalArgumentException("El consumo medio debe ser positivo y distinto de 0.");
        }
		if (kwCapacidadBateria <= 0) {
			throw new IllegalArgumentException("La capacidad de la bateria debe ser positiva y distinta de 0.");
		}
		return  (kwCapacidadBateria / consumoMedio) * 100;
	}
}
