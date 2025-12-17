package uva.poo.practica2.cargadores;

/**
 * Representa un cargador de carga rapida
 * @author jaiandr, jorglop.
 *
 */
public class CargadorRapido extends Cargador{

	/**
	 * Construye un cargador rapido con corriente continua y potencia mayor a 22 kw
	 * @param id identificador del cargador rapido
	 * @param potenciaRecarga potencia del cargador
	 * @param tarifaPorKWh tarifa impuesta por el coste de luz
	 */
	public CargadorRapido(String id, double potenciaRecarga, double tarifaPorKWh) {
		super(id, TipoCorriente.CONTINUA, potenciaRecarga, tarifaPorKWh);
		if(potenciaRecarga <= 22) {
			throw new IllegalArgumentException("La potencia de recarga de los cargadores rapidos es siempre mayor a 22 kw.");
		}
	}
	/**
	 * Crea y devuelve una copia exacta de este cargador rapido.
	 * @return Un nuevo objeto CargadorRapido con los mismos datos.
	 */
	@Override
	public CargadorRapido clone() {
		return (CargadorRapido) super.clone();
	}
	/**
	 * Devuelve una representacion en texto del cargador rapido.
	 * @return String con el formato "CargadorRapido [InfoBase]".
	 */
	@Override
	public String toString() {
		return "CargadorRapido [" +super.toString()+"]";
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
