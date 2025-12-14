package uva.poo.practica2.plazas;

import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.vehiculos.Vehiculo;

/**
 * Representa una plaza con cargador
 * @author jaiandr, jorglop
 *
 */

public class PlazaConCargador extends Plaza{
	
	private Cargador cargador;
	
	/**
	 * Construye una plaza con cargador y sin vehiculo
	 * @param id
	 * @param estado
	 * @param cargador
	 */
	public PlazaConCargador(String id, EstadoPlaza estado, Cargador cargador) {
		super(id, estado);
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
        this.cargador = cargador;
	}
	
	/**
	 * Construye una plaza con cargador y con vehiculo
	 * El vehiculo puede ser electrico y tambien de gasolina
	 * @param id
	 * @param estado
	 * @param cargador
	 * @param vehiculo
	 * @throws IllegalArgumentException si el cargador es nulo
	 */
	public PlazaConCargador(String id, EstadoPlaza estado, Cargador cargador, Vehiculo vehiculo) {
		super(id, estado, vehiculo);
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
        this.cargador = cargador;
	}

	/**
	 * Indica que la plaza tiene cargador
	 */
	@Override
	public boolean tieneCargador() {
		return true;
	}
	
	/**
	 * Devuelve el cargador de la plaza
	 * @return el cargador de la plaza
	 */
	@Override
	public Cargador getCargador() {
		return cargador;
	}
	
	@Override
	public void setCargador(Cargador cargador) {
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
		this.cargador = cargador;
	}

}
