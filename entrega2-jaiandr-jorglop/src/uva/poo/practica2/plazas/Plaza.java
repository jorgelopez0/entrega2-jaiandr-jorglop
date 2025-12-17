package uva.poo.practica2.plazas;

import java.util.Objects;

import uva.poo.practica2.vehiculos.Vehiculo;
import uva.poo.practica2.cargadores.Cargador;

/**
 * Representa una plaza dentro del aparcamiento.
 * @author jaiandr, jorglop.
 *
 */
public abstract class Plaza implements Cloneable{
	
	private String id;
	private EstadoPlaza estado;
	private Vehiculo vehiculoAparcado;
	
	/** 
	 * Construye la plaza vacia, sin vehiculo
	 * @param id El identificador unico de la plaza
	 * @param estado El estado inicial de la plaza (DISPONIBLE, RESERVADA, etc.)
	 * @throws IllegalArgumentException si el ID es nulo o vacio
	 */
	public Plaza(String id, EstadoPlaza estado) {
		if(id == null || id.trim().isEmpty()) {
			throw new IllegalArgumentException("El ID de la plaza no puede ser nulo o vacio.");
		}
		if(estado == EstadoPlaza.OCUPADA) {
			throw new IllegalArgumentException("La Plaza debe estar ocupada");
		}
		this.id = id;
		this.estado = estado;
		this.vehiculoAparcado = null;
	}
	
	/** 
	 * Construye la plaza con vehiculo
	 * @param id El identificador unico de la plaza
	 * @param estado El estado inicial de la plaza (Solo OCUPADA)
	 * @param vehiculoAparcado vehiculo que esta en la plaza
	 * @throws IllegalArgumentException si el ID es nulo o vacio
	 */
	public Plaza(String id, EstadoPlaza estado, Vehiculo vehiculoAparcado) {
		if(id == null || id.trim().isEmpty()) {
			throw new IllegalArgumentException("El ID de la plaza no puede ser nulo o vacio.");
		}
		if(estado == EstadoPlaza.DISPONIBLE || estado == EstadoPlaza.INOPERATIVA || estado == EstadoPlaza.RESERVADA) {
			throw new IllegalArgumentException("La Plaza debe estar ocupada por un vehiculo.");
		}
		if(vehiculoAparcado == null) {
			throw new IllegalArgumentException("La Plaza requiere un vehiculo no nulo.");
		}
		this.id = id;
		this.estado = estado;
		this.vehiculoAparcado = vehiculoAparcado;
	}
	
	/**
	 * Funcion abstracta que indica si la plaza tiene un cargador
	 * @return true si la plaza incluye un cargador, false en caso contrario
	 */
	public abstract boolean tieneCargador();
	/**
	 * Obtiene el cargador asociado a la plaza, si existe
	 * @return El objeto Cargador asociado
	 * @throws IllegalArgumentException si la plaza no admite cargadores.
	 */
	public abstract Cargador getCargador();
	/**
	 * Asigna un cargador a la plaza.
	 * @param cargador El cargador a asignar.
	 * @throws IllegalArgumentException si la plaza no admite cargadores.
	 */
	public abstract void setCargador(Cargador cargador);
	/**
	 * Calcula el coste total del alquiler de la plaza.
	 * Incluye la tasa base mas los costes adicionales (recarga electrica, penalizaciones, etc.)
	 * @param tasaAlquiler La tasa base por el uso de la plaza.
	 * @return El importe total a pagar por el cliente.
	 */
	public abstract double getPagoAlquiler(double tasaAlquiler);
	
	/**
	 * Devuelve el id de la plaza
	 * @return El identificador de la plaza
	 */
	public String getId() {
		return id;
	}

	/**
	 * Modifica el id de la plaza.
	 * @param id El nuevo identificador de la plaza
	 * @throws IllegalArgumentException si el ID es nulo o vacio
	 */
	public void setId(String id) {
		if(id == null || id.trim().isEmpty()) {
			throw new IllegalArgumentException("El ID de la plaza no puede ser nulo o vacio.");
		}
		this.id = id;
	}
	
