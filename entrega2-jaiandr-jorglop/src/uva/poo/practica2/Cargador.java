package uva.poo.practica2;
/**
 * Representa un cargador que puede tener una plaza
 * @author jaiandr, jorglop.
 *
 */
public class Cargador {

	private String id;
	private TipoCorriente corriente;
	private double potenciaRecarga;
	private double tarifaPorKWh;
	private TipoCargador tipo;
	
	public Cargador(String id, TipoCorriente corriente, double potenciaRecarga, double tarifaPorKWh, TipoCargador tipo ) {
		if(id == null || id.trim().isEmpty()) {
			throw new IllegalArgumentException("El ID del cargador no puede ser nulo o vacio.");
		}
		this.id = id;
		this.corriente = corriente;
		this.potenciaRecarga = potenciaRecarga;
		this.tarifaPorKWh = tarifaPorKWh;
		this.tipo = tipo;
	}
	
	/**
	 * Devuelve el id del cargador
	 * @return el identificador del cargador
	 */
	public String getId() {
		return id;
	}

	/**
	 * Modifica el id del cargador
	 * @param id
	 * @throws IllegalArgumentException si el id es nulo o vacio
	 */
	public void setId(String id) {
		if(id == null || id.trim().isEmpty()) {
			throw new IllegalArgumentException("El ID del cargador no puede ser nulo o vacio.");
		}
		this.id = id;
	}

	/**
	 * Devuelve el tipo de corriente del cargador (enum TipoCorriente)
	 * @return el tipo de corriente del cargador (ALTERNA o CONTINUA)
	 */
	public TipoCorriente getCorriente() {
		return corriente;
	}

	/**
	 * Modifica el tipo de corriente del cargador
	 * @param corriente
	 */
	public void setCorriente(TipoCorriente corriente) {
		this.corriente = corriente;
	}

	/**
	 * Devuelve la potencia de recarga del cargador en voltios
	 * @return la potencia de recarga del cargador
	 */
	public double getPotenciaRecarga() {
		return potenciaRecarga;
	}

	/**
	 * Modifica la potencia de recarga del cargador
	 * @param potenciaRecarga
	 */
	public void setPotenciaRecarga(double potenciaRecarga) {
		this.potenciaRecarga = potenciaRecarga;
	}
	
	/**
	 * Devuelve la tarifa por KWh del cargador
	 * @return la tarifa por KWh del cargador
	 */
	public double getTarifaPorKWh() {
		return tarifaPorKWh;
	}

	/**
	 * Modifica la tarifa por KWh de la tarifa
	 * @param tarifaPorKWh
	 */
	public void setTarifaPorKWh(double tarifaPorKWh) {
		this.tarifaPorKWh = tarifaPorKWh;
	}
	
	/**
	 * Devuelve el tipo de cargador del cargador
	 * @return el tipo de cargador del cargador
	 */
	public TipoCargador getTipo() {
		return tipo;
	}

	/**
	 * Modifica el tipo de cargador del cargador
	 * @param tipo de cargador del cargador (RAPIDO o SEMIRRAPIDO)
	 */
	public void setTipo(TipoCargador tipo) {
		this.tipo = tipo;
	}
}
