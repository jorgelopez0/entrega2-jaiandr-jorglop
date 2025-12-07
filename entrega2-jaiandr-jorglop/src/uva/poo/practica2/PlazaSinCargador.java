package uva.poo.practica2;
/**
 * Representa una Plaza sin cargador
 * @author jaiandr, jorglop.
 *
 */
public class PlazaSinCargador extends Plaza{
	
	/**
	 * Construye una plaza sin cargador y vacia
	 * @param id
	 * @param estado
	 */
	public PlazaSinCargador(String id, EstadoPlaza estado) {
		super(id, estado);
	}
	
	/** El vehiculo debe ser a gasolina no puede ser electrico
	 * Construye una plaza sin cargador pero con vehiculo
	 * 
	 * @param id
	 * @param estado
	 * @param vehiculo
	 */
	public PlazaSinCargador(String id, EstadoPlaza estado, Vehiculo vehiculo) {
		super(id,estado,vehiculo);
	}

	@Override
	public boolean tieneCargador() {
		return false;
	}
}