	/**
	 * Devuelve el estado actual de la plaza
	 * @return El estado (DISPONIBLE, OCUPADA, etc.) de la plaza
	 */
	public EstadoPlaza getEstado() {
		return estado;
	}
	/**
	 * CAMBIOS DE ESTADO
	 * Las funciones para cambiar el estado se separan en 4 para poder controlar debidamente 
	 * los cambios de estado
	 */

	/**
	 * Modifica el estado de la plaza a RESERVADA
	 * @throws IllegalStateException si la plaza esta INOPERATIVA u OCUPADA
	 */
	public void setReservada() {
		if (this.estado == EstadoPlaza.INOPERATIVA || this.estado == EstadoPlaza.OCUPADA) {
			throw new IllegalStateException("No se puede reservar una plaza que esta INOPERATIVA u OCUPADA");
		}
		this.estado = EstadoPlaza.RESERVADA;
	}
	
	/**
	 * Modifica el estado de la plaza a OCUPADA
	 * @throws IllegalStateException si la plaza esta INOPERATIVA u OCUPADA
	 */
	public void setOcupada() {
		if (this.estado == EstadoPlaza.INOPERATIVA || this.estado == EstadoPlaza.OCUPADA) {
			throw new IllegalStateException("No se puede ocupar una plaza que esta INOPERATIVA u OCUPADA");
		}
		this.estado = EstadoPlaza.OCUPADA;
	}
	
	/**
	 * Modifica el estado de la plaza a DISPONIBLE
	 * @throws IllegalStateException si la plaza ya esta DISPONIBLE
	 */
	public void setDisponible() {
		if (this.estado == EstadoPlaza.DISPONIBLE) {
			throw new IllegalStateException("La plaza debe estar RESERVADA u OCUPADA para poder liberarse");
		}
		this.estado = EstadoPlaza.DISPONIBLE;
	}
	
	/**
	 * Modifica el estado de la plaza a INOPERATIVA
	 * Este cambio se permite desde cualquier estado
	 */
	public void setInoperativa() {
		this.estado = EstadoPlaza.INOPERATIVA;
	}
	
	/**
	 * Devuelve el vehiculo que esta aparcado en la plaza.
	 * @return El objeto Vehiculo, o null si la plaza esta vacia.
	 */
	public Vehiculo getVehiculoAparcado() {
	    return vehiculoAparcado;
	}

	/**
	 * Establece el vehiculo que aparca en la plaza.
	 * @param vehiculo El vehiculo a aparcar. Puede ser null para indicar que la plaza se libera.
	 */
	public void setVehiculoAparcado(Vehiculo vehiculo) {
	    this.vehiculoAparcado = vehiculo;
	}
	/**
	 * Crea y devuelve una copia superficial de la Plaza
	 * @return Un nuevo objeto Plaza con los mismos atributos
	 */
	@Override
    public Plaza clone() {
		Plaza copia = null;
		try {
			copia =(Plaza) super.clone();
			
		}catch(CloneNotSupportedException e){
			//No sucede si la clase no es cloneable
		}
		return copia;
	}
	/**
	 * Compara esta plaza con otro objeto para ver si son iguales.
	 * La igualdad se basa exclusivamente en el identificador (ID) de la plaza,
	 * ignorando el estado o el vehiculo aparcado.
	 * @param obj El objeto con el que comparar.
	 * @return true si tienen el mismo ID, false en caso contrario.
	 */
	@Override
	public boolean equals(Object obj) {		
		if(!(obj instanceof Plaza)) {
			return false;
		}
		if (this == obj) {
			return true;
		}
		Plaza otra = (Plaza) obj;
		return Objects.equals(this.id, otra.id);
	}
	
	/**
     * Devuelve una representacion en texto de la Plaza.
     * Muestra ID, estado y el vehiculo si lo hay.
     * @return String con la informacion de la plaza.
     */
    @Override
    public String toString() {
    	String infoVehiculo = "";
    	if(vehiculoAparcado != null) {
    		infoVehiculo = vehiculoAparcado.toString() ;
    	}else {
    		infoVehiculo = "Vacio";
    	}
    	return "Plaza [ID=" + id + ", Estado=" + estado + ", Vehiculo=" + infoVehiculo + "]";
    }
}
