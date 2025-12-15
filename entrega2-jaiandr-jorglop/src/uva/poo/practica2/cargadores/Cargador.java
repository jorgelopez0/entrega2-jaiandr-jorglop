package uva.poo.practica2.cargadores;

/**
 * Representa un cargador que puede tener una plaza
 * @author jaiandr, jorglop.
 *
 */
public abstract class Cargador implements Cloneable {

	private String id;
	private TipoCorriente corriente;
	private double potenciaRecarga;
	private double tarifaPorKWh;
	
	/**
	 * Construye un cargador de cualquier tipo rapido o semirapido
	 * @param id
	 * @param corriente
	 * @param potenciaRecarga
	 * @param tarifaPorKWh
	 * @throws si el id es nulo o vacio
	 * @throws si la potencia de recarga es menor o igual a 0
	 * @throws si la tarifa por kwH es menor o igual a 0
	 */
	public Cargador(String id, TipoCorriente corriente, double potenciaRecarga, double tarifaPorKWh) {
		if(id == null || id.isEmpty()) {
			throw new IllegalArgumentException("El ID del cargador no puede ser nulo o vacio.");
		}
		if(potenciaRecarga <= 0) {
			throw new IllegalArgumentException("La potencia de Recarga nunca es menor o igual a 0");
		}
		if(tarifaPorKWh <= 0) {
			throw new IllegalArgumentException("La tarifa no puede ser menor o igual a 0");
		}
		this.id = id;
		this.corriente = corriente;
		this.potenciaRecarga = potenciaRecarga;
		this.tarifaPorKWh = tarifaPorKWh;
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
		if(id == null || id.isEmpty()) {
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
	 * 
	 * @param corriente
	 */
	public void setCorriente(TipoCorriente corriente) {
		if(corriente == null){
            throw new IllegalArgumentException("La corriente no puede ser nula.");
        }
        if (corriente.equals(TipoCorriente.ALTERNA)) {
        	if (this.potenciaRecarga > 22 || this.potenciaRecarga < 3.7) {
                throw new IllegalArgumentException("No se puede establecer corriente ALTERNA.");
            }
        } else if (corriente.equals(TipoCorriente.CONTINUA)) {
        	if (this.potenciaRecarga <= 22) {
                throw new IllegalArgumentException("No se puede establecer corriente CONTINUA.");
            }
        }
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
        if (potenciaRecarga <= 0) {
            throw new IllegalArgumentException("La potencia de Recarga nunca es menor o igual a 0.");
        }
        if (potenciaRecarga >= 3.7 && potenciaRecarga <= 22) {
            this.corriente = TipoCorriente.ALTERNA;
        } else if (potenciaRecarga > 22) {
            this.corriente = TipoCorriente.CONTINUA;
        }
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
		if (tarifaPorKWh <= 0) {
            throw new IllegalArgumentException("La tarifa no puede ser menor o igual a 0.");
        }
		this.tarifaPorKWh = tarifaPorKWh;
	}
	
	
	/**
     * Crea y devuelve una copia exacta de este objeto Vehiculo.
     * @return Una instancia clonada de Vehiculo.
     */
	@Override
	public Cargador clone() {
		Cargador copia = null;
		try {
			copia =(Cargador) super.clone();
		}catch(CloneNotSupportedException e){
			//No sucede si la clase no es cloneable
		}
		return copia;
	}
	/**
     * Devuelve una representación en texto del cargador con sus caracteristicas
     * @return String con ID, tipo de corriente, potencia y tarifa
     */
    @Override
    public String toString() {
        return "Cargador [ID=" + id + 
               ", Corriente=" + corriente + 
               ", Potencia=" + potenciaRecarga + " kW" + 
               ", Tarifa=" + tarifaPorKWh + " €]"; 
    }
	
	@Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
        	return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Cargador otro = (Cargador) obj;
        return java.util.Objects.equals(this.id, otro.id);
    }
}
