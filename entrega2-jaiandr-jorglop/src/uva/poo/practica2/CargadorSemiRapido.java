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
	 * @param potenciaRecarga
	 * @param tarifaPorKWh
	 * @throws si la potencia es mayor a 22 kw
	 */
	public CargadorSemiRapido(String id, double potenciaRecarga, double tarifaPorKWh) {
		super(id, TipoCorriente.ALTERNA, potenciaRecarga, tarifaPorKWh);
		if(potenciaRecarga < 3.7 || potenciaRecarga > 22) {
			throw new IllegalArgumentException("La potencia de recarga de los cargadores semirapidos es siempre menor o igual a 22 kw y mayor o igual que 3.7 kw");
		}
	}
	//TODO: equals, clone y toString

	@Override
	public Cargador clone() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
