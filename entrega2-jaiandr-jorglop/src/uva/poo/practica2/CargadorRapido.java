package uva.poo.practica2;
/**
 * Representa un cargador de tipo rapido
 * @author jaiandr, jorglop.
 *
 */
public class CargadorRapido extends Cargador{

	/**
	 * Construye un cargador rapido con corriente continua y potencia mayor a 22 kw
	 * @param id
	 * @param corriente
	 * @param potenciaRecarga
	 * @param tarifaPorKWh
	 * @throws si la corriente es alterna
	 * @throws si la potencia es menor o igual a 22 kw
	 */
	public CargadorRapido(String id, TipoCorriente corriente, double potenciaRecarga, double tarifaPorKWh) {
		super(id, corriente, potenciaRecarga, tarifaPorKWh);
		if(corriente == TipoCorriente.ALTERNA) {
			throw new IllegalArgumentException("La corriente de los cargadores rapidos es siempre continua");
		}
		if(potenciaRecarga <= 22) {
			throw new IllegalArgumentException("La potencia de recarga de los cargadores rapidos es siempre mayor a 22 kw");
		}
	}
}
