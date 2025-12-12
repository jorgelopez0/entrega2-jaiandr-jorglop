package uva.poo.practica2;
/**
 * Representa un cargador de carga rapida
 * @author jaiandr, jorglop.
 *
 */
public class CargadorRapido extends Cargador{

	/**
	 * Construye un cargador rapido con corriente continua y potencia mayor a 22 kw
	 * @param id
	 * @param potenciaRecarga
	 * @param tarifaPorKWh
	 * @throws si la potencia es menor o igual a 22 kw
	 */
	public CargadorRapido(String id, double potenciaRecarga, double tarifaPorKWh) {
		super(id, TipoCorriente.CONTINUA, potenciaRecarga, tarifaPorKWh);
		if(potenciaRecarga <= 22) {
			throw new IllegalArgumentException("La potencia de recarga de los cargadores rapidos es siempre mayor a 22 kw.");
		}
	}
	//TODO: equals, clone y toString
}
