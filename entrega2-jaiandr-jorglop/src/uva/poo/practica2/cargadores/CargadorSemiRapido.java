package uva.poo.practica2.cargadores;

/**
 * Representa un cargador de tipo semirapido
 * @author jaiandr, jorglop.
 *
 */
public class CargadorSemiRapido extends Cargador{

	/**
	 * Construye un cargador semirapido con corriente alterna y potencia entre 3.7 kw y 22 kw
	 * @param id identificador del cargador semirapido
	 * @param potenciaRecarga potencia del cargador
	 * @param tarifaPorKWh tarifa por coste de luz
	 */
	public CargadorSemiRapido(String id, double potenciaRecarga, double tarifaPorKWh) {
		super(id, TipoCorriente.ALTERNA, potenciaRecarga, tarifaPorKWh);
		if(potenciaRecarga < 3.7 || potenciaRecarga > 22) {
			throw new IllegalArgumentException("La potencia de recarga de los cargadores semirapidos es siempre menor o igual a 22 kw y mayor o igual que 3.7 kw");
		}
	}
	/**
	 * Devuelve una representacion en texto del cargador semirapido.
	 * @return String con el formato "CargadorSemiRapido [InfoBase]".
	 */
	@Override
	public String toString() {
		return "CargadorSemiRapido [" +super.toString()+"]";
	}
	/**
	 * Crea y devuelve una copia exacta de este cargador semirapido.
	 * @return Un nuevo objeto CargadorSemiRapido con los mismos datos.
	 */
	@Override
	public CargadorSemiRapido clone() {
		return (CargadorSemiRapido) super.clone();
	}
	/**
	 * Compara este cargador con otro objeto.
	 * Verifica la identidad del padre (ID) y asegura que la clase sea exacta.
	 * @param obj El objeto a comparar.
	 * @return true si coinciden ID y tipo de clase.
	 */
	@Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
      return true;
	}
	
}
