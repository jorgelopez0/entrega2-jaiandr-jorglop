package uva.poo.practica2;
/**
 * Representa un cargador de tipo semirapido
 * @author jaiandr, jorglop.
 *
 */
public class CargadorSemiRapido extends Cargador{

	/**
	 * Construye un cargador semirapido con corriente alterna y potencia entre 3.7 kw y 22 kw
	 * @param id
	 * @param corriente
	 * @param potenciaRecarga
	 * @param tarifaPorKWh
	 * @throws si la corriente es alterna
	 * @throws si la potencia es mayor a 22 kw
	 */
	public CargadorSemiRapido(String id, TipoCorriente corriente, double potenciaRecarga, double tarifaPorKWh) {
		super(id, corriente, potenciaRecarga, tarifaPorKWh);
		if(corriente == TipoCorriente.CONTINUA) {
			throw new IllegalArgumentException("La corriente de los cargadores rapidos es siempre continua");
		}
		if(potenciaRecarga >= 22) {
			throw new IllegalArgumentException("La potencia de recarga de los cargadores rapidos es siempre mayor a 22 kw");
		}
	}
}
